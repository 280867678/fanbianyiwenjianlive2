package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class VerifySoftwareTokenRequest extends AmazonWebServiceRequest implements Serializable {
    private String accessToken;
    private String friendlyDeviceName;
    private String session;
    private String userCode;

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public VerifySoftwareTokenRequest withAccessToken(String str) {
        this.accessToken = str;
        return this;
    }

    public String getSession() {
        return this.session;
    }

    public void setSession(String str) {
        this.session = str;
    }

    public VerifySoftwareTokenRequest withSession(String str) {
        this.session = str;
        return this;
    }

    public String getUserCode() {
        return this.userCode;
    }

    public void setUserCode(String str) {
        this.userCode = str;
    }

    public VerifySoftwareTokenRequest withUserCode(String str) {
        this.userCode = str;
        return this;
    }

    public String getFriendlyDeviceName() {
        return this.friendlyDeviceName;
    }

    public void setFriendlyDeviceName(String str) {
        this.friendlyDeviceName = str;
    }

    public VerifySoftwareTokenRequest withFriendlyDeviceName(String str) {
        this.friendlyDeviceName = str;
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
        if (getSession() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Session: ");
            stringBuilder2.append(getSession());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserCode() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserCode: ");
            stringBuilder2.append(getUserCode());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getFriendlyDeviceName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("FriendlyDeviceName: ");
            stringBuilder2.append(getFriendlyDeviceName());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((getAccessToken() == null ? 0 : getAccessToken().hashCode()) + 31) * 31) + (getSession() == null ? 0 : getSession().hashCode())) * 31) + (getUserCode() == null ? 0 : getUserCode().hashCode())) * 31;
        if (getFriendlyDeviceName() != null) {
            i = getFriendlyDeviceName().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof VerifySoftwareTokenRequest)) {
            return false;
        }
        VerifySoftwareTokenRequest verifySoftwareTokenRequest = (VerifySoftwareTokenRequest) obj;
        if (((verifySoftwareTokenRequest.getAccessToken() == null ? 1 : 0) ^ (getAccessToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verifySoftwareTokenRequest.getAccessToken() != null && !verifySoftwareTokenRequest.getAccessToken().equals(getAccessToken())) {
            return false;
        }
        if (((verifySoftwareTokenRequest.getSession() == null ? 1 : 0) ^ (getSession() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verifySoftwareTokenRequest.getSession() != null && !verifySoftwareTokenRequest.getSession().equals(getSession())) {
            return false;
        }
        if (((verifySoftwareTokenRequest.getUserCode() == null ? 1 : 0) ^ (getUserCode() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (verifySoftwareTokenRequest.getUserCode() != null && !verifySoftwareTokenRequest.getUserCode().equals(getUserCode())) {
            return false;
        }
        if (((verifySoftwareTokenRequest.getFriendlyDeviceName() == null ? 1 : 0) ^ (getFriendlyDeviceName() == null ? 1 : 0)) != 0) {
            return false;
        }
        return verifySoftwareTokenRequest.getFriendlyDeviceName() == null || verifySoftwareTokenRequest.getFriendlyDeviceName().equals(getFriendlyDeviceName()) != null;
    }
}
