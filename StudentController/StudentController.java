package com.marvellous.StudentController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController
{
    @GetMapping("/Student/hello")
    public String hello()
    {
        return "Welcome to Marvellous Student API";
    }

    @GetMapping("/Student/{id}")
    public String getStudent(@PathVariable int id)
    {
        return "Student id:"+id;
    }
}
