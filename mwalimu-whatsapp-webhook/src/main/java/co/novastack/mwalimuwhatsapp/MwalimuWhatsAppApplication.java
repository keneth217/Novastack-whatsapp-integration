package co.novastack.mwalimuwhatsapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MwalimuWhatsAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(MwalimuWhatsAppApplication.class, args);
    }
}
