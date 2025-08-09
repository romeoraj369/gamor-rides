package com.gamor.rides;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.convert.threeten.Jsr310JpaConverters;


@SpringBootApplication
@EntityScan(basePackageClasses = {
        GamorApplication.class,
        Jsr310JpaConverters.class
})
public class GamorApplication {

    public static void main(String[] args) {
        SpringApplication.run(GamorApplication.class, args);
    }

}
