package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class AdminGetDeviceResult implements Serializable {
    private DeviceType device;

    public DeviceType getDevice() {
        return this.device;
    }

    public void setDevice(DeviceType deviceType) {
        this.device = deviceType;
    }

    public AdminGetDeviceResult withDevice(DeviceType deviceType) {
        this.device = deviceType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getDevice() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Device: ");
            stringBuilder2.append(getDevice());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getDevice() == null ? 0 : getDevice().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AdminGetDeviceResult)) {
            return false;
        }
        AdminGetDeviceResult adminGetDeviceResult = (AdminGetDeviceResult) obj;
        if (((adminGetDeviceResult.getDevice() == null ? 1 : 0) ^ (getDevice() == null ? 1 : 0)) != 0) {
            return false;
        }
        return adminGetDeviceResult.getDevice() == null || adminGetDeviceResult.getDevice().equals(getDevice()) != null;
    }
}
