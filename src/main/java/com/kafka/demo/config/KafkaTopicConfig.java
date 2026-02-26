package com.kafka.demo.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${spring.kafka.topic-name}")
    public String TOPIC;

    public NewTopic kafkaTopic()
    {
        return TopicBuilder.name(TOPIC)
                .build();
    }

}
