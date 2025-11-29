package com.seven.movie.commonservice.content.bean;

/* loaded from: classes10.dex */
public class Likeq {
    private Integer id;
    private int likesType;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public int getLikesType() {
        return this.likesType;
    }

    public void setLikesType(int i) {
        this.likesType = i;
    }

    public String toString() {
        return "Likeq{id=" + this.id + ", likesType=" + this.likesType + '}';
    }

    public String getKey() {
        return this.id + "_" + this.likesType;
    }
}
