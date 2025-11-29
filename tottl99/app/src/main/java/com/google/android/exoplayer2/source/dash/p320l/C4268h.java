package com.google.android.exoplayer2.source.dash.p320l;

import android.net.Uri;
import p063c.p118i.p119a.p120a.p165p2.C2456o0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.h */
/* loaded from: classes.dex */
public final class C4268h {

    /* renamed from: a */
    public final long f16083a;

    /* renamed from: b */
    public final long f16084b;

    /* renamed from: c */
    private final String f16085c;

    /* renamed from: d */
    private int f16086d;

    public C4268h(String str, long j, long j2) {
        this.f16085c = str == null ? "" : str;
        this.f16083a = j;
        this.f16084b = j2;
    }

    /* renamed from: a */
    public C4268h mo15148a(C4268h c4268h, String str) {
        String mo15150c = mo15150c(str);
        if (c4268h != null && mo15150c.equals(c4268h.mo15150c(str))) {
            long j = this.f16084b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f16083a;
                if (j3 + j == c4268h.f16083a) {
                    long j4 = c4268h.f16084b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new C4268h(mo15150c, j3, j2);
                }
            }
            long j5 = c4268h.f16084b;
            if (j5 != -1) {
                long j6 = c4268h.f16083a;
                if (j6 + j5 == this.f16083a) {
                    if (j != -1) {
                        j2 = j5 + j;
                    }
                    return new C4268h(mo15150c, j6, j2);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public Uri mo15149b(String str) {
        return C2456o0.m11890d(str, this.f16085c);
    }

    /* renamed from: c */
    public String mo15150c(String str) {
        return C2456o0.m11889c(str, this.f16085c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4268h.class != obj.getClass()) {
            return false;
        }
        C4268h c4268h = (C4268h) obj;
        return this.f16083a == c4268h.f16083a && this.f16084b == c4268h.f16084b && this.f16085c.equals(c4268h.f16085c);
    }

    public int hashCode() {
        if (this.f16086d == 0) {
            this.f16086d = ((((527 + ((int) this.f16083a)) * 31) + ((int) this.f16084b)) * 31) + this.f16085c.hashCode();
        }
        return this.f16086d;
    }

    public String toString() {
        String str = this.f16085c;
        long j = this.f16083a;
        long j2 = this.f16084b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 81);
        sb.append("RangedUri(referenceUri=");
        sb.append(str);
        sb.append(", start=");
        sb.append(j);
        sb.append(", length=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }
}
