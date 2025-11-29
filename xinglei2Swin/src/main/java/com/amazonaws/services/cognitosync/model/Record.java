package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.Date;

public class Record implements Serializable {
    private Date deviceLastModifiedDate;
    private String key;
    private String lastModifiedBy;
    private Date lastModifiedDate;
    private Long syncCount;
    private String value;

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public Record withKey(String str) {
        this.key = str;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public Record withValue(String str) {
        this.value = str;
        return this;
    }

    public Long getSyncCount() {
        return this.syncCount;
    }

    public void setSyncCount(Long l) {
        this.syncCount = l;
    }

    public Record withSyncCount(Long l) {
        this.syncCount = l;
        return this;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    public Record withLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
        return this;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public void setLastModifiedBy(String str) {
        this.lastModifiedBy = str;
    }

    public Record withLastModifiedBy(String str) {
        this.lastModifiedBy = str;
        return this;
    }

    public Date getDeviceLastModifiedDate() {
        return this.deviceLastModifiedDate;
    }

    public void setDeviceLastModifiedDate(Date date) {
        this.deviceLastModifiedDate = date;
    }

    public Record withDeviceLastModifiedDate(Date date) {
        this.deviceLastModifiedDate = date;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getKey() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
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
        if (getLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastModifiedDate: ");
            stringBuilder2.append(getLastModifiedDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLastModifiedBy() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastModifiedBy: ");
            stringBuilder2.append(getLastModifiedBy());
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
        int hashCode = ((((((((((getKey() == null ? 0 : getKey().hashCode()) + 31) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31) + (getSyncCount() == null ? 0 : getSyncCount().hashCode())) * 31) + (getLastModifiedDate() == null ? 0 : getLastModifiedDate().hashCode())) * 31) + (getLastModifiedBy() == null ? 0 : getLastModifiedBy().hashCode())) * 31;
        if (getDeviceLastModifiedDate() != null) {
            i = getDeviceLastModifiedDate().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Record)) {
            return false;
        }
        Record record = (Record) obj;
        if (((record.getKey() == null ? 1 : 0) ^ (getKey() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (record.getKey() != null && !record.getKey().equals(getKey())) {
            return false;
        }
        if (((record.getValue() == null ? 1 : 0) ^ (getValue() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (record.getValue() != null && !record.getValue().equals(getValue())) {
            return false;
        }
        if (((record.getSyncCount() == null ? 1 : 0) ^ (getSyncCount() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (record.getSyncCount() != null && !record.getSyncCount().equals(getSyncCount())) {
            return false;
        }
        if (((record.getLastModifiedDate() == null ? 1 : 0) ^ (getLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (record.getLastModifiedDate() != null && !record.getLastModifiedDate().equals(getLastModifiedDate())) {
            return false;
        }
        if (((record.getLastModifiedBy() == null ? 1 : 0) ^ (getLastModifiedBy() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (record.getLastModifiedBy() != null && !record.getLastModifiedBy().equals(getLastModifiedBy())) {
            return false;
        }
        if (((record.getDeviceLastModifiedDate() == null ? 1 : 0) ^ (getDeviceLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        return record.getDeviceLastModifiedDate() == null || record.getDeviceLastModifiedDate().equals(getDeviceLastModifiedDate()) != null;
    }
}
