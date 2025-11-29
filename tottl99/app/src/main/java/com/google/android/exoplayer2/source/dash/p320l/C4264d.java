package com.google.android.exoplayer2.source.dash.p320l;

import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.d */
/* loaded from: classes.dex */
public final class C4264d {

    /* renamed from: a */
    public final String f16065a;

    /* renamed from: b */
    public final String f16066b;

    /* renamed from: c */
    public final String f16067c;

    public C4264d(String str, String str2, String str3) {
        this.f16065a = str;
        this.f16066b = str2;
        this.f16067c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4264d.class != obj.getClass()) {
            return false;
        }
        C4264d c4264d = (C4264d) obj;
        return C2458p0.m11948b(this.f16065a, c4264d.f16065a) && C2458p0.m11948b(this.f16066b, c4264d.f16066b) && C2458p0.m11948b(this.f16067c, c4264d.f16067c);
    }

    public int hashCode() {
        int hashCode = this.f16065a.hashCode() * 31;
        String str = this.f16066b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16067c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }
}
