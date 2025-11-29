package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DeviceSecretVerifierConfigType implements Serializable {
    private String passwordVerifier;
    private String salt;

    public String getPasswordVerifier() {
        return this.passwordVerifier;
    }

    public void setPasswordVerifier(String str) {
        this.passwordVerifier = str;
    }

    public DeviceSecretVerifierConfigType withPasswordVerifier(String str) {
        this.passwordVerifier = str;
        return this;
    }

    public String getSalt() {
        return this.salt;
    }

    public void setSalt(String str) {
        this.salt = str;
    }

    public DeviceSecretVerifierConfigType withSalt(String str) {
        this.salt = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getPasswordVerifier() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PasswordVerifier: ");
            stringBuilder2.append(getPasswordVerifier());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSalt() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Salt: ");
            stringBuilder2.append(getSalt());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getPasswordVerifier() == null ? 0 : getPasswordVerifier().hashCode()) + 31) * 31;
        if (getSalt() != null) {
            i = getSalt().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeviceSecretVerifierConfigType)) {
            return false;
        }
        DeviceSecretVerifierConfigType deviceSecretVerifierConfigType = (DeviceSecretVerifierConfigType) obj;
        if (((deviceSecretVerifierConfigType.getPasswordVerifier() == null ? 1 : 0) ^ (getPasswordVerifier() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (deviceSecretVerifierConfigType.getPasswordVerifier() != null && !deviceSecretVerifierConfigType.getPasswordVerifier().equals(getPasswordVerifier())) {
            return false;
        }
        if (((deviceSecretVerifierConfigType.getSalt() == null ? 1 : 0) ^ (getSalt() == null ? 1 : 0)) != 0) {
            return false;
        }
        return deviceSecretVerifierConfigType.getSalt() == null || deviceSecretVerifierConfigType.getSalt().equals(getSalt()) != null;
    }
}
