package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class MainEvent {
    public static final int BACK_VIEWPAGER = 1;
    public static final int FORWARD_PERSON_PAGE = 3;
    public static final int FORWARD_VIEWPAGER = 2;
    private int code;
    private Object data;

    public MainEvent(int i) {
        this.code = i;
    }

    public MainEvent(int i, Object obj) {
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
