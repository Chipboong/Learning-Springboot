package com.chip.learning;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public MyFirstClass myFirstClass() {
        return new MyFirstClass("FirstBean");
    }

    @Bean
    public MyFirstClass mySecondClass() {
        return new MyFirstClass("SecondBean");
    }

    @Bean
    public MyFirstClass myThirdClass() {
        return new MyFirstClass("ThirdBean");
    }
}
