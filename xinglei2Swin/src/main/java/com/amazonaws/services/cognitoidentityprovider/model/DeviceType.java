package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class DeviceType implements Serializable {
    private List<AttributeType> deviceAttributes;
    private Date deviceCreateDate;
    private String deviceKey;
    private Date deviceLastAuthenticatedDate;
    private Date deviceLastModifiedDate;

    public String getDeviceKey() {
        return this.deviceKey;
    }

    public void setDeviceKey(String str) {
        this.deviceKey = str;
    }

    public DeviceType withDeviceKey(String str) {
        this.deviceKey = str;
        return this;
    }

    public List<AttributeType> getDeviceAttributes() {
        return this.deviceAttributes;
    }

    public void setDeviceAttributes(Collection<AttributeType> collection) {
        if (collection == null) {
            this.deviceAttributes = null;
        } else {
            this.deviceAttributes = new ArrayList(collection);
        }
    }

    public DeviceType withDeviceAttributes(AttributeType... attributeTypeArr) {
        if (getDeviceAttributes() == null) {
            this.deviceAttributes = new ArrayList(attributeTypeArr.length);
        }
        for (Object add : attributeTypeArr) {
            this.deviceAttributes.add(add);
        }
        return this;
    }

    public DeviceType withDeviceAttributes(Collection<AttributeType> collection) {
        setDeviceAttributes(collection);
        return this;
    }

    public Date getDeviceCreateDate() {
        return this.deviceCreateDate;
    }

    public void setDeviceCreateDate(Date date) {
        this.deviceCreateDate = date;
    }

    public DeviceType withDeviceCreateDate(Date date) {
        this.deviceCreateDate = date;
        return this;
    }

    public Date getDeviceLastModifiedDate() {
        return this.deviceLastModifiedDate;
    }

    public void setDeviceLastModifiedDate(Date date) {
        this.deviceLastModifiedDate = date;
    }

    public DeviceType withDeviceLastModifiedDate(Date date) {
        this.deviceLastModifiedDate = date;
        return this;
    }

    public Date getDeviceLastAuthenticatedDate() {
        return this.deviceLastAuthenticatedDate;
    }

    public void setDeviceLastAuthenticatedDate(Date date) {
        this.deviceLastAuthenticatedDate = date;
    }

    public DeviceType withDeviceLastAuthenticatedDate(Date date) {
        this.deviceLastAuthenticatedDate = date;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getDeviceKey() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceKey: ");
            stringBuilder2.append(getDeviceKey());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceAttributes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceAttributes: ");
            stringBuilder2.append(getDeviceAttributes());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceCreateDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceCreateDate: ");
            stringBuilder2.append(getDeviceCreateDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceLastModifiedDate: ");
            stringBuilder2.append(getDeviceLastModifiedDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceLastAuthenticatedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceLastAuthenticatedDate: ");
            stringBuilder2.append(getDeviceLastAuthenticatedDate());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((((getDeviceKey() == null ? 0 : getDeviceKey().hashCode()) + 31) * 31) + (getDeviceAttributes() == null ? 0 : getDeviceAttributes().hashCode())) * 31) + (getDeviceCreateDate() == null ? 0 : getDeviceCreateDate().hashCode())) * 31;
        if (getDeviceLastModifiedDate() == null) {
            i = 0;
        } else {
            i = getDeviceLastModifiedDate().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getDeviceLastAuthenticatedDate() != null) {
            i2 = getDeviceLastAuthenticatedDate().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DeviceType)) {
            return false;
        }
        DeviceType deviceType = (DeviceType) obj;
        if (((deviceType.getDeviceKey() == null ? 1 : 0) ^ (getDeviceKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (deviceType.getDeviceKey() != null && !deviceType.getDeviceKey().equals(getDeviceKey())) {
            return false;
        }
        if (((deviceType.getDeviceAttributes() == null ? 1 : 0) ^ (getDeviceAttributes() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (deviceType.getDeviceAttributes() != null && !deviceType.getDeviceAttributes().equals(getDeviceAttributes())) {
            return false;
        }
        if (((deviceType.getDeviceCreateDate() == null ? 1 : 0) ^ (getDeviceCreateDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (deviceType.getDeviceCreateDate() != null && !deviceType.getDeviceCreateDate().equals(getDeviceCreateDate())) {
            return false;
        }
        if (((deviceType.getDeviceLastModifiedDate() == null ? 1 : 0) ^ (getDeviceLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (deviceType.getDeviceLastModifiedDate() != null && !deviceType.getDeviceLastModifiedDate().equals(getDeviceLastModifiedDate())) {
            return false;
        }
        if (((deviceType.getDeviceLastAuthenticatedDate() == null ? 1 : 0) ^ (getDeviceLastAuthenticatedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        return deviceType.getDeviceLastAuthenticatedDate() == null || deviceType.getDeviceLastAuthenticatedDate().equals(getDeviceLastAuthenticatedDate()) != null;
    }
}
