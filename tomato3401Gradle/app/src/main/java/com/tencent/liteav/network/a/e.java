package com.tencent.liteav.network.a;

/* compiled from: Record.java */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final String f1330a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1331b;
    public final int c;
    public final long d;

    public e(String str, int i, int i2, long j) {
        this.f1330a = str;
        this.f1331b = i;
        this.c = i2 >= 600 ? i2 : 600;
        this.d = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1330a.equals(eVar.f1330a) && this.f1331b == eVar.f1331b && this.c == eVar.c && this.d == eVar.d;
    }

    public boolean a() {
        return this.f1331b == 5;
    }
}
