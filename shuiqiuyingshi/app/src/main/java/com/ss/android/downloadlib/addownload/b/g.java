package com.ss.android.downloadlib.addownload.b;

/* compiled from: OpenAppResult.java */
/* loaded from: classes6.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private int f4207a;

    /* renamed from: b  reason: collision with root package name */
    private int f4208b;
    private String c;

    public g(int i) {
        this(i, 0, null);
    }

    public g(int i, int i2) {
        this(i, i2, null);
    }

    public g(int i, String str) {
        this(i, 0, str);
    }

    public g(int i, int i2, String str) {
        this.f4207a = i;
        this.f4208b = i2;
        this.c = str;
    }

    public int getType() {
        return this.f4207a;
    }

    public int a() {
        return this.f4208b;
    }

    public String b() {
        return this.c;
    }
}
