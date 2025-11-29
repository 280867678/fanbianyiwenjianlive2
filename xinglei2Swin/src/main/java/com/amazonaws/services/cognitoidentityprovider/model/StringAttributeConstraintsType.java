package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class StringAttributeConstraintsType implements Serializable {
    private String maxLength;
    private String minLength;

    public String getMinLength() {
        return this.minLength;
    }

    public void setMinLength(String str) {
        this.minLength = str;
    }

    public StringAttributeConstraintsType withMinLength(String str) {
        this.minLength = str;
        return this;
    }

    public String getMaxLength() {
        return this.maxLength;
    }

    public void setMaxLength(String str) {
        this.maxLength = str;
    }

    public StringAttributeConstraintsType withMaxLength(String str) {
        this.maxLength = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getMinLength() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MinLength: ");
            stringBuilder2.append(getMinLength());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMaxLength() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MaxLength: ");
            stringBuilder2.append(getMaxLength());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getMinLength() == null ? 0 : getMinLength().hashCode()) + 31) * 31;
        if (getMaxLength() != null) {
            i = getMaxLength().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof StringAttributeConstraintsType)) {
            return false;
        }
        StringAttributeConstraintsType stringAttributeConstraintsType = (StringAttributeConstraintsType) obj;
        if (((stringAttributeConstraintsType.getMinLength() == null ? 1 : 0) ^ (getMinLength() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (stringAttributeConstraintsType.getMinLength() != null && !stringAttributeConstraintsType.getMinLength().equals(getMinLength())) {
            return false;
        }
        if (((stringAttributeConstraintsType.getMaxLength() == null ? 1 : 0) ^ (getMaxLength() == null ? 1 : 0)) != 0) {
            return false;
        }
        return stringAttributeConstraintsType.getMaxLength() == null || stringAttributeConstraintsType.getMaxLength().equals(getMaxLength()) != null;
    }
}
