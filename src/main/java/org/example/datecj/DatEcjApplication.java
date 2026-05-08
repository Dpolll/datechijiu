package org.example.datecj;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.datecj.mapper")
public class DatEcjApplication {

    public static void main(String[] args) {
        SpringApplication.run(DatEcjApplication.class, args);
    }

}
