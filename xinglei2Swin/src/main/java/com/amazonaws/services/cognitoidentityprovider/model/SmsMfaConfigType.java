package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class SmsMfaConfigType implements Serializable {
    private String smsAuthenticationMessage;
    private SmsConfigurationType smsConfiguration;

    public String getSmsAuthenticationMessage() {
        return this.smsAuthenticationMessage;
    }

    public void setSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
    }

    public SmsMfaConfigType withSmsAuthenticationMessage(String str) {
        this.smsAuthenticationMessage = str;
        return this;
    }

    public SmsConfigurationType getSmsConfiguration() {
        return this.smsConfiguration;
    }

    public void setSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
    }

    public SmsMfaConfigType withSmsConfiguration(SmsConfigurationType smsConfigurationType) {
        this.smsConfiguration = smsConfigurationType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getSmsAuthenticationMessage() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsAuthenticationMessage: ");
            stringBuilder2.append(getSmsAuthenticationMessage());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSmsConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SmsConfiguration: ");
            stringBuilder2.append(getSmsConfiguration());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        if (getSmsAuthenticationMessage() == null) {
            i = 0;
        } else {
            i = getSmsAuthenticationMessage().hashCode();
        }
        i = (i + 31) * 31;
        if (getSmsConfiguration() != null) {
            i2 = getSmsConfiguration().hashCode();
        }
        return i + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SmsMfaConfigType)) {
            return false;
        }
        SmsMfaConfigType smsMfaConfigType = (SmsMfaConfigType) obj;
        if (((smsMfaConfigType.getSmsAuthenticationMessage() == null ? 1 : 0) ^ (getSmsAuthenticationMessage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (smsMfaConfigType.getSmsAuthenticationMessage() != null && !smsMfaConfigType.getSmsAuthenticationMessage().equals(getSmsAuthenticationMessage())) {
            return false;
        }
        if (((smsMfaConfigType.getSmsConfiguration() == null ? 1 : 0) ^ (getSmsConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        return smsMfaConfigType.getSmsConfiguration() == null || smsMfaConfigType.getSmsConfiguration().equals(getSmsConfiguration()) != null;
    }
}
