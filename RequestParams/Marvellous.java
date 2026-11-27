package com.marvellous.RequestParams;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Marvellous
{
    //http://localhost:8080/Add?No1=10&No2=41
    @GetMapping("Add")
    public int Addition(int No1, int No2)
    {
        int Ans = 0;

        Ans = No1 + No2;

        return Ans;
    }
}
