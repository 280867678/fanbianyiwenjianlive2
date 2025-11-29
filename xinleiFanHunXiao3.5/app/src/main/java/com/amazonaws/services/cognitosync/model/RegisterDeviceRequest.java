package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.AmazonWebServiceRequest;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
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
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getIdentityPoolId() != null) {
            sb.append("IdentityPoolId: " + getIdentityPoolId() + CommonUtils.COMMA_STR);
        }
        if (getIdentityId() != null) {
            sb.append("IdentityId: " + getIdentityId() + CommonUtils.COMMA_STR);
        }
        if (getPlatform() != null) {
            sb.append("Platform: " + getPlatform() + CommonUtils.COMMA_STR);
        }
        if (getToken() != null) {
            sb.append("Token: " + getToken());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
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
        if ((registerDeviceRequest.getIdentityPoolId() == null) ^ (getIdentityPoolId() == null)) {
            return false;
        }
        if (registerDeviceRequest.getIdentityPoolId() != null && !registerDeviceRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if ((registerDeviceRequest.getIdentityId() == null) ^ (getIdentityId() == null)) {
            return false;
        }
        if (registerDeviceRequest.getIdentityId() != null && !registerDeviceRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if ((registerDeviceRequest.getPlatform() == null) ^ (getPlatform() == null)) {
            return false;
        }
        if (registerDeviceRequest.getPlatform() != null && !registerDeviceRequest.getPlatform().equals(getPlatform())) {
            return false;
        }
        if ((registerDeviceRequest.getToken() == null) ^ (getToken() == null)) {
            return false;
        }
        return registerDeviceRequest.getToken() == null || registerDeviceRequest.getToken().equals(getToken());
    }
}
