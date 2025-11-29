package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class AttributeType implements Serializable {
    private String name;
    private String value;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public AttributeType withName(String str) {
        this.name = str;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public AttributeType withValue(String str) {
        this.value = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getName() != null) {
            sb.append("Name: " + getName() + C16737c.f52602r);
        }
        if (getValue() != null) {
            sb.append("Value: " + getValue());
        }
        sb.append(C2794j.f5766d);
        return sb.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getName() == null ? 0 : getName().hashCode()) + 31) * 31;
        if (getValue() != null) {
            i = getValue().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AttributeType)) {
            return false;
        }
        AttributeType attributeType = (AttributeType) obj;
        if ((attributeType.getName() == null) ^ (getName() == null)) {
            return false;
        }
        if (attributeType.getName() != null && !attributeType.getName().equals(getName())) {
            return false;
        }
        if ((attributeType.getValue() == null) ^ (getValue() == null)) {
            return false;
        }
        return attributeType.getValue() == null || attributeType.getValue().equals(getValue());
    }
}
