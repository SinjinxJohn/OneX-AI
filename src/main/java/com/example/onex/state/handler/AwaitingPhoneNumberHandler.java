package com.example.onex.state.handler;

import com.example.onex.session.WorkflowSession;
import com.example.onex.state.StateHandlerResult;
import com.example.onex.state.model.WorkflowState;

public class AwaitingPhoneNumberHandler implements StateHandler {


    @Override
    public StateHandlerResult handle(WorkflowSession session, String userInput) {
        if(isValid10DigitNumber(userInput)){
            session.getContext().setPhone(userInput);
            return new StateHandlerResult(WorkflowState.AWAITING_OTP,session.getContext(),"OTP_SENT");
        }else{
            return new StateHandlerResult(WorkflowState.AWAITING_PHONE_NUMBER, session.getContext(), "INVALID_PHONE");
        }
    }

    public static boolean isValid10DigitNumber(String str) {
        return str != null && str.matches("\\d{10}");
    }
}
