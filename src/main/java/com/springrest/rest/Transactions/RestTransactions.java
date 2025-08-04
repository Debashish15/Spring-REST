package com.springrest.rest.Transactions;

import com.springrest.rest.Entities.RestDB;
import com.springrest.rest.Repositories.RestRepository;
import com.springrest.rest.Services.EmailService;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
@Transactional
@NoArgsConstructor
public class RestTransactions {

    @Autowired
    private RestRepository repository;

    @Autowired
    private EmailService emailService;

    Scanner sc = new Scanner(System.in);

    public void addDetails(){
        System.out.println("Enter Username : ");
        String name = sc.nextLine();

        System.out.println("Enter Password : ");
        String password = sc.nextLine();

        System.out.println("Enter age : ");
        String age = sc.nextLine();

        System.out.println("Enter college name : ");
        String college = sc.nextLine();

        System.out.println("Enter city name : ");
        String city = sc.nextLine();


        RestDB restDB = RestDB.builder()
                .name(name)
                .password(password)
                .age(age)
                .college(college)
                .city(city)
                .build();

        repository.save(restDB);
        System.out.println("Transaction added successfully");
        mailuser();
    }

    public void mailuser(){
        System.out.print("enter your email : ");
        String x = sc.nextLine();
        String y = "Congratulations... you're onboarding!";
        String z = "Dear " + x + ",\n\n"
                + "Thank you for submitting your details. We are pleased to inform you that your data has been successfully saved to our system.\n\n"
                + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                + "Best regards,\n"
                + "Debashish Pahan";
        emailService.sendEmail(x,y,z);
        System.out.println("Thank you for submitting your details.");
        System.out.println("A confirmation message has been sent to your system.\n\n");
    }
}
