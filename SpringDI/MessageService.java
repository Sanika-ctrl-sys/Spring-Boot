package com.example.SpringDI;

import org.springframework.stereotype.Component;

@Component
public class MessageService
{
    public String getInfoMessage()
    {
        return "Learning Spring Boot with Marvellous !";
    }
}
