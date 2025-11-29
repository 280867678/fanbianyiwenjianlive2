package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class PaySelectionCombineBean {
    private List<PayMovieBean> hotMovList;
    private List<PaySelection> selectionMovList;

    public List<PayMovieBean> getHotMovList() {
        return this.hotMovList;
    }

    public void setHotMovList(List<PayMovieBean> list) {
        this.hotMovList = list;
    }

    public List<PaySelection> getSelectionMovList() {
        return this.selectionMovList;
    }

    public void setSelectionMovList(List<PaySelection> list) {
        this.selectionMovList = list;
    }
}
