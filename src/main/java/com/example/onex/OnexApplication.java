package com.example.onex;

import com.example.onex.orchestrator.ConversationOrchestrator;
import com.example.onex.session.WorkflowContext;
import com.example.onex.session.WorkflowSession;
import com.example.onex.state.StateHandlerResult;
import com.example.onex.state.handler.AwaitingOTPHandler;
import com.example.onex.state.handler.AwaitingPhoneNumberHandler;
import com.example.onex.state.handler.StateHandler;
import com.example.onex.state.model.WorkflowState;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class OnexApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnexApplication.class, args);
        test();

	}
    public static void test(){
        Map<WorkflowState, StateHandler> handlers = new HashMap<>();


        handlers.put(WorkflowState.AWAITING_PHONE_NUMBER,new AwaitingPhoneNumberHandler());
        handlers.put(WorkflowState.AWAITING_OTP,new AwaitingOTPHandler());

        ConversationOrchestrator orchestrator = new ConversationOrchestrator(handlers);

        WorkflowSession session = new WorkflowSession("1",WorkflowState.AWAITING_PHONE_NUMBER, new WorkflowContext(), LocalDateTime.now(),LocalDateTime.now());
        StateHandlerResult result = orchestrator.orchestrate("7011881346",session);
        System.out.println(result.getNextState()+ " " + result.getResponseType() + " " +  result.getUpdatedContext().toString());
        StateHandlerResult otpResult =
                orchestrator.orchestrate(
                        "123434",
                        session
                );
        System.out.println(otpResult.getNextState()+ " " + otpResult.getResponseType() + " " +  otpResult.getUpdatedContext().toString());

    }

}
