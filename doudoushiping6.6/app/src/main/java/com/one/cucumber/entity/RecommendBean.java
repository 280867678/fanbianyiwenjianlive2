package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class RecommendBean implements Serializable {
    private ArrayList<DayRecommendBean> movData;
    private ArrayList<HasRecommend> recommData;

    public ArrayList<HasRecommend> getRecommData() {
        return this.recommData;
    }

    public void setRecommData(ArrayList<HasRecommend> arrayList) {
        this.recommData = arrayList;
    }

    public ArrayList<DayRecommendBean> getMovData() {
        return this.movData;
    }

    public void setMovData(ArrayList<DayRecommendBean> arrayList) {
        this.movData = arrayList;
    }
}
