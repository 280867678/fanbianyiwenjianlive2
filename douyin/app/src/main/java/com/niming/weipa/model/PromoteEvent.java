package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class PromoteEvent {
    public static final int GO_IN_DOWN = 1;
    public static final int GO_IN_UP = 2;
    private int code;
    private Object data;

    public PromoteEvent(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    public Object getData() {
        return this.data;
    }

    public boolean isCode(int i) {
        return this.code == i;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public PromoteEvent(int i, Object obj) {
        this.code = i;
        this.data = obj;
    }
}
