package com.limit.cache.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class Definition implements Serializable {
    private String low;
    private String mid;

    /* renamed from: up */
    private String f20678up;

    public String getLow() {
        return this.low;
    }

    public String getMid() {
        return this.mid;
    }

    public String getUp() {
        return this.f20678up;
    }

    public void setLow(String str) {
        this.low = str;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setUp(String str) {
        this.f20678up = str;
    }
}
