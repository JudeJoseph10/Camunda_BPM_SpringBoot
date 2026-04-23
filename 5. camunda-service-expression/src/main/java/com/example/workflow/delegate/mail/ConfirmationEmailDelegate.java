package com.example.workflow.delegate.mail;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class ConfirmationEmailDelegate implements JavaDelegate {

	@Override
	public void execute(DelegateExecution execution) throws Exception {
		System.out.println("Sending mail that transaction of order of amount " + execution.getVariable("orderTotal")
				+ " is a " + execution.getVariable("paymentStatus"));
	}
}
