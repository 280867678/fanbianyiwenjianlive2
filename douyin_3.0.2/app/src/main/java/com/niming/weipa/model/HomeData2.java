package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class HomeData2 implements Serializable {
    public static final String TYPE_AD = "a";
    public static final String TYPE_VIDEO = "v";

    /* renamed from: ad */
    private Ad2 f27038ad;
    private String type;
    private VideoInfo2 video;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public VideoInfo2 getVideo() {
        return this.video;
    }

    public void setVideo(VideoInfo2 videoInfo2) {
        this.video = videoInfo2;
    }

    public Ad2 getAd() {
        return this.f27038ad;
    }

    public void setAd(Ad2 ad2) {
        this.f27038ad = ad2;
    }
}
