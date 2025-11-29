package com.youdao.sdk.ydonlinetranslate;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class OCRTranslateResult {
    public int errorCode;
    public String from;
    public String json;
    public String orientation;
    public List<Region> regions = new ArrayList();
    public int textAngle;

    /* renamed from: to */
    public String f11684to;

    public OCRTranslateResult(String str) {
        this.json = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getFrom() {
        return this.from;
    }

    public String getJson() {
        return this.json;
    }

    public String getOrientation() {
        return this.orientation;
    }

    public List<Region> getRegions() {
        return this.regions;
    }

    public int getTextAngle() {
        return this.textAngle;
    }

    public String getTo() {
        return this.f11684to;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setJson(String str) {
        this.json = str;
    }

    public void setOrientation(String str) {
        this.orientation = str;
    }

    public void setRegions(List<Region> list) {
        this.regions = list;
    }

    public void setTextAngle(int i) {
        this.textAngle = i;
    }

    public void setTo(String str) {
        this.f11684to = str;
    }

    public boolean success() {
        return this.errorCode == 0;
    }
}
