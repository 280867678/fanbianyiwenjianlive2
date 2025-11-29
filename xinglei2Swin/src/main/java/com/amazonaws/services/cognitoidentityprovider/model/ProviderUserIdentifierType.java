package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class ProviderUserIdentifierType implements Serializable {
    private String providerAttributeName;
    private String providerAttributeValue;
    private String providerName;

    public String getProviderName() {
        return this.providerName;
    }

    public void setProviderName(String str) {
        this.providerName = str;
    }

    public ProviderUserIdentifierType withProviderName(String str) {
        this.providerName = str;
        return this;
    }

    public String getProviderAttributeName() {
        return this.providerAttributeName;
    }

    public void setProviderAttributeName(String str) {
        this.providerAttributeName = str;
    }

    public ProviderUserIdentifierType withProviderAttributeName(String str) {
        this.providerAttributeName = str;
        return this;
    }

    public String getProviderAttributeValue() {
        return this.providerAttributeValue;
    }

    public void setProviderAttributeValue(String str) {
        this.providerAttributeValue = str;
    }

    public ProviderUserIdentifierType withProviderAttributeValue(String str) {
        this.providerAttributeValue = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getProviderName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProviderName: ");
            stringBuilder2.append(getProviderName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getProviderAttributeName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProviderAttributeName: ");
            stringBuilder2.append(getProviderAttributeName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getProviderAttributeValue() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ProviderAttributeValue: ");
            stringBuilder2.append(getProviderAttributeValue());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getProviderName() == null ? 0 : getProviderName().hashCode()) + 31) * 31) + (getProviderAttributeName() == null ? 0 : getProviderAttributeName().hashCode())) * 31;
        if (getProviderAttributeValue() != null) {
            i = getProviderAttributeValue().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ProviderUserIdentifierType)) {
            return false;
        }
        ProviderUserIdentifierType providerUserIdentifierType = (ProviderUserIdentifierType) obj;
        if (((providerUserIdentifierType.getProviderName() == null ? 1 : 0) ^ (getProviderName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (providerUserIdentifierType.getProviderName() != null && !providerUserIdentifierType.getProviderName().equals(getProviderName())) {
            return false;
        }
        if (((providerUserIdentifierType.getProviderAttributeName() == null ? 1 : 0) ^ (getProviderAttributeName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (providerUserIdentifierType.getProviderAttributeName() != null && !providerUserIdentifierType.getProviderAttributeName().equals(getProviderAttributeName())) {
            return false;
        }
        if (((providerUserIdentifierType.getProviderAttributeValue() == null ? 1 : 0) ^ (getProviderAttributeValue() == null ? 1 : 0)) != 0) {
            return false;
        }
        return providerUserIdentifierType.getProviderAttributeValue() == null || providerUserIdentifierType.getProviderAttributeValue().equals(getProviderAttributeValue()) != null;
    }
}
