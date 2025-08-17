package com.student.student.service;

import com.student.student.model.StudentDTO;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.ITemplateEngine;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.List;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String sender;

    @Autowired
    private TemplateEngine templateEngine;

    public void sendMail(String to, String subject, List<StudentDTO> studentList){
        MimeMessage message = mailSender.createMimeMessage();
        try{
            MimeMessageHelper helper = new MimeMessageHelper(message,true,"UTF-8");
            helper.setFrom(sender);
            helper.setTo(to);
            helper.setSubject(subject);

            Context context = new Context();
            context.setVariable("students",studentList.stream()
                    .map(studentDTO -> studentDTO.getFirstName()+" "+studentDTO.getLastName())
                    .toList());
            String htmlContent = templateEngine.process("student_list_email", context);
            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException ex) {
            throw new RuntimeException("Email sent failed", ex);
        }
    }
}
