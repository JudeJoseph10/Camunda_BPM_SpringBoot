package com.example.workflow.delegate.mail;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.springframework.stereotype.Component;

@Component
public class ConfirmationEmail {

	public void sendMail(DelegateExecution execution) throws Exception {
		System.out.println("Sending mail that transaction of order of amount " + execution.getVariable("orderTotal")
				+ " is a " + execution.getVariable("paymentStatus"));
	}

}
