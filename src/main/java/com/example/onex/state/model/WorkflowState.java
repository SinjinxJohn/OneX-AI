package com.example.onex.state.model;

public enum WorkflowState {
    START,
    AWAITING_PHONE_NUMBER,
    AWAITING_OTP,
    AUTHENTICATED,
    AWAITING_DEVICE_SELECTION,
    DEVICE_SELECTED
}
