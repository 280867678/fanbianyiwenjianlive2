package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class HomeData implements Serializable {
    public static final String TYPE_AD = "a";
    public static final String TYPE_VIDEO = "v";

    /* renamed from: ad */
    private C4847Ad f27037ad;
    private String type;
    private VideoInfo video;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public VideoInfo getVideo() {
        return this.video;
    }

    public void setVideo(VideoInfo videoInfo) {
        this.video = videoInfo;
    }

    public C4847Ad getAd() {
        return this.f27037ad;
    }

    public void setAd(C4847Ad ad) {
        this.f27037ad = ad;
    }
}
