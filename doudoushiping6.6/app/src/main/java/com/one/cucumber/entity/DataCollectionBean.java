package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class DataCollectionBean {
    private String content;
    private int logSum = 1;
    private String module;
    private String subModule;

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getLogSum() {
        return this.logSum;
    }

    public void setLogSum(int i) {
        this.logSum = i;
    }

    public void addLogSum() {
        this.logSum++;
    }

    public String getModule() {
        return this.module;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public String getSubModule() {
        return this.subModule;
    }

    public void setSubModule(String str) {
        this.subModule = str;
    }

    public String key() {
        return this.module + this.subModule + this.content;
    }
}
