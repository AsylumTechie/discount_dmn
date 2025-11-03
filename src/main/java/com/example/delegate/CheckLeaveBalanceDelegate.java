package com.example.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("checkLeaveBalanceDelegate")
public class CheckLeaveBalanceDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        System.out.println("Checking leave balance...");
        execution.setVariable("leaveApproved", true);
    }
}
