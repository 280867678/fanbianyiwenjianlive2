package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class VideoNumEvent {
    public static final int NUM = 1;
    private int code;
    private Object data;

    public VideoNumEvent(int i) {
        this.code = i;
    }

    public VideoNumEvent(int i, Object obj) {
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
