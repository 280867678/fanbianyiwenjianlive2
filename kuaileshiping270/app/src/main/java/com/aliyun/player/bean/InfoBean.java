package com.aliyun.player.bean;

/* loaded from: classes3.dex */
public class InfoBean {
    public InfoCode mCode;
    public long mExtraValue = -1;
    public String mExtraMsg = null;

    public InfoCode getCode() {
        return this.mCode;
    }

    public String getExtraMsg() {
        return this.mExtraMsg;
    }

    public long getExtraValue() {
        return this.mExtraValue;
    }

    public void setCode(InfoCode infoCode) {
        this.mCode = infoCode;
    }

    public void setExtraMsg(String str) {
        this.mExtraMsg = str;
    }

    public void setExtraValue(long j) {
        this.mExtraValue = j;
    }
}
