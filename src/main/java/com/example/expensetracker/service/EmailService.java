package com.example.expensetracker.service;

public interface EmailService {

    void sendEmail(String to,
                   String subject,
                   String body);
}