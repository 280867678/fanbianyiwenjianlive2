package com.tencent.liteav.network.p382a;

/* renamed from: com.tencent.liteav.network.a.e */
/* loaded from: classes5.dex */
public final class C12862e {

    /* renamed from: a */
    public final String f44802a;

    /* renamed from: b */
    public final int f44803b;

    /* renamed from: c */
    public final int f44804c;

    /* renamed from: d */
    public final long f44805d;

    public C12862e(String str, int i, int i2, long j) {
        this.f44802a = str;
        this.f44803b = i;
        this.f44804c = i2 >= 600 ? i2 : 600;
        this.f44805d = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C12862e)) {
            return false;
        }
        C12862e eVar = (C12862e) obj;
        return this.f44802a.equals(eVar.f44802a) && this.f44803b == eVar.f44803b && this.f44804c == eVar.f44804c && this.f44805d == eVar.f44805d;
    }

    /* renamed from: a */
    public boolean m28168a() {
        return this.f44803b == 5;
    }
}
