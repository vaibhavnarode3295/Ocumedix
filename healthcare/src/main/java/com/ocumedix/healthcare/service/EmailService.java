package com.ocumedix.healthcare.service;

import com.ocumedix.healthcare.model.UserMessageVO;
import com.sendgrid.*;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

//    @Value("${sendgrid.api.key}")
//    private String sendgridKey;
//
//    public void sendContactEmail(UserMessageVO message) throws Exception {
//
//        Email from = new Email("support@ocumebix.com");
//        String subject = "New Contact Message";
//
//        Email to = new Email("apitesting968@email.com");
//
//        Content content = new Content(
//                "text/plain",
//                "Name: " + message.getName() + "\n" +
//                        "Email: " + message.getEmail() + "\n" +
//                        "Phone: " + message.getPhone() + "\n" +
//                        "Subject: " + message.getSubject() + "\n" +
//                        "Message: " + message.getMessage()
//        );
//
//        Mail mail = new Mail(from, subject, to, content);
//
//        SendGrid sg = new SendGrid(sendgridKey);
//
//        Request request = new Request();
//
//        request.setMethod(Method.POST);
//        request.setEndpoint("mail/send");
//        request.setBody(mail.build());
//
//        Response response = sg.api(request);
//
//        System.out.println(response.getStatusCode());
//        System.out.println(response.getBody());
//        System.out.println(response.getHeaders());
//
//    }
}