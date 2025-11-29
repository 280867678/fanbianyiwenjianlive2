package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class AddLadyModel implements Serializable {
    private String city;

    /* renamed from: id */
    private int f29278id;
    private String images;
    private int is_top;
    private String province;
    private String title;
    private String video;

    public int getId() {
        return this.f29278id;
    }

    public void setId(int i) {
        this.f29278id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getProvince() {
        return this.province;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public String getImages() {
        return this.images;
    }

    public void setImages(String str) {
        this.images = str;
    }

    public String getVideo() {
        return this.video;
    }

    public void setVideo(String str) {
        this.video = str;
    }

    public int getIs_top() {
        return this.is_top;
    }

    public void setIs_top(int i) {
        this.is_top = i;
    }
}
