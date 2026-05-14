package com.example.onex.orchestrator;

import com.example.onex.session.WorkflowContext;
import com.example.onex.session.WorkflowSession;
import com.example.onex.state.StateHandlerResult;
import com.example.onex.state.handler.StateHandler;
import com.example.onex.state.model.WorkflowState;
import lombok.RequiredArgsConstructor;

import java.util.Map;

@RequiredArgsConstructor
public class ConversationOrchestrator {
     private final Map<WorkflowState, StateHandler> stateHandlerMap;
     public StateHandlerResult orchestrate(String userInput,WorkflowSession session) {
         WorkflowState currentState = session.getCurrentState();
         StateHandler handler = stateHandlerMap.get(currentState);

         StateHandlerResult result = handler.handle(session,userInput);
         session.setCurrentState(result.getNextState());
         session.setContext(result.getUpdatedContext());
         return result;

     }
}
