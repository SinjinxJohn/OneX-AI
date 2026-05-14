package com.example.onex.state.handler;

import com.example.onex.session.WorkflowSession;
import com.example.onex.state.StateHandlerResult;
import com.example.onex.state.model.WorkflowState;

public interface StateHandler {
//    WorkflowState getSupportedState();
    StateHandlerResult handle(WorkflowSession session, String userInput);
}
