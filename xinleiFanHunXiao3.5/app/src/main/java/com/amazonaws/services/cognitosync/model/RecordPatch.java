package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;
import java.util.Date;

/* loaded from: classes.dex */
public class RecordPatch implements Serializable {
    private Date deviceLastModifiedDate;
    private String key;

    /* renamed from: op */
    private String f844op;
    private Long syncCount;
    private String value;

    public String getOp() {
        return this.f844op;
    }

    public void setOp(String str) {
        this.f844op = str;
    }

    public RecordPatch withOp(String str) {
        this.f844op = str;
        return this;
    }

    public void setOp(Operation operation) {
        this.f844op = operation.toString();
    }

    public RecordPatch withOp(Operation operation) {
        this.f844op = operation.toString();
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
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getOp() != null) {
            sb.append("Op: " + getOp() + CommonUtils.COMMA_STR);
        }
        if (getKey() != null) {
            sb.append("Key: " + getKey() + CommonUtils.COMMA_STR);
        }
        if (getValue() != null) {
            sb.append("Value: " + getValue() + CommonUtils.COMMA_STR);
        }
        if (getSyncCount() != null) {
            sb.append("SyncCount: " + getSyncCount() + CommonUtils.COMMA_STR);
        }
        if (getDeviceLastModifiedDate() != null) {
            sb.append("DeviceLastModifiedDate: " + getDeviceLastModifiedDate());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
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
        if ((recordPatch.getOp() == null) ^ (getOp() == null)) {
            return false;
        }
        if (recordPatch.getOp() != null && !recordPatch.getOp().equals(getOp())) {
            return false;
        }
        if ((recordPatch.getKey() == null) ^ (getKey() == null)) {
            return false;
        }
        if (recordPatch.getKey() != null && !recordPatch.getKey().equals(getKey())) {
            return false;
        }
        if ((recordPatch.getValue() == null) ^ (getValue() == null)) {
            return false;
        }
        if (recordPatch.getValue() != null && !recordPatch.getValue().equals(getValue())) {
            return false;
        }
        if ((recordPatch.getSyncCount() == null) ^ (getSyncCount() == null)) {
            return false;
        }
        if (recordPatch.getSyncCount() != null && !recordPatch.getSyncCount().equals(getSyncCount())) {
            return false;
        }
        if ((recordPatch.getDeviceLastModifiedDate() == null) ^ (getDeviceLastModifiedDate() == null)) {
            return false;
        }
        return recordPatch.getDeviceLastModifiedDate() == null || recordPatch.getDeviceLastModifiedDate().equals(getDeviceLastModifiedDate());
    }
}
