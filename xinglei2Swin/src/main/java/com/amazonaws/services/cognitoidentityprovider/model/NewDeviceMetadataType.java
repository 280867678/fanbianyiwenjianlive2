package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class NewDeviceMetadataType implements Serializable {
    private String deviceGroupKey;
    private String deviceKey;

    public String getDeviceKey() {
        return this.deviceKey;
    }

    public void setDeviceKey(String str) {
        this.deviceKey = str;
    }

    public NewDeviceMetadataType withDeviceKey(String str) {
        this.deviceKey = str;
        return this;
    }

    public String getDeviceGroupKey() {
        return this.deviceGroupKey;
    }

    public void setDeviceGroupKey(String str) {
        this.deviceGroupKey = str;
    }

    public NewDeviceMetadataType withDeviceGroupKey(String str) {
        this.deviceGroupKey = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getDeviceKey() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceKey: ");
            stringBuilder2.append(getDeviceKey());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceGroupKey() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceGroupKey: ");
            stringBuilder2.append(getDeviceGroupKey());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getDeviceKey() == null ? 0 : getDeviceKey().hashCode()) + 31) * 31;
        if (getDeviceGroupKey() != null) {
            i = getDeviceGroupKey().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NewDeviceMetadataType)) {
            return false;
        }
        NewDeviceMetadataType newDeviceMetadataType = (NewDeviceMetadataType) obj;
        if (((newDeviceMetadataType.getDeviceKey() == null ? 1 : 0) ^ (getDeviceKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (newDeviceMetadataType.getDeviceKey() != null && !newDeviceMetadataType.getDeviceKey().equals(getDeviceKey())) {
            return false;
        }
        if (((newDeviceMetadataType.getDeviceGroupKey() == null ? 1 : 0) ^ (getDeviceGroupKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        return newDeviceMetadataType.getDeviceGroupKey() == null || newDeviceMetadataType.getDeviceGroupKey().equals(getDeviceGroupKey()) != null;
    }
}
