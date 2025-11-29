package com.one.tomato.entity;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class AgentIncomeBean {
    private String myRank;
    private ArrayList<UpRankListBean> tops;

    public ArrayList<UpRankListBean> getTops() {
        return this.tops;
    }

    public void setTops(ArrayList<UpRankListBean> arrayList) {
        this.tops = arrayList;
    }

    public String getMyRank() {
        return this.myRank;
    }

    public void setMyRank(String str) {
        this.myRank = str;
    }
}
