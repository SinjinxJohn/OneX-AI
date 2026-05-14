package com.example.onex.session;

import com.example.onex.state.model.WorkflowState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class WorkflowSession {
    private String sessionId;
    private WorkflowState currentState;
    private WorkflowContext context;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
