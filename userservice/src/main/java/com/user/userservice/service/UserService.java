package com.user.userservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserService {

    @Autowired
    private WebClient webClient;

    public String getTodosFromOtherService(){
        return webClient.get()
                .uri("http://localhost:8081/api/todos")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
