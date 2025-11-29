package com.one.tomato.entity.event;

/* loaded from: classes.dex */
public class PostDetailEvent {
    private int pageNo;
    private int postion;

    public int getPageNo() {
        return this.pageNo;
    }

    public int getPostion() {
        return this.postion;
    }

    public void setPageNo(int i) {
        this.pageNo = i;
    }

    public void setPostion(int i) {
        this.postion = i;
    }
}
