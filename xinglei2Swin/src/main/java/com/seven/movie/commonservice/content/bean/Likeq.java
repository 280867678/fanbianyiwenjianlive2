package com.seven.movie.commonservice.content.bean;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Likeq{id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", likesType=");
        stringBuilder.append(this.likesType);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String getKey() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.id);
        stringBuilder.append("_");
        stringBuilder.append(this.likesType);
        return stringBuilder.toString();
    }
}
