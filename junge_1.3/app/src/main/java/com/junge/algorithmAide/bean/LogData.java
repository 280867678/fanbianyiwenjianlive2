package com.junge.algorithmAide.bean;

import java.util.Comparator;

/* loaded from: classes.dex */
public class LogData implements Comparator {
    private HookData data;
    public Long id;
    private String methodName;
    private long time;
    private int type;

    public LogData(int i, Object obj) {
        this.type = i;
        HookData hookData = (HookData) obj;
        this.data = hookData;
        this.methodName = hookData.getMethodName();
        this.time = hookData.getTime();
        this.id = hookData.getId();
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((LogData) obj).time, ((LogData) obj2).time);
    }

    public Object getData() {
        return this.data;
    }

    public Long getId() {
        return this.id;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public long getTime() {
        return this.time;
    }

    public int getType() {
        return this.type;
    }

    public void setData(HookData hookData) {
        this.data = hookData;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setMethodName(String str) {
        this.methodName = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setType(int i) {
        this.type = i;
    }
}
