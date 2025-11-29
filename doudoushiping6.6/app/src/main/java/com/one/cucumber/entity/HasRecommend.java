package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class HasRecommend implements Serializable {
    private String date;
    private int hasRecomm;

    public String getDate() {
        return this.date;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public int getHasRecomm() {
        return this.hasRecomm;
    }

    public void setHasRecomm(int i) {
        this.hasRecomm = i;
    }
}
