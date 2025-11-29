package com.okdl.movie.download.data;

import kotlin.text.Typography;

/* loaded from: classes8.dex */
public class TsInfo {
    private double duration;
    private String tsName;
    private String tsPram;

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

    public String getTsPram() {
        return this.tsPram;
    }

    public void setTsPram(String str) {
        this.tsPram = str;
    }

    public String toString() {
        return "{\"tsName\":\"" + this.tsName + Typography.quote + ",\"duration\":" + this.duration + ",\"tsPram\":\"" + this.tsPram + Typography.quote + '}';
    }
}
