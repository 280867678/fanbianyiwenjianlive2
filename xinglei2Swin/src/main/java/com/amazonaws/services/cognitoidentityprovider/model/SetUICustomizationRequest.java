package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.nio.ByteBuffer;

public class SetUICustomizationRequest extends AmazonWebServiceRequest implements Serializable {
    private String cSS;
    private String clientId;
    private ByteBuffer imageFile;
    private String userPoolId;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public SetUICustomizationRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public SetUICustomizationRequest withClientId(String str) {
        this.clientId = str;
        return this;
    }

    public String getCSS() {
        return this.cSS;
    }

    public void setCSS(String str) {
        this.cSS = str;
    }

    public SetUICustomizationRequest withCSS(String str) {
        this.cSS = str;
        return this;
    }

    public ByteBuffer getImageFile() {
        return this.imageFile;
    }

    public void setImageFile(ByteBuffer byteBuffer) {
        this.imageFile = byteBuffer;
    }

    public SetUICustomizationRequest withImageFile(ByteBuffer byteBuffer) {
        this.imageFile = byteBuffer;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getUserPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolId: ");
            stringBuilder2.append(getUserPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getClientId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ClientId: ");
            stringBuilder2.append(getClientId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCSS() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CSS: ");
            stringBuilder2.append(getCSS());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getImageFile() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ImageFile: ");
            stringBuilder2.append(getImageFile());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getClientId() == null ? 0 : getClientId().hashCode())) * 31) + (getCSS() == null ? 0 : getCSS().hashCode())) * 31;
        if (getImageFile() != null) {
            i = getImageFile().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SetUICustomizationRequest)) {
            return false;
        }
        SetUICustomizationRequest setUICustomizationRequest = (SetUICustomizationRequest) obj;
        if (((setUICustomizationRequest.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setUICustomizationRequest.getUserPoolId() != null && !setUICustomizationRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((setUICustomizationRequest.getClientId() == null ? 1 : 0) ^ (getClientId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setUICustomizationRequest.getClientId() != null && !setUICustomizationRequest.getClientId().equals(getClientId())) {
            return false;
        }
        if (((setUICustomizationRequest.getCSS() == null ? 1 : 0) ^ (getCSS() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (setUICustomizationRequest.getCSS() != null && !setUICustomizationRequest.getCSS().equals(getCSS())) {
            return false;
        }
        if (((setUICustomizationRequest.getImageFile() == null ? 1 : 0) ^ (getImageFile() == null ? 1 : 0)) != 0) {
            return false;
        }
        return setUICustomizationRequest.getImageFile() == null || setUICustomizationRequest.getImageFile().equals(getImageFile()) != null;
    }
}
