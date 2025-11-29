package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class WalletRecord implements Serializable {
    @JSONField(name = "created_at")
    private String createdAt;
    private String money;
    @JSONField(name = "record_event")
    private int recordEvent;
    @JSONField(name = "record_sn")
    private String recordSn;
    @JSONField(name = "record_type")
    private String recordType;
    @JSONField(name = "record_type_label")
    private String recordTypeLabel;
    @JSONField(name = "user_id")
    private String userId;

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getRecordSn() {
        return this.recordSn;
    }

    public void setRecordSn(String str) {
        this.recordSn = str;
    }

    public String getRecordType() {
        return this.recordType;
    }

    public void setRecordType(String str) {
        this.recordType = str;
    }

    public int getRecordEvent() {
        return this.recordEvent;
    }

    public void setRecordEvent(int i) {
        this.recordEvent = i;
    }

    public String getMoney() {
        return this.money;
    }

    public void setMoney(String str) {
        this.money = str;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public String getRecordTypeLabel() {
        return this.recordTypeLabel;
    }

    public void setRecordTypeLabel(String str) {
        this.recordTypeLabel = str;
    }
}
