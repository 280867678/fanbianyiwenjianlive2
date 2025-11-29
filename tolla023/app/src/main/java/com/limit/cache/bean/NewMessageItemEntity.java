package com.limit.cache.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class NewMessageItemEntity implements Serializable {
    private String content;
    private String create_time;

    /* renamed from: id */
    private int f23106id;

    public String getContent() {
        return this.content;
    }

    public String getCreate_time() {
        return this.create_time;
    }

    public int getId() {
        return this.f23106id;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreate_time(String str) {
        this.create_time = str;
    }

    public void setId(int i) {
        this.f23106id = i;
    }
}
