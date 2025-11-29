package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class CountDown {
    private String intro;
    private int time;

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getTime() {
        return this.time * 1000;
    }

    public void setTime(int i) {
        this.time = i;
    }
}
