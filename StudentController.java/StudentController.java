
package com.marvellous.StudentAPI.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to Marvellous Student API";
    }

    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {
        return "Student id: " + id;
    }
}
