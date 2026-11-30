package ch.dboeckli.springframeworkguru.spring6coldmicroservice.config;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;

import static org.assertj.core.api.Assertions.assertThat;

class KafkaTopicsTest {

    @Test
    void canBeInstantiatedViaReflectionToCoverPrivateConstructor() throws Exception {
        Constructor<KafkaTopics> constructor = KafkaTopics.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        assertThat(constructor.newInstance()).isNotNull();
    }

    @Test
    void exposesTopicNames() {
        assertThat(KafkaTopics.DRINK_REQUEST_COLD_TOPIC).isEqualTo("drink.request.cold");
        assertThat(KafkaTopics.DRINK_PREPARED_TOPIC).isEqualTo("drink.prepared");
    }

}
