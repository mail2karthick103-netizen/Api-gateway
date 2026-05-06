package com.jsp.apiGateway.Config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.cloud.circuitbreaker.resilience4j.ReactiveResilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.context.annotation.Bean;

import java.time.Duration;

public class ResilienceCircuitConfig {

    @Bean
    public Customizer<ReactiveResilience4JCircuitBreakerFactory> circuitBreakerCustomizer(){

     return    factory ->{
            factory.configureDefault(
                    id -> new Resilience4JConfigBuilder(id)
                            .circuitBreakerConfig(getDefaultCircuitBreakerConfig())
                            .timeLimiterConfig(getDefaultTimeLimiterConfig())
                            .build());

      };

    }

    @Bean
    public CircuitBreakerConfig getDefaultCircuitBreakerConfig(){
     return    CircuitBreakerConfig.custom()
                .failureRateThreshold(50)
                .slidingWindowSize(10)
                .minimumNumberOfCalls(5)
                .maxWaitDurationInHalfOpenState(Duration.ofSeconds(5))
             .build();
    }

    @Bean
    public TimeLimiterConfig getDefaultTimeLimiterConfig(){

      return  TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofMinutes(5))
                .build();

    }


}
