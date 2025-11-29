package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class WatchPreEvent {
    public static final byte CHIOCE = 30;
    public static final byte NO_CHIOCE = 20;
    public static final byte OVER_LABEL = 10;
    private Object obj;
    public int what;

    public WatchPreEvent(int i) {
        this.what = i;
    }

    public int getWhat() {
        return this.what;
    }

    public void setWhat(int i) {
        this.what = i;
    }

    public Object getObj() {
        return this.obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }
}
