package com.mycompany.myfirstapp.controller;

import com.mycompany.myfirstapp.service.interfaces.AddService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class AddController {

    private final AddService addService;

    private final ApplicationContext applicationContext;

    @GetMapping("/add")
    public int addGet(@RequestParam int val1, @RequestParam int val2) {
        log.info("AddController.addGet() called with val1:{}, val2:{}", val1, val2);
        log.info("AddController.addGet() calling addService reference:{}", addService);
        int result = addService.add(val1, val2);
        log.info("AddControlle.addGet() received result from AddService:{}", result);
        log.info("AddController.addGet() result:{}", result);
        return result;
    }

    // also subtract two numbers and return the result in the response body
    @GetMapping("/subtract")
    public int subtractGet(@RequestParam int val1, @RequestParam int val2) {
        log.info("AddController.subtractGet() called with val1:{}, val2:{}", val1, val2);
        int result = val1 - val2;
        log.info("AddController.subtractGet() result:{}", result);
        return result;
    }

    //postConstruct method to log the application context
    @PostConstruct
    public void init() {
        log.info("MathController.init() appliationContext:{}", applicationContext);
    }
}
