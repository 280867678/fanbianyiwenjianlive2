package com.one.cucumber.video.model;

/* loaded from: classes4.dex */
public enum VideoClarity {
    TYPE_240P(1, "省流", "240P"),
    TYPE_360P(2, "标清", "360P"),
    TYPE_480P(3, "高清", "480P"),
    TYPE_720P(4, "超清", "720P"),
    TYPE_1080P(5, "蓝光", "1080P");
    
    private final String clarity;
    private final String name;
    private final int type;

    VideoClarity(int i, String str, String str2) {
        this.type = i;
        this.name = str;
        this.clarity = str2;
    }

    public int getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public String getClarity() {
        return this.clarity;
    }

    public static VideoClarity from(int i) {
        VideoClarity[] values;
        for (VideoClarity videoClarity : values()) {
            if (i == videoClarity.getType()) {
                return videoClarity;
            }
        }
        return TYPE_360P;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "VideoClarity{type=" + this.type + ", name='" + this.name + "', clarity='" + this.clarity + "'}";
    }
}
