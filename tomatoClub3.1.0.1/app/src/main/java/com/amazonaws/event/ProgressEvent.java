package com.amazonaws.event;

/* loaded from: classes.dex */
public class ProgressEvent {
    protected long a;
    protected int b;

    public ProgressEvent(long j) {
        this.a = j;
    }

    public long a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public void a(int i) {
        this.b = i;
    }

    public ProgressEvent(int i, long j) {
        this.b = i;
        this.a = j;
    }
}
