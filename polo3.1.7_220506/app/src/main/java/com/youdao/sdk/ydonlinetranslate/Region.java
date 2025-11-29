package com.youdao.sdk.ydonlinetranslate;

import com.youdao.sdk.ydonlinetranslate.other.C3908d;

/* loaded from: classes2.dex */
public class Region {
    public C3908d boundingBox;
    public String context;
    public int lineheight;
    public int linesCount;
    public String tranContent;

    public C3908d getBoundingBox() {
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

    public void setBoundingBox(C3908d dVar) {
        this.boundingBox = dVar;
    }

    public void setContext(String str) {
        this.context = str;
    }

    public void setLineheight(int i) {
        this.lineheight = i;
    }

    public void setLinesCount(int i) {
        this.linesCount = i;
    }

    public void setTranContent(String str) {
        this.tranContent = str;
    }
}
