package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class LabelLogBean {
    private String child;
    private String parent;

    public String getParent() {
        return this.parent;
    }

    public void setParent(String str) {
        this.parent = str;
    }

    public String getChild() {
        return this.child;
    }

    public void setChild(String str) {
        this.child = str;
    }

    public String toString() {
        return "LabelLogBean{parent='" + this.parent + "', child='" + this.child + "'}";
    }
}
