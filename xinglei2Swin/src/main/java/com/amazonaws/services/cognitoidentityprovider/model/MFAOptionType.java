package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class MFAOptionType implements Serializable {
    private String attributeName;
    private String deliveryMedium;

    public String getDeliveryMedium() {
        return this.deliveryMedium;
    }

    public void setDeliveryMedium(String str) {
        this.deliveryMedium = str;
    }

    public MFAOptionType withDeliveryMedium(String str) {
        this.deliveryMedium = str;
        return this;
    }

    public void setDeliveryMedium(DeliveryMediumType deliveryMediumType) {
        this.deliveryMedium = deliveryMediumType.toString();
    }

    public MFAOptionType withDeliveryMedium(DeliveryMediumType deliveryMediumType) {
        this.deliveryMedium = deliveryMediumType.toString();
        return this;
    }

    public String getAttributeName() {
        return this.attributeName;
    }

    public void setAttributeName(String str) {
        this.attributeName = str;
    }

    public MFAOptionType withAttributeName(String str) {
        this.attributeName = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getDeliveryMedium() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeliveryMedium: ");
            stringBuilder2.append(getDeliveryMedium());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAttributeName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AttributeName: ");
            stringBuilder2.append(getAttributeName());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getDeliveryMedium() == null ? 0 : getDeliveryMedium().hashCode()) + 31) * 31;
        if (getAttributeName() != null) {
            i = getAttributeName().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MFAOptionType)) {
            return false;
        }
        MFAOptionType mFAOptionType = (MFAOptionType) obj;
        if (((mFAOptionType.getDeliveryMedium() == null ? 1 : 0) ^ (getDeliveryMedium() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (mFAOptionType.getDeliveryMedium() != null && !mFAOptionType.getDeliveryMedium().equals(getDeliveryMedium())) {
            return false;
        }
        if (((mFAOptionType.getAttributeName() == null ? 1 : 0) ^ (getAttributeName() == null ? 1 : 0)) != 0) {
            return false;
        }
        return mFAOptionType.getAttributeName() == null || mFAOptionType.getAttributeName().equals(getAttributeName()) != null;
    }
}
