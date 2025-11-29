package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class HomeData2 implements Serializable {
    public static final String TYPE_AD = "a";
    public static final String TYPE_VIDEO = "v";
    private Ad2 ad;
    private String type;
    private VideoInfo2 video;

    public Ad2 getAd() {
        return this.ad;
    }

    public String getType() {
        return this.type;
    }

    public VideoInfo2 getVideo() {
        return this.video;
    }

    public void setAd(Ad2 ad2) {
        this.ad = ad2;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVideo(VideoInfo2 videoInfo2) {
        this.video = videoInfo2;
    }
}
