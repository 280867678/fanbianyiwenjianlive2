package com.okdl.movie.download.data;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TsInfo{tsName='");
        stringBuilder.append(this.tsName);
        stringBuilder.append('\'');
        stringBuilder.append(", duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
