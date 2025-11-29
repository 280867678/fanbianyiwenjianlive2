package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class QuesBean {
    public boolean isChoose;
    public String name;

    public QuesBean(boolean z, String str) {
        this.isChoose = z;
        this.name = str;
    }

    public QuesBean(String str) {
        this.name = str;
    }

    public QuesBean() {
    }

    public boolean isChoose() {
        return this.isChoose;
    }

    public void setChoose(boolean z) {
        this.isChoose = z;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
