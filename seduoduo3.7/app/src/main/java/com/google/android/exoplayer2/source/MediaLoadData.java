package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* loaded from: classes.dex */
public final class MediaLoadData {

    /* renamed from: a */
    public final int f16628a;

    /* renamed from: b */
    public final int f16629b;
    @Nullable

    /* renamed from: c */
    public final Format f16630c;

    /* renamed from: d */
    public final int f16631d;
    @Nullable

    /* renamed from: e */
    public final Object f16632e;

    /* renamed from: f */
    public final long f16633f;

    /* renamed from: g */
    public final long f16634g;

    public MediaLoadData(int i) {
        this(i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public MediaLoadData(int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2) {
        this.f16628a = i;
        this.f16629b = i2;
        this.f16630c = format;
        this.f16631d = i3;
        this.f16632e = obj;
        this.f16633f = j;
        this.f16634g = j2;
    }
}
