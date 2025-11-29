package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class AllADBean extends Type {
    private ArrayList<ADBean> ads;
    private int typeid;

    public int getTypeid() {
        return this.typeid;
    }

    public void setTypeid(int i) {
        this.typeid = i;
    }

    public ArrayList<ADBean> getAds() {
        if (this.ads == null) {
            this.ads = new ArrayList<>();
        }
        return this.ads;
    }

    public void setAds(ArrayList<ADBean> arrayList) {
        this.ads = arrayList;
    }
}
