package com.marvellous.StudentAPI.Controller;

import com.marvellous.StudentAPI.Service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController
{
    @Autowired
    private MessageService messageService;

   @GetMapping("/info")
    public String getInfo()
    {
        return messageService.getInfoMessage();
    }
}
