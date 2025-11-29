package tencent.p121d6;

import tencent.p681v6.C5817h0;

/* renamed from: tencent.d6.h */
/* loaded from: classes.dex */
public final class RangedUri {

    /* renamed from: a */
    public final long f7361a;

    /* renamed from: b */
    public final long f7362b;

    /* renamed from: c */
    public final String f7363c;

    /* renamed from: d */
    public int f7364d;

    public RangedUri(String str, long j, long j2) {
        this.f7363c = str == null ? "" : str;
        this.f7361a = j;
        this.f7362b = j2;
    }

    /* renamed from: a */
    public RangedUri m9178a(RangedUri hVar, String str) {
        String d0 = C5817h0.m2465d0(str, this.f7363c);
        if (hVar != null && d0.equals(C5817h0.m2465d0(str, hVar.f7363c))) {
            long j = this.f7362b;
            int i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if (i != 0) {
                long j2 = this.f7361a;
                if (j2 + j == hVar.f7361a) {
                    long j3 = hVar.f7362b;
                    return new RangedUri(d0, j2, j3 == -1 ? -1L : j + j3);
                }
            }
            long j4 = hVar.f7362b;
            if (j4 != -1) {
                long j5 = hVar.f7361a;
                if (j5 + j4 == this.f7361a) {
                    return new RangedUri(d0, j5, i == 0 ? -1L : j4 + j);
                }
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RangedUri.class != obj.getClass()) {
            return false;
        }
        RangedUri hVar = (RangedUri) obj;
        return this.f7361a == hVar.f7361a && this.f7362b == hVar.f7362b && this.f7363c.equals(hVar.f7363c);
    }

    public int hashCode() {
        if (this.f7364d == 0) {
            this.f7364d = this.f7363c.hashCode() + ((((527 + ((int) this.f7361a)) * 31) + ((int) this.f7362b)) * 31);
        }
        return this.f7364d;
    }

    public String toString() {
        String str = this.f7363c;
        long j = this.f7361a;
        long j2 = this.f7362b;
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
