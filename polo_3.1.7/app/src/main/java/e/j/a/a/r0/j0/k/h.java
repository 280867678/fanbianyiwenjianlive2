package e.j.a.a.r0.j0.k;

import android.net.Uri;
import android.support.annotation.Nullable;
import e.j.a.a.w0.h0;

/* compiled from: RangedUri.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final long f10095a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10096b;

    /* renamed from: c  reason: collision with root package name */
    public final String f10097c;

    /* renamed from: d  reason: collision with root package name */
    public int f10098d;

    public h(@Nullable String str, long j, long j2) {
        this.f10097c = str == null ? "" : str;
        this.f10095a = j;
        this.f10096b = j2;
    }

    public Uri a(String str) {
        return h0.b(str, this.f10097c);
    }

    public String b(String str) {
        return h0.a(str, this.f10097c);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f10095a == hVar.f10095a && this.f10096b == hVar.f10096b && this.f10097c.equals(hVar.f10097c);
    }

    public int hashCode() {
        if (this.f10098d == 0) {
            this.f10098d = ((((527 + ((int) this.f10095a)) * 31) + ((int) this.f10096b)) * 31) + this.f10097c.hashCode();
        }
        return this.f10098d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f10097c + ", start=" + this.f10095a + ", length=" + this.f10096b + ")";
    }

    @Nullable
    public h a(@Nullable h hVar, String str) {
        String b2 = b(str);
        if (hVar != null && b2.equals(hVar.b(str))) {
            long j = this.f10096b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f10095a;
                if (j3 + j == hVar.f10095a) {
                    long j4 = hVar.f10096b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new h(b2, j3, j2);
                }
            }
            long j5 = hVar.f10096b;
            if (j5 != -1) {
                long j6 = hVar.f10095a;
                if (j6 + j5 == this.f10095a) {
                    long j7 = this.f10096b;
                    if (j7 != -1) {
                        j2 = j5 + j7;
                    }
                    return new h(b2, j6, j2);
                }
            }
        }
        return null;
    }
}
