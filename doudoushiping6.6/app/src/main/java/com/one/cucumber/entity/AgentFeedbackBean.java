package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class AgentFeedbackBean implements Serializable {
    private String agentName;
    private String feedbackContent;
    private String feedbackTime;
    private int feedbackWay;
    private int number;
    private String onlineUserPayName;
    private String orderId;
    private String packageName;
    private String proxyFeedType;
    private String proxyImg;
    private String proxyPayAccount;
    private String proxyPayName;
    private String rechargeTime;
    private String remark;
    private String state;

    public String getFeedbackTime() {
        return this.feedbackTime;
    }

    public void setFeedbackTime(String str) {
        this.feedbackTime = str;
    }

    public String getProxyFeedType() {
        return this.proxyFeedType;
    }

    public void setProxyFeedType(String str) {
        this.proxyFeedType = str;
    }

    public String getProxyImg() {
        return this.proxyImg;
    }

    public void setProxyImg(String str) {
        this.proxyImg = str;
    }

    public String getFeedbackContent() {
        return this.feedbackContent;
    }

    public void setFeedbackContent(String str) {
        this.feedbackContent = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setorderId(String str) {
        this.orderId = str;
    }

    public String getProxyPayName() {
        return this.proxyPayName;
    }

    public void setProxyPayName(String str) {
        this.proxyPayName = str;
    }

    public String getProxyPayAccount() {
        return this.proxyPayAccount;
    }

    public void setProxyPayAccount(String str) {
        this.proxyPayAccount = str;
    }

    public String getrechargeTime() {
        return this.rechargeTime;
    }

    public void setrechargeTime(String str) {
        this.rechargeTime = str;
    }

    public String getpackageName() {
        return this.packageName;
    }

    public void setpackageName(String str) {
        this.packageName = str;
    }

    public int getnumber() {
        return this.number;
    }

    public void setnumber(int i) {
        this.number = i;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String str) {
        this.state = str;
    }

    public String getAgentName() {
        return this.agentName;
    }

    public void setAgentName(String str) {
        this.agentName = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public int getFeedbackWay() {
        return this.feedbackWay;
    }

    public void setFeedbackWay(int i) {
        this.feedbackWay = i;
    }

    public String getOnlineUserPayName() {
        return this.onlineUserPayName;
    }

    public void setOnlineUserPayName(String str) {
        this.onlineUserPayName = str;
    }
}
