package ch.dboeckli.springframeworkguru.spring6coldmicroservice.services;

import ch.guru.springframework.spring6restmvcapi.events.DrinkRequestEvent;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DrinkRequestProcessorImplTest {

    private final DrinkRequestProcessorImpl processor = new DrinkRequestProcessorImpl();

    @Test
    void processesDrinkRequest() {
        processor.processDrinkRequest(DrinkRequestEvent.builder().build());
    }

    @Test
    void reInterruptsWhenSleepIsInterrupted() {
        Thread.currentThread().interrupt();

        try {
            processor.processDrinkRequest(DrinkRequestEvent.builder().build());

            assertThat(Thread.currentThread().isInterrupted()).isTrue();
        }
        finally {
            Thread.interrupted();
        }
    }

}
