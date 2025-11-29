package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ChangePasswordRequest extends AmazonWebServiceRequest implements Serializable {
    private String accessToken;
    private String previousPassword;
    private String proposedPassword;

    public String getPreviousPassword() {
        return this.previousPassword;
    }

    public void setPreviousPassword(String str) {
        this.previousPassword = str;
    }

    public ChangePasswordRequest withPreviousPassword(String str) {
        this.previousPassword = str;
        return this;
    }

    public String getProposedPassword() {
        return this.proposedPassword;
    }

    public void setProposedPassword(String str) {
        this.proposedPassword = str;
    }

    public ChangePasswordRequest withProposedPassword(String str) {
        this.proposedPassword = str;
        return this;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public ChangePasswordRequest withAccessToken(String str) {
        this.accessToken = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getPreviousPassword() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreviousPassword: ");
            stringBuilder2.append(getPreviousPassword());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getProposedPassword() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProposedPassword: ");
            stringBuilder2.append(getProposedPassword());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAccessToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AccessToken: ");
            stringBuilder2.append(getAccessToken());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getPreviousPassword() == null ? 0 : getPreviousPassword().hashCode()) + 31) * 31) + (getProposedPassword() == null ? 0 : getProposedPassword().hashCode())) * 31;
        if (getAccessToken() != null) {
            i = getAccessToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ChangePasswordRequest)) {
            return false;
        }
        ChangePasswordRequest changePasswordRequest = (ChangePasswordRequest) obj;
        if (((changePasswordRequest.getPreviousPassword() == null ? 1 : 0) ^ (getPreviousPassword() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (changePasswordRequest.getPreviousPassword() != null && !changePasswordRequest.getPreviousPassword().equals(getPreviousPassword())) {
            return false;
        }
        if (((changePasswordRequest.getProposedPassword() == null ? 1 : 0) ^ (getProposedPassword() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (changePasswordRequest.getProposedPassword() != null && !changePasswordRequest.getProposedPassword().equals(getProposedPassword())) {
            return false;
        }
        if (((changePasswordRequest.getAccessToken() == null ? 1 : 0) ^ (getAccessToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        return changePasswordRequest.getAccessToken() == null || changePasswordRequest.getAccessToken().equals(getAccessToken()) != null;
    }
}
