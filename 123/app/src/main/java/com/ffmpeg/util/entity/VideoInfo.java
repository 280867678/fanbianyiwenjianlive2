package com.ffmpeg.util.entity;

import kotlin.text.Typography;

/* loaded from: classes6.dex */
public class VideoInfo {
    private String codec;
    private int duration;
    private int height;
    private int rotate;
    private int width;

    public String getCodec() {
        return this.codec;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public int getRotate() {
        return this.rotate;
    }

    public int getWidth() {
        return this.width;
    }

    public void setCodec(String str) {
        this.codec = str;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        return "{\"height\":" + this.height + ",\"width\":" + this.width + ",\"rotate\":" + this.rotate + ",\"duration\":" + this.duration + ",\"codec\":\"" + this.codec + Typography.quote + '}';
    }
}
