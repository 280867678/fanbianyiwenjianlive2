package com.google.android.exoplayer2.source.dash.p319l;

import android.net.Uri;
import p063c.p118i.p119a.p120a.p165p2.C2474o0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.h */
/* loaded from: classes.dex */
public final class C4290h {

    /* renamed from: a */
    public final long f16096a;

    /* renamed from: b */
    public final long f16097b;

    /* renamed from: c */
    private final String f16098c;

    /* renamed from: d */
    private int f16099d;

    public C4290h(String str, long j, long j2) {
        this.f16098c = str == null ? "" : str;
        this.f16096a = j;
        this.f16097b = j2;
    }

    /* renamed from: a */
    public C4290h m12055a(C4290h c4290h, String str) {
        String m12053c = m12053c(str);
        if (c4290h != null && m12053c.equals(c4290h.m12053c(str))) {
            long j = this.f16097b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f16096a;
                if (j3 + j == c4290h.f16096a) {
                    long j4 = c4290h.f16097b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new C4290h(m12053c, j3, j2);
                }
            }
            long j5 = c4290h.f16097b;
            if (j5 != -1) {
                long j6 = c4290h.f16096a;
                if (j6 + j5 == this.f16096a) {
                    if (j != -1) {
                        j2 = j5 + j;
                    }
                    return new C4290h(m12053c, j6, j2);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public Uri m12054b(String str) {
        return C2474o0.m17459d(str, this.f16098c);
    }

    /* renamed from: c */
    public String m12053c(String str) {
        return C2474o0.m17460c(str, this.f16098c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4290h.class != obj.getClass()) {
            return false;
        }
        C4290h c4290h = (C4290h) obj;
        return this.f16096a == c4290h.f16096a && this.f16097b == c4290h.f16097b && this.f16098c.equals(c4290h.f16098c);
    }

    public int hashCode() {
        if (this.f16099d == 0) {
            this.f16099d = ((((527 + ((int) this.f16096a)) * 31) + ((int) this.f16097b)) * 31) + this.f16098c.hashCode();
        }
        return this.f16099d;
    }

    public String toString() {
        String str = this.f16098c;
        long j = this.f16096a;
        long j2 = this.f16097b;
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
