package com.example.controller;

import org.camunda.bpm.engine.DecisionService;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/discount")
public class DiscountController {

    @Autowired
    private RuntimeService runtimeService;


    @Autowired
    private DecisionService decisionService;

    @PostMapping("/start")
    public Map<String, Object> startDiscountProcess(@RequestBody Map<String, Object> request) {
        var result = decisionService.evaluateDecisionByKey("discount_decision")
                .variables(request)
                .evaluate()
                .getSingleEntry();

        runtimeService.startProcessInstanceByKey("discount_process", request);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Discount process executed successfully!");
        response.put("input", request);
        response.put("discount", result);

        return response;
    }

//    @GetMapping("/test")
//    public Map<String, Object> testDiscountProcess() {
//        Map<String, Object> variables = new HashMap<>();
//        variables.put("customerType", "PREMIUM");
//        variables.put("purchaseAmount", 2000);
//        variables.put("couponUsed", false);
//        runtimeService.startProcessInstanceByKey("discount_process", variables);
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("message", "Process started with test data!");
//        return response;
//    }
}
