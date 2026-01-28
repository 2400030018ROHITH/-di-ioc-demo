package com.example.di_ioc_demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.klu.model.Student;

@SpringBootApplication
public class DiIocDemoApplication implements CommandLineRunner {

    private final ApplicationContext context;

    public DiIocDemoApplication(ApplicationContext context) {
        this.context = context;
    }

    public static void main(String[] args) {
        SpringApplication.run(DiIocDemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // This asks Spring for the Student object it created
        Student student = context.getBean(Student.class);
        // This calls the display method to show the output
        student.display();
    }
}