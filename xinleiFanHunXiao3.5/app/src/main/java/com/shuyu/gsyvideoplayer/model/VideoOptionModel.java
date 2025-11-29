package com.shuyu.gsyvideoplayer.model;

/* loaded from: classes6.dex */
public class VideoOptionModel {
    public static final int VALUE_TYPE_INT = 0;
    public static final int VALUE_TYPE_LONG = 2;
    public static final int VALUE_TYPE_STRING = 1;
    int category;
    String name;
    int valueInt;
    long valueLong;
    String valueString;
    int valueType;

    public VideoOptionModel(int i, String str, int i2) {
        this.valueType = 0;
        this.category = i;
        this.name = str;
        this.valueInt = i2;
        this.valueType = 0;
    }

    public VideoOptionModel(int i, String str, String str2) {
        this.valueType = 0;
        this.category = i;
        this.name = str;
        this.valueString = str2;
        this.valueType = 1;
    }

    public long getValueLong() {
        return this.valueLong;
    }

    public void setValueLong(long j) {
        this.valueLong = j;
        this.valueType = 0;
    }

    public VideoOptionModel(int i, String str, long j) {
        this.valueType = 0;
        this.category = i;
        this.name = str;
        this.valueLong = j;
        this.valueType = 2;
    }

    public int getValueType() {
        return this.valueType;
    }

    public void setValueType(int i) {
        this.valueType = i;
    }

    public int getCategory() {
        return this.category;
    }

    public void setCategory(int i) {
        this.category = i;
    }

    public int getValueInt() {
        return this.valueInt;
    }

    public void setValueInt(int i) {
        this.valueInt = i;
        this.valueType = 0;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getValueString() {
        return this.valueString;
    }

    public void setValueString(String str) {
        this.valueString = str;
        this.valueType = 1;
    }
}
