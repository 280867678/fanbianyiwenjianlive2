package com.youdao.sdk.ydonlinetranslate;

import com.youdao.sdk.ydonlinetranslate.other.d;

/* loaded from: classes2.dex */
public class Region {
    public d boundingBox;
    public String context;
    public int lineheight;
    public int linesCount;
    public String tranContent;

    public d getBoundingBox() {
        return this.boundingBox;
    }

    public String getContext() {
        return this.context;
    }

    public int getLineheight() {
        return this.lineheight;
    }

    public int getLinesCount() {
        return this.linesCount;
    }

    public String getTranContent() {
        return this.tranContent;
    }

    public void setBoundingBox(d dVar) {
        this.boundingBox = dVar;
    }

    public void setContext(String str) {
        this.context = str;
    }

    public void setLineheight(int i2) {
        this.lineheight = i2;
    }

    public void setLinesCount(int i2) {
        this.linesCount = i2;
    }

    public void setTranContent(String str) {
        this.tranContent = str;
    }
}
