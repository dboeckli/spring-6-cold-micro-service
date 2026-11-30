package ch.dboeckli.springframeworkguru.spring6coldmicroservice.config;

public final class KafkaTopics {

    private KafkaTopics() {
    }

    public static final String DRINK_REQUEST_COLD_TOPIC = "drink.request.cold";

    public static final String DRINK_PREPARED_TOPIC = "drink.prepared";

}
