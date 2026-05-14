package com.example.onex.session;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WorkflowContext {
    private String phone;
    private String otp;
    private String authToken;
    private List<Device> deviceList;
    private String selectedDeviceId;

    @Override
    public String toString() {
        return "WorkflowContext:(" +"phone:" + phone + ",otp:" + otp + ",authToken:" + authToken + ",deviceList:"+deviceList+ ",selectedDeviceId:"+selectedDeviceId + ")";
    }
}
