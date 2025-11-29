package com.seven.movie.hotfix.pack.axmleditor.entity;

import kotlin.text.Typography;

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
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"value\":\"");
        stringBuilder.append(this.value);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"reValue\":\"");
        stringBuilder.append(this.reValue);
        stringBuilder.append(Typography.quote);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
