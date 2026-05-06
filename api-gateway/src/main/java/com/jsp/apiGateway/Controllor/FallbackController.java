package com.jsp.apiGateway.Controllor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping(value="/fallBack")
    public  String fallBack(){
        return "queue is not success";
    }

}
