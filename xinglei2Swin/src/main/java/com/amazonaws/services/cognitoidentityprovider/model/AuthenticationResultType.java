package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class AuthenticationResultType implements Serializable {
    private String accessToken;
    private Integer expiresIn;
    private String idToken;
    private NewDeviceMetadataType newDeviceMetadata;
    private String refreshToken;
    private String tokenType;

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public AuthenticationResultType withAccessToken(String str) {
        this.accessToken = str;
        return this;
    }

    public Integer getExpiresIn() {
        return this.expiresIn;
    }

    public void setExpiresIn(Integer num) {
        this.expiresIn = num;
    }

    public AuthenticationResultType withExpiresIn(Integer num) {
        this.expiresIn = num;
        return this;
    }

    public String getTokenType() {
        return this.tokenType;
    }

    public void setTokenType(String str) {
        this.tokenType = str;
    }

    public AuthenticationResultType withTokenType(String str) {
        this.tokenType = str;
        return this;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public AuthenticationResultType withRefreshToken(String str) {
        this.refreshToken = str;
        return this;
    }

    public String getIdToken() {
        return this.idToken;
    }

    public void setIdToken(String str) {
        this.idToken = str;
    }

    public AuthenticationResultType withIdToken(String str) {
        this.idToken = str;
        return this;
    }

    public NewDeviceMetadataType getNewDeviceMetadata() {
        return this.newDeviceMetadata;
    }

    public void setNewDeviceMetadata(NewDeviceMetadataType newDeviceMetadataType) {
        this.newDeviceMetadata = newDeviceMetadataType;
    }

    public AuthenticationResultType withNewDeviceMetadata(NewDeviceMetadataType newDeviceMetadataType) {
        this.newDeviceMetadata = newDeviceMetadataType;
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
        if (getExpiresIn() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ExpiresIn: ");
            stringBuilder2.append(getExpiresIn());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getTokenType() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TokenType: ");
            stringBuilder2.append(getTokenType());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRefreshToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RefreshToken: ");
            stringBuilder2.append(getRefreshToken());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getIdToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdToken: ");
            stringBuilder2.append(getIdToken());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getNewDeviceMetadata() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("NewDeviceMetadata: ");
            stringBuilder2.append(getNewDeviceMetadata());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((getAccessToken() == null ? 0 : getAccessToken().hashCode()) + 31) * 31) + (getExpiresIn() == null ? 0 : getExpiresIn().hashCode())) * 31) + (getTokenType() == null ? 0 : getTokenType().hashCode())) * 31) + (getRefreshToken() == null ? 0 : getRefreshToken().hashCode())) * 31) + (getIdToken() == null ? 0 : getIdToken().hashCode())) * 31;
        if (getNewDeviceMetadata() != null) {
            i = getNewDeviceMetadata().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AuthenticationResultType)) {
            return false;
        }
        AuthenticationResultType authenticationResultType = (AuthenticationResultType) obj;
        if (((authenticationResultType.getAccessToken() == null ? 1 : 0) ^ (getAccessToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authenticationResultType.getAccessToken() != null && !authenticationResultType.getAccessToken().equals(getAccessToken())) {
            return false;
        }
        if (((authenticationResultType.getExpiresIn() == null ? 1 : 0) ^ (getExpiresIn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authenticationResultType.getExpiresIn() != null && !authenticationResultType.getExpiresIn().equals(getExpiresIn())) {
            return false;
        }
        if (((authenticationResultType.getTokenType() == null ? 1 : 0) ^ (getTokenType() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authenticationResultType.getTokenType() != null && !authenticationResultType.getTokenType().equals(getTokenType())) {
            return false;
        }
        if (((authenticationResultType.getRefreshToken() == null ? 1 : 0) ^ (getRefreshToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authenticationResultType.getRefreshToken() != null && !authenticationResultType.getRefreshToken().equals(getRefreshToken())) {
            return false;
        }
        if (((authenticationResultType.getIdToken() == null ? 1 : 0) ^ (getIdToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (authenticationResultType.getIdToken() != null && !authenticationResultType.getIdToken().equals(getIdToken())) {
            return false;
        }
        if (((authenticationResultType.getNewDeviceMetadata() == null ? 1 : 0) ^ (getNewDeviceMetadata() == null ? 1 : 0)) != 0) {
            return false;
        }
        return authenticationResultType.getNewDeviceMetadata() == null || authenticationResultType.getNewDeviceMetadata().equals(getNewDeviceMetadata()) != null;
    }
}
