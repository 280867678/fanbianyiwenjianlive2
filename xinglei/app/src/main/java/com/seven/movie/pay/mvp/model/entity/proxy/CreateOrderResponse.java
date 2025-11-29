package com.seven.movie.pay.mvp.model.entity.proxy;

/* loaded from: classes2.dex */
public class CreateOrderResponse extends ProxyRechargeBase {
    private String cancel_url;
    private long lastTime;
    private int money;
    private String platid;
    private String query_url;
    private String upload_ap;
    private String upload_url;
    private int userId;
    private String view_url;

    public String getPlatid() {
        return this.platid;
    }

    public void setPlatid(String str) {
        this.platid = str;
    }

    public String getView_url() {
        return this.view_url;
    }

    public void setView_url(String str) {
        this.view_url = str;
    }

    public String getQuery_url() {
        return this.query_url;
    }

    public void setQuery_url(String str) {
        this.query_url = str;
    }

    public String getCancel_url() {
        return this.cancel_url;
    }

    public void setCancel_url(String str) {
        this.cancel_url = str;
    }

    public String getUpload_ap() {
        return this.upload_ap;
    }

    public void setUpload_ap(String str) {
        this.upload_ap = str;
    }

    public String getUpload_url() {
        return this.upload_url;
    }

    public void setUpload_url(String str) {
        this.upload_url = str;
    }

    public long getLastTime() {
        return this.lastTime;
    }

    public void setLastTime(long j) {
        this.lastTime = j;
    }

    public int getMoney() {
        return this.money;
    }

    public void setMoney(int i) {
        this.money = i;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }
}
