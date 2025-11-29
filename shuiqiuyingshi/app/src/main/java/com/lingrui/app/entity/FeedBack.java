package com.lingrui.app.entity;

/* loaded from: classes6.dex */
public class FeedBack {
    private boolean isCheck;
    private String name;

    public FeedBack(String str, boolean z) {
        this.name = str;
        this.isCheck = z;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }
}
