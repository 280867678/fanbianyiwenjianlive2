package com.seven.movie.commonservice.cache.bean;

import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.AdUtils;

/* loaded from: classes10.dex */
public class NoticeButtonInfo {
    private String androidUrl;
    private String h5Url;
    private String iosUrl;
    private String targetValue;
    private int targetWay;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getTargetWay() {
        return this.targetWay;
    }

    public void setTargetWay(int i) {
        this.targetWay = i;
    }

    public String getTargetValue() {
        return this.targetValue;
    }

    public void setTargetValue(String str) {
        this.targetValue = str;
    }

    public String getIosUrl() {
        return this.iosUrl;
    }

    public void setIosUrl(String str) {
        this.iosUrl = str;
    }

    public String getAndroidUrl() {
        return this.androidUrl;
    }

    public void setAndroidUrl(String str) {
        this.androidUrl = str;
    }

    public String getH5Url() {
        return this.h5Url;
    }

    public void setH5Url(String str) {
        this.h5Url = str;
    }

    public PBootADs convertAD() {
        PBootADs pBootADs = new PBootADs();
        pBootADs.setTargetType(convertBootAdTargetType());
        pBootADs.setTargetValue(this.targetValue);
        pBootADs.setAndroidUrl(this.androidUrl);
        return pBootADs;
    }

    private int convertBootAdTargetType() {
        return AdUtils.INSTANCE.convertBootAdTargetType(this.targetWay);
    }
}
