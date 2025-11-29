package com.google.android.exoplayer2.source.dash.p190a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.UriUtil;

/* renamed from: com.google.android.exoplayer2.source.dash.a.g */
/* loaded from: classes.dex */
public final class RangedUri {

    /* renamed from: a */
    public final long f18058a;

    /* renamed from: b */
    public final long f18059b;

    /* renamed from: c */
    private final String f18060c;

    /* renamed from: d */
    private int f18061d;

    public RangedUri(@Nullable String str, long j, long j2) {
        this.f18060c = str == null ? "" : str;
        this.f18058a = j;
        this.f18059b = j2;
    }

    /* renamed from: a */
    public Uri m24583a(String str) {
        return UriUtil.m22981a(str, this.f18060c);
    }

    /* renamed from: b */
    public String m24582b(String str) {
        return UriUtil.m22979b(str, this.f18060c);
    }

    @Nullable
    /* renamed from: a */
    public RangedUri m24584a(@Nullable RangedUri gVar, String str) {
        String b = m24582b(str);
        if (gVar == null || !b.equals(gVar.m24582b(str))) {
            return null;
        }
        long j = this.f18059b;
        long j2 = -1;
        if (j != -1) {
            long j3 = this.f18058a;
            if (j3 + j == gVar.f18058a) {
                long j4 = gVar.f18059b;
                if (j4 != -1) {
                    j2 = j + j4;
                }
                return new RangedUri(b, j3, j2);
            }
        }
        long j5 = gVar.f18059b;
        if (j5 != -1) {
            long j6 = gVar.f18058a;
            if (j6 + j5 == this.f18058a) {
                long j7 = this.f18059b;
                if (j7 != -1) {
                    j2 = j5 + j7;
                }
                return new RangedUri(b, j6, j2);
            }
        }
        return null;
    }

    public int hashCode() {
        if (this.f18061d == 0) {
            this.f18061d = ((((527 + ((int) this.f18058a)) * 31) + ((int) this.f18059b)) * 31) + this.f18060c.hashCode();
        }
        return this.f18061d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RangedUri gVar = (RangedUri) obj;
        return this.f18058a == gVar.f18058a && this.f18059b == gVar.f18059b && this.f18060c.equals(gVar.f18060c);
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f18060c + ", start=" + this.f18058a + ", length=" + this.f18059b + ")";
    }
}
