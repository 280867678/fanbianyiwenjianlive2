package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.net.Uri;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.UriUtil;

/* renamed from: e.j.a.a.r0.j0.k.h */
/* loaded from: classes.dex */
public final class RangedUri {

    /* renamed from: a */
    public final long f15236a;

    /* renamed from: b */
    public final long f15237b;

    /* renamed from: c */
    public final String f15238c;

    /* renamed from: d */
    public int f15239d;

    public RangedUri(@Nullable String str, long j, long j2) {
        this.f15238c = str == null ? "" : str;
        this.f15236a = j;
        this.f15237b = j2;
    }

    /* renamed from: a */
    public Uri m7355a(String str) {
        return UriUtil.m6293b(str, this.f15238c);
    }

    /* renamed from: b */
    public String m7354b(String str) {
        return UriUtil.m6295a(str, this.f15238c);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RangedUri.class != obj.getClass()) {
            return false;
        }
        RangedUri hVar = (RangedUri) obj;
        return this.f15236a == hVar.f15236a && this.f15237b == hVar.f15237b && this.f15238c.equals(hVar.f15238c);
    }

    public int hashCode() {
        if (this.f15239d == 0) {
            this.f15239d = ((((527 + ((int) this.f15236a)) * 31) + ((int) this.f15237b)) * 31) + this.f15238c.hashCode();
        }
        return this.f15239d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f15238c + ", start=" + this.f15236a + ", length=" + this.f15237b + ")";
    }

    @Nullable
    /* renamed from: a */
    public RangedUri m7356a(@Nullable RangedUri hVar, String str) {
        String b = m7354b(str);
        if (hVar != null && b.equals(hVar.m7354b(str))) {
            long j = this.f15237b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f15236a;
                if (j3 + j == hVar.f15236a) {
                    long j4 = hVar.f15237b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new RangedUri(b, j3, j2);
                }
            }
            long j5 = hVar.f15237b;
            if (j5 != -1) {
                long j6 = hVar.f15236a;
                if (j6 + j5 == this.f15236a) {
                    long j7 = this.f15237b;
                    if (j7 != -1) {
                        j2 = j5 + j7;
                    }
                    return new RangedUri(b, j6, j2);
                }
            }
        }
        return null;
    }
}
