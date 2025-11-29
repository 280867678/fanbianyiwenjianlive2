package com.one.cucumber.entity;

import com.tomatolive.library.model.BannerEntity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class BannerEntityList {
    public ArrayList<BannerEntity> bigAd;
    public ArrayList<BannerEntity> recBanner;
    public ArrayList<BannerEntity> rightBottom;
    public ArrayList<BannerEntity> smallAd;

    public ArrayList<BannerEntity> getRecBanner() {
        return this.recBanner;
    }

    public void setRecBanner(ArrayList<BannerEntity> arrayList) {
        this.recBanner = arrayList;
    }

    public ArrayList<BannerEntity> getSmallAd() {
        return this.smallAd;
    }

    public void setSmallAd(ArrayList<BannerEntity> arrayList) {
        this.smallAd = arrayList;
    }

    public ArrayList<BannerEntity> getRightBottom() {
        return this.rightBottom;
    }

    public void setRightBottom(ArrayList<BannerEntity> arrayList) {
        this.rightBottom = arrayList;
    }

    public ArrayList<BannerEntity> getBigAd() {
        return this.bigAd;
    }

    public void setBigAd(ArrayList<BannerEntity> arrayList) {
        this.bigAd = arrayList;
    }
}
