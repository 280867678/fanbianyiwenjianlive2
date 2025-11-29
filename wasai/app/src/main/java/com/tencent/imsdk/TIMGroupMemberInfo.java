package com.tencent.imsdk;

import com.tencent.imsdk.log.QLog;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TIMGroupMemberInfo implements Serializable {
    private static final String TAG = "TIMGroupMemberInfo";
    private Map<String, byte[]> custom;
    private long joinTime;
    private long msgFlag;
    private long msgSeq;
    private String nameCard;
    private int role;
    private long silenceSeconds;
    private long tinyId;
    private String user;

    public TIMGroupMemberInfo() {
        this.user = "";
        this.role = 0;
        this.nameCard = "";
        this.custom = new HashMap();
    }

    public TIMGroupMemberInfo(String str) {
        this.user = "";
        this.role = 0;
        this.nameCard = "";
        this.custom = new HashMap();
        if (str != null) {
            this.user = str;
        }
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setJoinTime(long j) {
        this.joinTime = j;
    }

    public int getRole() {
        return this.role;
    }

    public void setRole(int i) {
        String str = TAG;
        QLog.m5692i(str, "setRole = " + i);
        this.role = i;
    }

    public String getUser() {
        return this.user;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setUser(String str) {
        this.user = str;
    }

    public String getNameCard() {
        return this.nameCard;
    }

    public void setNameCard(String str) {
        if (str != null) {
            this.nameCard = str;
        }
    }

    public Map<String, byte[]> getCustomInfo() {
        return this.custom;
    }

    public void setCustomInfo(Map<String, byte[]> map) {
        if (map != null && !map.isEmpty()) {
            this.custom = map;
        }
    }

    void addCustom(String str, byte[] bArr) {
        this.custom.put(str, bArr);
    }

    public long getSilenceSeconds() {
        return this.silenceSeconds;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSilenceSeconds(long j) {
        this.silenceSeconds = j;
    }

    public long getTinyId() {
        return this.tinyId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTinyId(long j) {
        this.tinyId = j;
    }

    public long getMsgFlag() {
        return this.msgFlag;
    }

    public void setMsgFlag(long j) {
        this.msgFlag = j;
    }

    public long getMsgSeq() {
        return this.msgSeq;
    }

    public void setMsgSeq(long j) {
        this.msgSeq = j;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("TIMGroupMemberInfo::::::::tinyId=");
        stringBuffer.append(this.tinyId);
        stringBuffer.append(";msgFlag=");
        stringBuffer.append(this.msgFlag);
        stringBuffer.append(";msgSeq=");
        stringBuffer.append(this.msgSeq);
        stringBuffer.append(";user=");
        stringBuffer.append(this.user);
        stringBuffer.append(";joinTime=");
        stringBuffer.append(this.joinTime);
        stringBuffer.append(";role=");
        stringBuffer.append(this.role);
        stringBuffer.append(";nameCard=");
        stringBuffer.append(this.nameCard);
        stringBuffer.append(";silenceSeconds=");
        stringBuffer.append(this.silenceSeconds);
        stringBuffer.append(";custom=");
        stringBuffer.append(this.custom);
        return stringBuffer.toString();
    }
}
