package com.chip.learning;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class FirstController {

    @GetMapping("/hello")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String sayHello(
    ){
        return "Hello World!";
    }

    @GetMapping("/hello/{user-name}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String sayHello(
           @PathVariable("user-name") String userName,
           @RequestParam("stmt") String statement
    ){
        return "Hello " + userName + "! " + statement;
    }

    @PostMapping("/post")
    public String post(
            @RequestBody OrderRecord message
    ) {
        return "The order is " + message.toString ();
    }
}
