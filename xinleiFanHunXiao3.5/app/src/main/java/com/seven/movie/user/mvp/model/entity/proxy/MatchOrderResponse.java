package com.seven.movie.user.mvp.model.entity.proxy;

/* loaded from: classes6.dex */
public class MatchOrderResponse extends ProxyRechargeBase {
    private String chat_url;
    private String pay_url;
    private String realname;
    private String upload_api;
    private String upload_url;

    public String getChat_url() {
        return this.chat_url;
    }

    public void setChat_url(String str) {
        this.chat_url = str;
    }

    public String getUpload_url() {
        return this.upload_url;
    }

    public void setUpload_url(String str) {
        this.upload_url = str;
    }

    public String getUpload_api() {
        return this.upload_api;
    }

    public void setUpload_api(String str) {
        this.upload_api = str;
    }

    public String getRealname() {
        return this.realname;
    }

    public void setRealname(String str) {
        this.realname = str;
    }

    public String getPay_url() {
        return this.pay_url;
    }

    public void setPay_url(String str) {
        this.pay_url = str;
    }
}
