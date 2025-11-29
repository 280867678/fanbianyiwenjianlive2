package com.google.android.exoplayer2.source.dash.p324l;

import android.net.Uri;
import p063c.p120j.p121a.p122a.p167p2.C2498o0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.h */
/* loaded from: classes.dex */
public final class C4363h {

    /* renamed from: a */
    public final long f16269a;

    /* renamed from: b */
    public final long f16270b;

    /* renamed from: c */
    private final String f16271c;

    /* renamed from: d */
    private int f16272d;

    public C4363h(String str, long j, long j2) {
        this.f16271c = str == null ? "" : str;
        this.f16269a = j;
        this.f16270b = j2;
    }

    /* renamed from: a */
    public C4363h m12965a(C4363h c4363h, String str) {
        String m12963c = m12963c(str);
        if (c4363h != null && m12963c.equals(c4363h.m12963c(str))) {
            long j = this.f16270b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f16269a;
                if (j3 + j == c4363h.f16269a) {
                    long j4 = c4363h.f16270b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new C4363h(m12963c, j3, j2);
                }
            }
            long j5 = c4363h.f16270b;
            if (j5 != -1) {
                long j6 = c4363h.f16269a;
                if (j6 + j5 == this.f16269a) {
                    if (j != -1) {
                        j2 = j5 + j;
                    }
                    return new C4363h(m12963c, j6, j2);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public Uri m12964b(String str) {
        return C2498o0.m18466d(str, this.f16271c);
    }

    /* renamed from: c */
    public String m12963c(String str) {
        return C2498o0.m18467c(str, this.f16271c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4363h.class != obj.getClass()) {
            return false;
        }
        C4363h c4363h = (C4363h) obj;
        return this.f16269a == c4363h.f16269a && this.f16270b == c4363h.f16270b && this.f16271c.equals(c4363h.f16271c);
    }

    public int hashCode() {
        if (this.f16272d == 0) {
            this.f16272d = ((((527 + ((int) this.f16269a)) * 31) + ((int) this.f16270b)) * 31) + this.f16271c.hashCode();
        }
        return this.f16272d;
    }

    public String toString() {
        String str = this.f16271c;
        long j = this.f16269a;
        long j2 = this.f16270b;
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
