package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class SeekParameters {

    /* renamed from: a */
    public static final SeekParameters f14231a = new SeekParameters(0, 0);

    /* renamed from: b */
    public static final SeekParameters f14232b = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final SeekParameters f14233c = new SeekParameters(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final SeekParameters f14234d = new SeekParameters(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final SeekParameters f14235e = f14231a;

    /* renamed from: f */
    public final long f14236f;

    /* renamed from: g */
    public final long f14237g;

    public SeekParameters(long j, long j2) {
        boolean z = true;
        Assertions.m25714a(j >= 0);
        Assertions.m25714a(j2 < 0 ? false : z);
        this.f14236f = j;
        this.f14237g = j2;
    }

    /* renamed from: a */
    public long m30240a(long j, long j2, long j3) {
        if (this.f14236f == 0 && this.f14237g == 0) {
            return j;
        }
        long d = Util.m25275d(j, this.f14236f, Long.MIN_VALUE);
        long a = Util.m25357a(j, this.f14237g, Long.MAX_VALUE);
        boolean z = true;
        boolean z2 = d <= j2 && j2 <= a;
        if (d > j3 || j3 > a) {
            z = false;
        }
        return (!z2 || !z) ? z2 ? j2 : z ? j3 : d : Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters seekParameters = (SeekParameters) obj;
        return this.f14236f == seekParameters.f14236f && this.f14237g == seekParameters.f14237g;
    }

    public int hashCode() {
        return (((int) this.f14236f) * 31) + ((int) this.f14237g);
    }
}
