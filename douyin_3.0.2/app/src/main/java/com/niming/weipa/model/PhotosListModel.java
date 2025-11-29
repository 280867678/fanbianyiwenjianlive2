package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class PhotosListModel {
    private int coins;
    private String cover;

    /* renamed from: id */
    private int f27048id;
    private int is_like;
    private int like_count;
    private String source_images_type;
    private String source_title;

    public int getId() {
        return this.f27048id;
    }

    public void setId(int i) {
        this.f27048id = i;
    }

    public String getSource_title() {
        return this.source_title;
    }

    public void setSource_title(String str) {
        this.source_title = str;
    }

    public String getSource_images_type() {
        return this.source_images_type;
    }

    public void setSource_images_type(String str) {
        this.source_images_type = str;
    }

    public int getLike_count() {
        return this.like_count;
    }

    public void setLike_count(int i) {
        this.like_count = i;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }
}
