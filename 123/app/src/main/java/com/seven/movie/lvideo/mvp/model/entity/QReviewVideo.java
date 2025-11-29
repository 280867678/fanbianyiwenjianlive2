package com.seven.movie.lvideo.mvp.model.entity;

import java.util.List;

/* loaded from: classes13.dex */
public class QReviewVideo {
    private boolean isPass;
    private List<Integer> reviewFailedList;
    private int vid;

    public List<Integer> getReviewFailedList() {
        return this.reviewFailedList;
    }

    public void setReviewFailedList(List<Integer> list) {
        this.reviewFailedList = list;
    }

    public boolean isPass() {
        return this.isPass;
    }

    public void setPass(boolean z) {
        this.isPass = z;
    }

    public int getVid() {
        return this.vid;
    }

    public void setVid(int i) {
        this.vid = i;
    }
}
