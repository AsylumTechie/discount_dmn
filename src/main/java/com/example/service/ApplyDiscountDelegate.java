package com.example.service;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("applyDiscountDelegate")
public class ApplyDiscountDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        System.out.println("Applying Discount...");

        Object discountResult = execution.getVariable("discountResult");

        System.out.println("Discount from decision table: " + discountResult);
        execution.setVariable("finalDiscount", discountResult);
    }
}
