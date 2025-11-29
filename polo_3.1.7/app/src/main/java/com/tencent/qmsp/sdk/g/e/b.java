package com.tencent.qmsp.sdk.g.e;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public int f6667a;

    /* renamed from: b  reason: collision with root package name */
    public long f6668b;

    /* renamed from: c  reason: collision with root package name */
    public String f6669c;

    /* renamed from: d  reason: collision with root package name */
    public String f6670d;

    public b(String str) {
        this.f6669c = str;
    }

    public void a(int i2) {
        this.f6667a = i2;
    }

    public void a(long j) {
        this.f6668b = j;
    }

    public void a(String str) {
        this.f6670d = str;
    }

    public boolean a() {
        return this.f6668b > System.currentTimeMillis();
    }

    public void b() {
        this.f6668b = 0L;
    }
}
