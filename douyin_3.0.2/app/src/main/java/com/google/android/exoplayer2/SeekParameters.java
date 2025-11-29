package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.aa */
/* loaded from: classes.dex */
public final class SeekParameters {

    /* renamed from: a */
    public static final SeekParameters f13253a = new SeekParameters(0, 0);

    /* renamed from: b */
    public static final SeekParameters f13254b = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final SeekParameters f13255c = new SeekParameters(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final SeekParameters f13256d = new SeekParameters(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final SeekParameters f13257e = f13253a;

    /* renamed from: f */
    public final long f13258f;

    /* renamed from: g */
    public final long f13259g;

    public SeekParameters(long j, long j2) {
        boolean z = true;
        Assertions.m20402a(j >= 0);
        Assertions.m20402a(j2 < 0 ? false : z);
        this.f13258f = j;
        this.f13259g = j2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekParameters aaVar = (SeekParameters) obj;
        return this.f13258f == aaVar.f13258f && this.f13259g == aaVar.f13259g;
    }

    public int hashCode() {
        return (((int) this.f13258f) * 31) + ((int) this.f13259g);
    }
}
