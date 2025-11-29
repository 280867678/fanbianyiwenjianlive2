package com.google.android.exoplayer2.source.dash.p205a;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6811ac;

/* renamed from: com.google.android.exoplayer2.source.dash.a.g */
/* loaded from: classes4.dex */
public final class C6413g {

    /* renamed from: a */
    public final long f20151a;

    /* renamed from: b */
    public final long f20152b;

    /* renamed from: c */
    private final String f20153c;

    /* renamed from: d */
    private int f20154d;

    public C6413g(@AbstractC0209ag String str, long j, long j2) {
        this.f20153c = str == null ? "" : str;
        this.f20151a = j;
        this.f20152b = j2;
    }

    /* renamed from: a */
    public Uri m49445a(String str) {
        return C6811ac.m47804a(str, this.f20153c);
    }

    /* renamed from: b */
    public String m49444b(String str) {
        return C6811ac.m47802b(str, this.f20153c);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C6413g m49446a(@AbstractC0209ag C6413g gVar, String str) {
        String b = m49444b(str);
        if (gVar != null && b.equals(gVar.m49444b(str))) {
            long j = this.f20152b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f20151a;
                if (j3 + j == gVar.f20151a) {
                    long j4 = gVar.f20152b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new C6413g(b, j3, j2);
                }
            }
            long j5 = gVar.f20152b;
            if (j5 != -1) {
                long j6 = gVar.f20151a;
                if (j6 + j5 == this.f20151a) {
                    long j7 = this.f20152b;
                    if (j7 != -1) {
                        j2 = j5 + j7;
                    }
                    return new C6413g(b, j6, j2);
                }
            }
        }
        return null;
    }

    public int hashCode() {
        if (this.f20154d == 0) {
            this.f20154d = ((((527 + ((int) this.f20151a)) * 31) + ((int) this.f20152b)) * 31) + this.f20153c.hashCode();
        }
        return this.f20154d;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6413g gVar = (C6413g) obj;
        return this.f20151a == gVar.f20151a && this.f20152b == gVar.f20152b && this.f20153c.equals(gVar.f20153c);
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f20153c + ", start=" + this.f20151a + ", length=" + this.f20152b + ")";
    }
}
