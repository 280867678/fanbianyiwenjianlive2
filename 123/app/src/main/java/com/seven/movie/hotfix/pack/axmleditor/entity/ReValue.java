package com.seven.movie.hotfix.pack.axmleditor.entity;

import kotlin.text.Typography;

/* loaded from: classes12.dex */
public class ReValue {
    private String reValue;
    private String value;

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String getReValue() {
        return this.reValue;
    }

    public void setReValue(String str) {
        this.reValue = str;
    }

    public String toString() {
        return "{\"value\":\"" + this.value + Typography.quote + ",\"reValue\":\"" + this.reValue + Typography.quote + '}';
    }
}
