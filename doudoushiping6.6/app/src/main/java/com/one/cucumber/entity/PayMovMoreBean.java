package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class PayMovMoreBean {
    private List<PayMovieBean> movList;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<PayMovieBean> getMovList() {
        return this.movList;
    }

    public void setMovList(List<PayMovieBean> list) {
        this.movList = list;
    }
}
