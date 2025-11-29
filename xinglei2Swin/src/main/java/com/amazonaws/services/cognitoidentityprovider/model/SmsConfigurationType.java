package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class SmsConfigurationType implements Serializable {
    private String externalId;
    private String snsCallerArn;

    public String getSnsCallerArn() {
        return this.snsCallerArn;
    }

    public void setSnsCallerArn(String str) {
        this.snsCallerArn = str;
    }

    public SmsConfigurationType withSnsCallerArn(String str) {
        this.snsCallerArn = str;
        return this;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public void setExternalId(String str) {
        this.externalId = str;
    }

    public SmsConfigurationType withExternalId(String str) {
        this.externalId = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getSnsCallerArn() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SnsCallerArn: ");
            stringBuilder2.append(getSnsCallerArn());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getExternalId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ExternalId: ");
            stringBuilder2.append(getExternalId());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getSnsCallerArn() == null ? 0 : getSnsCallerArn().hashCode()) + 31) * 31;
        if (getExternalId() != null) {
            i = getExternalId().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SmsConfigurationType)) {
            return false;
        }
        SmsConfigurationType smsConfigurationType = (SmsConfigurationType) obj;
        if (((smsConfigurationType.getSnsCallerArn() == null ? 1 : 0) ^ (getSnsCallerArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (smsConfigurationType.getSnsCallerArn() != null && !smsConfigurationType.getSnsCallerArn().equals(getSnsCallerArn())) {
            return false;
        }
        if (((smsConfigurationType.getExternalId() == null ? 1 : 0) ^ (getExternalId() == null ? 1 : 0)) != 0) {
            return false;
        }
        return smsConfigurationType.getExternalId() == null || smsConfigurationType.getExternalId().equals(getExternalId()) != null;
    }
}
