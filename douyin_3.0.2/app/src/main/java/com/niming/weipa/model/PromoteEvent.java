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

    public PromoteEvent(int i, Object obj) {
        this.code = i;
        this.data = obj;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public boolean isCode(int i) {
        return this.code == i;
    }
}
