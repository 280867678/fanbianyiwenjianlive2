package com.tencent.beacon.event;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class EventBean implements Serializable {
    public static final long serialVersionUID = 1;
    public String apn;
    public String appKey;
    public byte[] byteValue;
    public String eventCode;
    public long eventTime;
    public int eventType;
    public Map<String, String> eventValue;
    public boolean isSimpleParams;
    public String reserved;
    public String srcIp;
    public int valueType;
    public long cid = -1;
    public boolean eventResult = true;

    public String getApn() {
        return this.apn;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public byte[] getByteValue() {
        return this.byteValue;
    }

    public long getCid() {
        return this.cid;
    }

    public String getEventCode() {
        return this.eventCode;
    }

    public boolean getEventResult() {
        return this.eventResult;
    }

    public long getEventTime() {
        return this.eventTime;
    }

    public int getEventType() {
        return this.eventType;
    }

    public Map<String, String> getEventValue() {
        return this.eventValue;
    }

    public String getReserved() {
        return this.reserved;
    }

    public String getSrcIp() {
        return this.srcIp;
    }

    public int getValueType() {
        return this.valueType;
    }

    public boolean isSimpleParams() {
        return this.isSimpleParams;
    }

    public void setApn(String str) {
        this.apn = str;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public void setByteValue(byte[] bArr) {
        this.byteValue = bArr;
    }

    public void setCid(long j) {
        this.cid = j;
    }

    public void setEventCode(String str) {
        this.eventCode = str;
    }

    public void setEventResult(boolean z) {
        this.eventResult = z;
    }

    public void setEventTime(long j) {
        this.eventTime = j;
    }

    public void setEventType(int i2) {
        this.eventType = i2;
    }

    public void setEventValue(Map<String, String> map) {
        this.eventValue = map;
    }

    public void setReserved(String str) {
        this.reserved = str;
    }

    public void setSimpleParams(boolean z) {
        this.isSimpleParams = z;
    }

    public void setSrcIp(String str) {
        this.srcIp = str;
    }

    public void setValueType(int i2) {
        this.valueType = i2;
    }
}
