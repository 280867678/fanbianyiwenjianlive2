package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class AddLadyModel implements Serializable {
    private String city;
    private int id;
    private String images;
    private int is_top;
    private String province;
    private String title;
    private String video;

    public String getCity() {
        return this.city;
    }

    public int getId() {
        return this.id;
    }

    public String getImages() {
        return this.images;
    }

    public int getIs_top() {
        return this.is_top;
    }

    public String getProvince() {
        return this.province;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideo() {
        return this.video;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setImages(String str) {
        this.images = str;
    }

    public void setIs_top(int i) {
        this.is_top = i;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideo(String str) {
        this.video = str;
    }
}
