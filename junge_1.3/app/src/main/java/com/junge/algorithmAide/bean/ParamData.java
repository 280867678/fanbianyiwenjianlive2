package com.junge.algorithmAide.bean;

/* loaded from: classes.dex */
public class ParamData {
    public String paramType;
    public String paramvalue;

    public ParamData(String str, String str2) {
        this.paramType = str;
        this.paramvalue = str2;
    }

    public String getParamType() {
        return this.paramType;
    }

    public String getParamvalue() {
        return this.paramvalue;
    }

    public void setParamType(String str) {
        this.paramType = str;
    }

    public void setParamvalue(String str) {
        this.paramvalue = str;
    }
}
