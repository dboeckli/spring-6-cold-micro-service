package ch.dboeckli.springframeworkguru.spring6coldmicroservice.health;

import org.apache.kafka.clients.admin.AdminClient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.health.contributor.Health;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class KafkaHealthIndicatorTest {

    private static final String BOOTSTRAP_SERVERS = "localhost:9092";

    @Test
    void returnsDownWhenSendFails() {
        KafkaTemplate<String, Object> kafkaTemplate = mock(KafkaTemplate.class);
        when(kafkaTemplate.send(anyString(), any())).thenThrow(new RuntimeException("kafka unavailable"));

        Health health = newKafkaHealthIndicator(kafkaTemplate).health();

        assertThat(health.getStatus().getCode()).isEqualTo("DOWN");
        assertThat(health.getDetails()).containsEntry("kafkaBootstrapServers", BOOTSTRAP_SERVERS);
    }

    @Test
    void reInterruptsAndReturnsDownWhenSendIsInterrupted() throws Exception {
        KafkaTemplate<String, Object> kafkaTemplate = mock(KafkaTemplate.class);
        @SuppressWarnings("unchecked")
        CompletableFuture<SendResult<String, Object>> future = mock(CompletableFuture.class);
        when(future.get(anyLong(), any(TimeUnit.class))).thenThrow(new InterruptedException("interrupted"));
        when(kafkaTemplate.send(anyString(), any())).thenReturn(future);

        try {
            Health health = newKafkaHealthIndicator(kafkaTemplate).health();

            assertThat(health.getStatus().getCode()).isEqualTo("DOWN");
            assertThat(Thread.currentThread().isInterrupted()).isTrue();
        }
        finally {
            Thread.interrupted();
        }
    }

    private KafkaHealthIndicator newKafkaHealthIndicator(KafkaTemplate<String, Object> kafkaTemplate) {
        return new KafkaHealthIndicator(kafkaTemplate, (AdminClient) null, BOOTSTRAP_SERVERS);
    }

}
