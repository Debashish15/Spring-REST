package com.springrest.rest;

import com.springrest.rest.Controller.RestController;
import com.springrest.rest.Controller.MvcController;
import com.springrest.rest.Services.EmailService;
import com.springrest.rest.Transactions.RestTransactions;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Scanner;

@SpringBootApplication
public class RestApplication {

    public static void main(String[] args) {
    ApplicationContext context = SpringApplication.run(RestApplication.class, args);


        System.out.println("Application Started ..... ");

        System.out.println("Add your details .... ");
        RestTransactions restTransactions = context.getBean(RestTransactions.class);
        restTransactions.addDetails();

//        RestController restController = context.getBean(RestController.class);
//        restController.getAllDetails();

    }

}
