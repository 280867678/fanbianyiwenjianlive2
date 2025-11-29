package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class RegisterDeviceRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityId;
    private String identityPoolId;
    private String platform;
    private String token;

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public void setIdentityPoolId(String str) {
        this.identityPoolId = str;
    }

    public RegisterDeviceRequest withIdentityPoolId(String str) {
        this.identityPoolId = str;
        return this;
    }

    public String getIdentityId() {
        return this.identityId;
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public RegisterDeviceRequest withIdentityId(String str) {
        this.identityId = str;
        return this;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public RegisterDeviceRequest withPlatform(String str) {
        this.platform = str;
        return this;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform.toString();
    }

    public RegisterDeviceRequest withPlatform(Platform platform) {
        this.platform = platform.toString();
        return this;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public RegisterDeviceRequest withToken(String str) {
        this.token = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getIdentityPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityPoolId: ");
            stringBuilder2.append(getIdentityPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getIdentityId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityId: ");
            stringBuilder2.append(getIdentityId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPlatform() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Platform: ");
            stringBuilder2.append(getPlatform());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Token: ");
            stringBuilder2.append(getToken());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((getIdentityPoolId() == null ? 0 : getIdentityPoolId().hashCode()) + 31) * 31) + (getIdentityId() == null ? 0 : getIdentityId().hashCode())) * 31) + (getPlatform() == null ? 0 : getPlatform().hashCode())) * 31;
        if (getToken() != null) {
            i = getToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RegisterDeviceRequest)) {
            return false;
        }
        RegisterDeviceRequest registerDeviceRequest = (RegisterDeviceRequest) obj;
        if (((registerDeviceRequest.getIdentityPoolId() == null ? 1 : 0) ^ (getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (registerDeviceRequest.getIdentityPoolId() != null && !registerDeviceRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if (((registerDeviceRequest.getIdentityId() == null ? 1 : 0) ^ (getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (registerDeviceRequest.getIdentityId() != null && !registerDeviceRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if (((registerDeviceRequest.getPlatform() == null ? 1 : 0) ^ (getPlatform() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (registerDeviceRequest.getPlatform() != null && !registerDeviceRequest.getPlatform().equals(getPlatform())) {
            return false;
        }
        if (((registerDeviceRequest.getToken() == null ? 1 : 0) ^ (getToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        return registerDeviceRequest.getToken() == null || registerDeviceRequest.getToken().equals(getToken()) != null;
    }
}
