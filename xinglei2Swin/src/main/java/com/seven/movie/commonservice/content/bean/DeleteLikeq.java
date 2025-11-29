package com.seven.movie.commonservice.content.bean;

import java.util.List;

public class DeleteLikeq {
    private List<Integer> idList;
    private int likesType;

    public List<Integer> getId() {
        return this.idList;
    }

    public void setId(List<Integer> list) {
        this.idList = list;
    }

    public int getLikesType() {
        return this.likesType;
    }

    public void setLikesType(int i) {
        this.likesType = i;
    }
}
