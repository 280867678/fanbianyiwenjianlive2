package com.limit.cache.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class MoviesBt implements Serializable {
    private String bt_url;

    /* renamed from: id */
    private String f22838id;
    private String movie_id;

    public String getBt_url() {
        return this.bt_url;
    }

    public String getId() {
        return this.f22838id;
    }

    public String getMovie_id() {
        return this.movie_id;
    }

    public void setBt_url(String str) {
        this.bt_url = str;
    }

    public void setId(String str) {
        this.f22838id = str;
    }

    public void setMovie_id(String str) {
        this.movie_id = str;
    }
}
