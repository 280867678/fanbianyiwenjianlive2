package com.amazonaws.event;

/* loaded from: classes2.dex */
public class ProgressEvent {

    /* renamed from: a */
    public static final int f6210a = 1;

    /* renamed from: b */
    public static final int f6211b = 2;

    /* renamed from: c */
    public static final int f6212c = 4;

    /* renamed from: d */
    public static final int f6213d = 8;

    /* renamed from: e */
    public static final int f6214e = 16;

    /* renamed from: f */
    public static final int f6215f = 32;

    /* renamed from: g */
    public static final int f6216g = 1024;

    /* renamed from: h */
    public static final int f6217h = 2048;

    /* renamed from: i */
    public static final int f6218i = 4096;

    /* renamed from: j */
    protected long f6219j;

    /* renamed from: k */
    protected int f6220k;

    public ProgressEvent(long j) {
        this.f6219j = j;
    }

    public ProgressEvent(int i, long j) {
        this.f6220k = i;
        this.f6219j = j;
    }

    /* renamed from: a */
    public void m66037a(long j) {
        this.f6219j = j;
    }

    /* renamed from: a */
    public long m66039a() {
        return this.f6219j;
    }

    /* renamed from: b */
    public int m66036b() {
        return this.f6220k;
    }

    /* renamed from: a */
    public void m66038a(int i) {
        this.f6220k = i;
    }
}
