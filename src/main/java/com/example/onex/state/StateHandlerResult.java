package com.example.onex.state;

import com.example.onex.session.WorkflowContext;
import com.example.onex.state.model.WorkflowState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class StateHandlerResult {
    private WorkflowState nextState;
    private WorkflowContext updatedContext;
    private String responseType;
}
