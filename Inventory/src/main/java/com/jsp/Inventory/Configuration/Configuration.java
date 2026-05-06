package com.jsp.Inventory.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@org.springframework.context.annotation.Configuration
public class Configuration {


        @Bean
        public WebClient.Builder webClientBuilder() {

            return WebClient.builder();
        }
        @Bean
        public WebClient webClient(WebClient.Builder builder){
            return builder.baseUrl("http://localhost:8082/product").build();

        }
    }


