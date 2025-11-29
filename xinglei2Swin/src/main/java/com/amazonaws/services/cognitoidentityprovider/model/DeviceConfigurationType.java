package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DeviceConfigurationType implements Serializable {
    private Boolean challengeRequiredOnNewDevice;
    private Boolean deviceOnlyRememberedOnUserPrompt;

    public Boolean isChallengeRequiredOnNewDevice() {
        return this.challengeRequiredOnNewDevice;
    }

    public Boolean getChallengeRequiredOnNewDevice() {
        return this.challengeRequiredOnNewDevice;
    }

    public void setChallengeRequiredOnNewDevice(Boolean bool) {
        this.challengeRequiredOnNewDevice = bool;
    }

    public DeviceConfigurationType withChallengeRequiredOnNewDevice(Boolean bool) {
        this.challengeRequiredOnNewDevice = bool;
        return this;
    }

    public Boolean isDeviceOnlyRememberedOnUserPrompt() {
        return this.deviceOnlyRememberedOnUserPrompt;
    }

    public Boolean getDeviceOnlyRememberedOnUserPrompt() {
        return this.deviceOnlyRememberedOnUserPrompt;
    }

    public void setDeviceOnlyRememberedOnUserPrompt(Boolean bool) {
        this.deviceOnlyRememberedOnUserPrompt = bool;
    }

    public DeviceConfigurationType withDeviceOnlyRememberedOnUserPrompt(Boolean bool) {
        this.deviceOnlyRememberedOnUserPrompt = bool;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getChallengeRequiredOnNewDevice() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ChallengeRequiredOnNewDevice: ");
            stringBuilder2.append(getChallengeRequiredOnNewDevice());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceOnlyRememberedOnUserPrompt() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceOnlyRememberedOnUserPrompt: ");
            stringBuilder2.append(getDeviceOnlyRememberedOnUserPrompt());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        if (getChallengeRequiredOnNewDevice() == null) {
            i = 0;
        } else {
            i = getChallengeRequiredOnNewDevice().hashCode();
        }
        i = (i + 31) * 31;
        if (getDeviceOnlyRememberedOnUserPrompt() != null) {
            i2 = getDeviceOnlyRememberedOnUserPrompt().hashCode();
        }
        return i + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeviceConfigurationType)) {
            return false;
        }
        DeviceConfigurationType deviceConfigurationType = (DeviceConfigurationType) obj;
        if (((deviceConfigurationType.getChallengeRequiredOnNewDevice() == null ? 1 : 0) ^ (getChallengeRequiredOnNewDevice() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (deviceConfigurationType.getChallengeRequiredOnNewDevice() != null && !deviceConfigurationType.getChallengeRequiredOnNewDevice().equals(getChallengeRequiredOnNewDevice())) {
            return false;
        }
        if (((deviceConfigurationType.getDeviceOnlyRememberedOnUserPrompt() == null ? 1 : 0) ^ (getDeviceOnlyRememberedOnUserPrompt() == null ? 1 : 0)) != 0) {
            return false;
        }
        return deviceConfigurationType.getDeviceOnlyRememberedOnUserPrompt() == null || deviceConfigurationType.getDeviceOnlyRememberedOnUserPrompt().equals(getDeviceOnlyRememberedOnUserPrompt()) != null;
    }
}
