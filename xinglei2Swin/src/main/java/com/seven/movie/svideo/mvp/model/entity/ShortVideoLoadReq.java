package com.seven.movie.svideo.mvp.model.entity;

public class ShortVideoLoadReq {
    private int[] positions;
    int tag;

    public int getTag() {
        return this.tag;
    }

    public void setTag(int i) {
        this.tag = i;
    }

    public int[] getPositions() {
        return this.positions;
    }

    public void setPositions(int[] iArr) {
        this.positions = iArr;
    }
}
