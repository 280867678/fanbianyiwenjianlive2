package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.Date;

public class RecordPatch implements Serializable {
    private Date deviceLastModifiedDate;
    private String key;
    private String op;
    private Long syncCount;
    private String value;

    public String getOp() {
        return this.op;
    }

    public void setOp(String str) {
        this.op = str;
    }

    public RecordPatch withOp(String str) {
        this.op = str;
        return this;
    }

    public void setOp(Operation operation) {
        this.op = operation.toString();
    }

    public RecordPatch withOp(Operation operation) {
        this.op = operation.toString();
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public RecordPatch withKey(String str) {
        this.key = str;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public RecordPatch withValue(String str) {
        this.value = str;
        return this;
    }

    public Long getSyncCount() {
        return this.syncCount;
    }

    public void setSyncCount(Long l) {
        this.syncCount = l;
    }

    public RecordPatch withSyncCount(Long l) {
        this.syncCount = l;
        return this;
    }

    public Date getDeviceLastModifiedDate() {
        return this.deviceLastModifiedDate;
    }

    public void setDeviceLastModifiedDate(Date date) {
        this.deviceLastModifiedDate = date;
    }

    public RecordPatch withDeviceLastModifiedDate(Date date) {
        this.deviceLastModifiedDate = date;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getOp() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Op: ");
            stringBuilder2.append(getOp());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getKey() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Key: ");
            stringBuilder2.append(getKey());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getValue() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Value: ");
            stringBuilder2.append(getValue());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSyncCount() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SyncCount: ");
            stringBuilder2.append(getSyncCount());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceLastModifiedDate: ");
            stringBuilder2.append(getDeviceLastModifiedDate());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((getOp() == null ? 0 : getOp().hashCode()) + 31) * 31) + (getKey() == null ? 0 : getKey().hashCode())) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31) + (getSyncCount() == null ? 0 : getSyncCount().hashCode())) * 31;
        if (getDeviceLastModifiedDate() != null) {
            i = getDeviceLastModifiedDate().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RecordPatch)) {
            return false;
        }
        RecordPatch recordPatch = (RecordPatch) obj;
        if (((recordPatch.getOp() == null ? 1 : 0) ^ (getOp() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (recordPatch.getOp() != null && !recordPatch.getOp().equals(getOp())) {
            return false;
        }
        if (((recordPatch.getKey() == null ? 1 : 0) ^ (getKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (recordPatch.getKey() != null && !recordPatch.getKey().equals(getKey())) {
            return false;
        }
        if (((recordPatch.getValue() == null ? 1 : 0) ^ (getValue() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (recordPatch.getValue() != null && !recordPatch.getValue().equals(getValue())) {
            return false;
        }
        if (((recordPatch.getSyncCount() == null ? 1 : 0) ^ (getSyncCount() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (recordPatch.getSyncCount() != null && !recordPatch.getSyncCount().equals(getSyncCount())) {
            return false;
        }
        if (((recordPatch.getDeviceLastModifiedDate() == null ? 1 : 0) ^ (getDeviceLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        return recordPatch.getDeviceLastModifiedDate() == null || recordPatch.getDeviceLastModifiedDate().equals(getDeviceLastModifiedDate()) != null;
    }
}
