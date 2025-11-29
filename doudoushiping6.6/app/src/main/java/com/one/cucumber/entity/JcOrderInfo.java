package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class JcOrderInfo {
    private String agentNickname;
    private int amount;
    private String createTime;

    /* renamed from: id */
    private String f29520id;
    private String skuName;
    private int status;

    public String getId() {
        return this.f29520id;
    }

    public void setId(String str) {
        this.f29520id = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getAmount() {
        return this.amount;
    }

    public void setAmount(int i) {
        this.amount = i;
    }

    public String getSkuName() {
        return this.skuName;
    }

    public void setSkuName(String str) {
        this.skuName = str;
    }

    public String getAgentNickname() {
        return this.agentNickname;
    }

    public void setAgentNickname(String str) {
        this.agentNickname = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }
}
