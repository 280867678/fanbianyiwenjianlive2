package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class FunctionBean {
    private String functionName;
    private int icon;
    private boolean isNew;
    private boolean redPoint;
    private int type;

    public FunctionBean(int i, String str, int i2) {
        this.icon = i;
        this.functionName = str;
        this.type = i2;
    }

    public FunctionBean(int i, String str, boolean z) {
        this.icon = i;
        this.functionName = str;
        this.redPoint = z;
    }

    public boolean isNew() {
        return this.isNew;
    }

    public void setNew(boolean z) {
        this.isNew = z;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public void setFunctionName(String str) {
        this.functionName = str;
    }

    public boolean isRedPoint() {
        return this.redPoint;
    }

    public void setRedPoint(boolean z) {
        this.redPoint = z;
    }
}
