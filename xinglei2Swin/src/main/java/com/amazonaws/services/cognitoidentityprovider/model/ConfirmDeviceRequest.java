package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ConfirmDeviceRequest extends AmazonWebServiceRequest implements Serializable {
    private String accessToken;
    private String deviceKey;
    private String deviceName;
    private DeviceSecretVerifierConfigType deviceSecretVerifierConfig;

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public ConfirmDeviceRequest withAccessToken(String str) {
        this.accessToken = str;
        return this;
    }

    public String getDeviceKey() {
        return this.deviceKey;
    }

    public void setDeviceKey(String str) {
        this.deviceKey = str;
    }

    public ConfirmDeviceRequest withDeviceKey(String str) {
        this.deviceKey = str;
        return this;
    }

    public DeviceSecretVerifierConfigType getDeviceSecretVerifierConfig() {
        return this.deviceSecretVerifierConfig;
    }

    public void setDeviceSecretVerifierConfig(DeviceSecretVerifierConfigType deviceSecretVerifierConfigType) {
        this.deviceSecretVerifierConfig = deviceSecretVerifierConfigType;
    }

    public ConfirmDeviceRequest withDeviceSecretVerifierConfig(DeviceSecretVerifierConfigType deviceSecretVerifierConfigType) {
        this.deviceSecretVerifierConfig = deviceSecretVerifierConfigType;
        return this;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public ConfirmDeviceRequest withDeviceName(String str) {
        this.deviceName = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getAccessToken() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AccessToken: ");
            stringBuilder2.append(getAccessToken());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceKey() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceKey: ");
            stringBuilder2.append(getDeviceKey());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceSecretVerifierConfig() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceSecretVerifierConfig: ");
            stringBuilder2.append(getDeviceSecretVerifierConfig());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceName: ");
            stringBuilder2.append(getDeviceName());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((getAccessToken() == null ? 0 : getAccessToken().hashCode()) + 31) * 31) + (getDeviceKey() == null ? 0 : getDeviceKey().hashCode())) * 31;
        if (getDeviceSecretVerifierConfig() == null) {
            i = 0;
        } else {
            i = getDeviceSecretVerifierConfig().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getDeviceName() != null) {
            i2 = getDeviceName().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConfirmDeviceRequest)) {
            return false;
        }
        ConfirmDeviceRequest confirmDeviceRequest = (ConfirmDeviceRequest) obj;
        if (((confirmDeviceRequest.getAccessToken() == null ? 1 : 0) ^ (getAccessToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (confirmDeviceRequest.getAccessToken() != null && !confirmDeviceRequest.getAccessToken().equals(getAccessToken())) {
            return false;
        }
        if (((confirmDeviceRequest.getDeviceKey() == null ? 1 : 0) ^ (getDeviceKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (confirmDeviceRequest.getDeviceKey() != null && !confirmDeviceRequest.getDeviceKey().equals(getDeviceKey())) {
            return false;
        }
        if (((confirmDeviceRequest.getDeviceSecretVerifierConfig() == null ? 1 : 0) ^ (getDeviceSecretVerifierConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (confirmDeviceRequest.getDeviceSecretVerifierConfig() != null && !confirmDeviceRequest.getDeviceSecretVerifierConfig().equals(getDeviceSecretVerifierConfig())) {
            return false;
        }
        if (((confirmDeviceRequest.getDeviceName() == null ? 1 : 0) ^ (getDeviceName() == null ? 1 : 0)) != 0) {
            return false;
        }
        return confirmDeviceRequest.getDeviceName() == null || confirmDeviceRequest.getDeviceName().equals(getDeviceName()) != null;
    }
}
