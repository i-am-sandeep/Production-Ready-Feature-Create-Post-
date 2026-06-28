package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.config;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Appconfig {
    @Bean
    ModelMapper getModelMapper(){
        return  new ModelMapper();
    }
}
