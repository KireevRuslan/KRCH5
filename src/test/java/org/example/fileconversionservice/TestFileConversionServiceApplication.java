package org.example.fileconversionservice;

import org.springframework.boot.SpringApplication;

public class TestFileConversionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.from(FileConversionServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
