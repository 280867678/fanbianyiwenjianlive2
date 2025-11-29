package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class MovListBean {
    private AddressBean address;
    private String cover;

    /* renamed from: id */
    private int f29530id;
    private String movName;
    private String movScore;
    private String thumbnail;

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public int getId() {
        return this.f29530id;
    }

    public void setId(int i) {
        this.f29530id = i;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }
}
