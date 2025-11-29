package com.limit.cache.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class ProductData implements Serializable {
    private String actors;
    private String icon;

    /* renamed from: id */
    private String f20697id;
    private String image;
    private int is_subscrib;
    private String nation;
    private String plays;
    private int sub_category_id;
    private int subscribs;
    private String title;
    private String videos;

    public ProductData() {
    }

    public ProductData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3) {
        this.f20697id = str;
        this.title = str2;
        this.icon = str3;
        this.nation = str4;
        this.actors = str5;
        this.videos = str6;
        this.plays = str7;
        this.subscribs = i;
        this.sub_category_id = i2;
        this.is_subscrib = i3;
    }

    public String getActors() {
        return this.actors;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.f20697id;
    }

    public String getImage() {
        return this.image;
    }

    public int getIs_subscrib() {
        return this.is_subscrib;
    }

    public String getNation() {
        return this.nation;
    }

    public String getPlays() {
        return this.plays;
    }

    public int getSub_category_id() {
        return this.sub_category_id;
    }

    public int getSubscribs() {
        return this.subscribs;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideos() {
        return this.videos;
    }

    public void setActors(String str) {
        this.actors = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(String str) {
        this.f20697id = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setIs_subscrib(int i) {
        this.is_subscrib = i;
    }

    public void setNation(String str) {
        this.nation = str;
    }

    public void setPlays(String str) {
        this.plays = str;
    }

    public void setSub_category_id(int i) {
        this.sub_category_id = i;
    }

    public void setSubscribs(int i) {
        this.subscribs = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideos(String str) {
        this.videos = str;
    }
}
