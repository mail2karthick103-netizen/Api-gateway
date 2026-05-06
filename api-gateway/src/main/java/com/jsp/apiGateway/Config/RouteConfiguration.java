package com.jsp.apiGateway.Config;


import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfiguration {

    @Bean
    public RouteLocator getRoutes(RouteLocatorBuilder builder){

        return builder.routes()

                .route("OrderService",
                r -> r.path("/OrderService/**")
                        .filters(f->f.circuitBreaker(
                                c->c.setName("OrderService")
                                        .setFallbackUri("forward:/fallBack")
                        ))
                            .uri("lb://OrderService"))

                .route("inventory",
                r -> r.path("/inventory/**")
                        .uri("lb://inventory"))
                .build();
    }
}
