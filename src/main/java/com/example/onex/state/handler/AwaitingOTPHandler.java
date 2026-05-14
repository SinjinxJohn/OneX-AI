package com.example.onex.state.handler;

import com.example.onex.session.WorkflowSession;
import com.example.onex.state.StateHandlerResult;
import com.example.onex.state.model.WorkflowState;

public class AwaitingOTPHandler implements StateHandler{

    @Override
    public StateHandlerResult handle(WorkflowSession session, String userInput) {
        if(isValidOTP(userInput)){
            session.getContext().setOtp(userInput);
            if(userInput.equals("1234")){
                return new StateHandlerResult(WorkflowState.AUTHENTICATED,session.getContext(),"USER_AUTHENTICATED");
            }else{
                return new StateHandlerResult(WorkflowState.AWAITING_OTP, session.getContext(), "INCORRECT_OTP");
            }
        }else{
            return new StateHandlerResult(WorkflowState.AWAITING_OTP,session.getContext(),"OTP_INVALID");
        }
    }
    public static boolean isValidOTP(String str) {
        return str != null && str.matches("\\d{4}");
    }
}
