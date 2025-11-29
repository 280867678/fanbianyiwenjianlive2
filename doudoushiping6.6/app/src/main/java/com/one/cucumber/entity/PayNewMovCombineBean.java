package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class PayNewMovCombineBean {
    private List<PayMovieBean> goodMovList;
    private List<PayMovieBean> newMovList;

    public List<PayMovieBean> getGoodMovList() {
        return this.goodMovList;
    }

    public void setGoodMovList(List<PayMovieBean> list) {
        this.goodMovList = list;
    }

    public List<PayMovieBean> getNewMovList() {
        return this.newMovList;
    }

    public void setNewMovList(List<PayMovieBean> list) {
        this.newMovList = list;
    }
}
