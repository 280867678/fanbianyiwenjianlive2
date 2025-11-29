package com.google.android.exoplayer2.source.dash.p170a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.UriUtil;

/* renamed from: com.google.android.exoplayer2.source.dash.a.g */
/* loaded from: classes.dex */
public final class RangedUri {

    /* renamed from: a */
    public final long f16032a;

    /* renamed from: b */
    public final long f16033b;

    /* renamed from: c */
    private final String f16034c;

    /* renamed from: d */
    private int f16035d;

    public RangedUri(@Nullable String str, long j, long j2) {
        this.f16034c = str == null ? "" : str;
        this.f16032a = j;
        this.f16033b = j2;
    }

    /* renamed from: a */
    public Uri m21998a(String str) {
        return UriUtil.m20396a(str, this.f16034c);
    }

    /* renamed from: b */
    public String m21997b(String str) {
        return UriUtil.m20394b(str, this.f16034c);
    }

    @Nullable
    /* renamed from: a */
    public RangedUri m21999a(@Nullable RangedUri gVar, String str) {
        String b = m21997b(str);
        if (gVar == null || !b.equals(gVar.m21997b(str))) {
            return null;
        }
        long j = this.f16033b;
        long j2 = -1;
        if (j != -1) {
            long j3 = this.f16032a;
            if (j3 + j == gVar.f16032a) {
                long j4 = gVar.f16033b;
                if (j4 != -1) {
                    j2 = j + j4;
                }
                return new RangedUri(b, j3, j2);
            }
        }
        long j5 = gVar.f16033b;
        if (j5 != -1) {
            long j6 = gVar.f16032a;
            if (j6 + j5 == this.f16032a) {
                long j7 = this.f16033b;
                if (j7 != -1) {
                    j2 = j5 + j7;
                }
                return new RangedUri(b, j6, j2);
            }
        }
        return null;
    }

    public int hashCode() {
        if (this.f16035d == 0) {
            this.f16035d = ((((527 + ((int) this.f16032a)) * 31) + ((int) this.f16033b)) * 31) + this.f16034c.hashCode();
        }
        return this.f16035d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RangedUri gVar = (RangedUri) obj;
        return this.f16032a == gVar.f16032a && this.f16033b == gVar.f16033b && this.f16034c.equals(gVar.f16034c);
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f16034c + ", start=" + this.f16032a + ", length=" + this.f16033b + ")";
    }
}
