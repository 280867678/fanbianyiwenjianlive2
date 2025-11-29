package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class RegisterDeviceResult implements Serializable {
    private String deviceId;

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public RegisterDeviceResult withDeviceId(String str) {
        this.deviceId = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getDeviceId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceId: ");
            stringBuilder2.append(getDeviceId());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getDeviceId() == null ? 0 : getDeviceId().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RegisterDeviceResult)) {
            return false;
        }
        RegisterDeviceResult registerDeviceResult = (RegisterDeviceResult) obj;
        if (((registerDeviceResult.getDeviceId() == null ? 1 : 0) ^ (getDeviceId() == null ? 1 : 0)) != 0) {
            return false;
        }
        return registerDeviceResult.getDeviceId() == null || registerDeviceResult.getDeviceId().equals(getDeviceId()) != null;
    }
}
