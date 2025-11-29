package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class MainEvent {
    public static final int JUMP_HOME = 1001;
    public static final int JUMP_LIVE = 1002;
    public static final int JUMP_MINE = 1003;
    public int arg1;
    public int arg2;
    public Object obj;
    public int what;

    public MainEvent(int i, int i2) {
        this.what = i;
        this.arg1 = i2;
    }

    public MainEvent(int i, int i2, int i3) {
        this.what = i;
        this.arg1 = i2;
        this.arg2 = i3;
    }

    public MainEvent(int i, int i2, int i3, Object obj) {
        this.what = i;
        this.arg1 = i2;
        this.arg2 = i3;
        this.obj = obj;
    }

    public MainEvent(int i) {
        this.what = i;
    }
}
