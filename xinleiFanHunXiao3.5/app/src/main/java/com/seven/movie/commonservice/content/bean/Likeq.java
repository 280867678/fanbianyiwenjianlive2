package com.seven.movie.commonservice.content.bean;

/* loaded from: classes10.dex */
public class Likeq {

    /* renamed from: id */
    private Integer f1927id;
    private int likesType;

    public Integer getId() {
        return this.f1927id;
    }

    public void setId(Integer num) {
        this.f1927id = num;
    }

    public int getLikesType() {
        return this.likesType;
    }

    public void setLikesType(int i) {
        this.likesType = i;
    }

    public String toString() {
        return "Likeq{id=" + this.f1927id + ", likesType=" + this.likesType + '}';
    }

    public String getKey() {
        return this.f1927id + "_" + this.likesType;
    }
}
