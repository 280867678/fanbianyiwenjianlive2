package com.video.editor.m3u8;

/* loaded from: classes13.dex */
public class TsInfo {
    private double duration;
    private String tsName;

    public String getTsName() {
        return this.tsName;
    }

    public void setTsName(String str) {
        this.tsName = str;
    }

    public double getDuration() {
        return this.duration;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    public String toString() {
        return "TsInfo{tsName='" + this.tsName + "', duration=" + this.duration + '}';
    }
}
