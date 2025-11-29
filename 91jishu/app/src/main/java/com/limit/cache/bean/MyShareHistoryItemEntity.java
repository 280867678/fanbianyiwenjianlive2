package com.limit.cache.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class MyShareHistoryItemEntity implements Serializable {
    private String account;
    private String content;
    private String create_time;
    private String mobile;
    private int view_times;

    public String getAccount() {
        return this.account;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreate_time() {
        return this.create_time;
    }

    public String getMobile() {
        return this.mobile;
    }

    public int getView_times() {
        return this.view_times;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreate_time(String str) {
        this.create_time = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setView_times(int i) {
        this.view_times = i;
    }
}
