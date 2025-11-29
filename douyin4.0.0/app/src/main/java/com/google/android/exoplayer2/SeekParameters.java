package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.aa */
/* loaded from: classes.dex */
public final class SeekParameters {

    /* renamed from: a */
    public static final SeekParameters f15279a = new SeekParameters(0, 0);

    /* renamed from: b */
    public static final SeekParameters f15280b = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final SeekParameters f15281c = new SeekParameters(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final SeekParameters f15282d = new SeekParameters(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final SeekParameters f15283e = f15279a;

    /* renamed from: f */
    public final long f15284f;

    /* renamed from: g */
    public final long f15285g;

    public SeekParameters(long j, long j2) {
        boolean z = true;
        Assertions.m22987a(j >= 0);
        Assertions.m22987a(j2 < 0 ? false : z);
        this.f15284f = j;
        this.f15285g = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekParameters aaVar = (SeekParameters) obj;
        return this.f15284f == aaVar.f15284f && this.f15285g == aaVar.f15285g;
    }

    public int hashCode() {
        return (((int) this.f15284f) * 31) + ((int) this.f15285g);
    }
}
