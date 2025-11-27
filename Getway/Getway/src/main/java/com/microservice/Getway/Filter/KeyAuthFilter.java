package com.microservice.Getway.Filter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class KeyAuthFilter extends AbstractGatewayFilterFactory<KeyAuthFilter.Config> {

    public KeyAuthFilter() {
        super(Config.class);
    }

    @Value("${apikey}")
    private String apiKey;

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            if(!exchange.getRequest().getHeaders().containsKey("Apikey")){
                return handleException(exchange, "Missing Authorization information", HttpStatus.UNAUTHORIZED);
            }
            String key = exchange.getRequest().getHeaders().get("Apikey").get(0);
            if(!apiKey.equals(key)){
                return handleException(exchange, "invalue api key", HttpStatus.FORBIDDEN);
            }
            ServerHttpRequest serverHttpRequest = exchange.getRequest();
            return chain.filter(exchange.mutate().request(serverHttpRequest).build());
        };
    }


    private Mono<Void> handleException (ServerWebExchange serverWebExchange, String message, HttpStatus httpStatus){
        ServerHttpResponse httpResponse = serverWebExchange.getResponse();
        httpResponse.setStatusCode(httpStatus);
        httpResponse.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String errorRespone = String.format(
                "{\"timestamp\": \"%s\", \"status\": %d, \"error\": \"%s\", \"message\": \"%s\", \"path\": \"%s\"}",
                java.time.ZonedDateTime.now().toString(),
                httpStatus.value(), httpStatus.getReasonPhrase(), message, serverWebExchange.getRequest().getURI().getPath()
                );
        return httpResponse.writeWith(Mono.just(httpResponse.bufferFactory().wrap(errorRespone.getBytes())));
    }

    static class Config{}

}
