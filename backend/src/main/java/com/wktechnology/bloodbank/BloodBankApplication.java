package com.wktechnology.bloodbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Blood Bank System.
 * This application processes blood bank candidate data and provides
 * analysis on donors and blood type compatibility.
 */
@SpringBootApplication
public class BloodBankApplication {

    public static void main(String[] args) {
        SpringApplication.run(BloodBankApplication.class, args);
    }
}
