package com.seven.movie.svideo.mvp.model.entity;

public class ShortVideoUpLoadReq {
    int sortType;
    int upId;

    public int getUpId() {
        return this.upId;
    }

    public void setUpId(int i) {
        this.upId = i;
    }

    public int getSortType() {
        return this.sortType;
    }

    public void setSortType(int i) {
        this.sortType = i;
    }
}
