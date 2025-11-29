package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class NumberAttributeConstraintsType implements Serializable {
    private String maxValue;
    private String minValue;

    public String getMinValue() {
        return this.minValue;
    }

    public void setMinValue(String str) {
        this.minValue = str;
    }

    public NumberAttributeConstraintsType withMinValue(String str) {
        this.minValue = str;
        return this;
    }

    public String getMaxValue() {
        return this.maxValue;
    }

    public void setMaxValue(String str) {
        this.maxValue = str;
    }

    public NumberAttributeConstraintsType withMaxValue(String str) {
        this.maxValue = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getMinValue() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MinValue: ");
            stringBuilder2.append(getMinValue());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMaxValue() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MaxValue: ");
            stringBuilder2.append(getMaxValue());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getMinValue() == null ? 0 : getMinValue().hashCode()) + 31) * 31;
        if (getMaxValue() != null) {
            i = getMaxValue().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NumberAttributeConstraintsType)) {
            return false;
        }
        NumberAttributeConstraintsType numberAttributeConstraintsType = (NumberAttributeConstraintsType) obj;
        if (((numberAttributeConstraintsType.getMinValue() == null ? 1 : 0) ^ (getMinValue() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (numberAttributeConstraintsType.getMinValue() != null && !numberAttributeConstraintsType.getMinValue().equals(getMinValue())) {
            return false;
        }
        if (((numberAttributeConstraintsType.getMaxValue() == null ? 1 : 0) ^ (getMaxValue() == null ? 1 : 0)) != 0) {
            return false;
        }
        return numberAttributeConstraintsType.getMaxValue() == null || numberAttributeConstraintsType.getMaxValue().equals(getMaxValue()) != null;
    }
}
