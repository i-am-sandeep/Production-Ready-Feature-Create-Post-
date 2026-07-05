package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.config;


import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.auth.AuditorAwareImpl;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "getAuditorAwareImpl")
public class Appconfig {
    @Bean
    ModelMapper getModelMapper(){
        return  new ModelMapper();
    }

    @Bean
    AuditorAware<String>  getAuditorAwareImpl(){
        return new AuditorAwareImpl();
    }
}
