package com.example.ProductService.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// this class will be hosting a set of http methods  /
@RestController
@RequestMapping("/say")
public class SampleController {

    @GetMapping("/hello/{name}")
//    adding the parameter
    public String sayHello(@PathVariable("name") String name)
    {
        return "Hello" + name ;
     }

    @GetMapping("/bye/{nam}/{ta}")
//     we can add multiple path variable
    public String sayBye(
            @PathVariable("nam") String xyz )
//            @PathVariable("ta") String tadh )
    {
        return "Bye everyone" + xyz ;
//        return "Bye everyone" + tadh ;
    }
}
