package com.one.tomato.entity;

/* loaded from: classes.dex */
public class RechargeOrder {
    private String channel;
    private String channelid;
    private String msg;
    private String orderId;
    private String payee_name;
    private String platid;
    private int status;
    private String url;

    public String getChannel() {
        return this.channel;
    }

    public String getChannelid() {
        return this.channelid;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPayee_name() {
        return this.payee_name;
    }

    public String getPlatid() {
        return this.platid;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUrl() {
        return this.url;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setChannelid(String str) {
        this.channelid = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setPayee_name(String str) {
        this.payee_name = str;
    }

    public void setPlatid(String str) {
        this.platid = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
