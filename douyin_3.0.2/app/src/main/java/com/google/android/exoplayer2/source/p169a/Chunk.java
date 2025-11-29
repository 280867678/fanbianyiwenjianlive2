package com.google.android.exoplayer2.source.p169a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.a.c */
/* loaded from: classes.dex */
public abstract class Chunk implements Loader.AbstractC2476c {

    /* renamed from: b */
    public final DataSpec f15767b;

    /* renamed from: c */
    public final int f15768c;

    /* renamed from: d */
    public final Format f15769d;

    /* renamed from: e */
    public final int f15770e;
    @Nullable

    /* renamed from: f */
    public final Object f15771f;

    /* renamed from: g */
    public final long f15772g;

    /* renamed from: h */
    public final long f15773h;

    /* renamed from: i */
    protected final DataSource f15774i;

    /* renamed from: e */
    public abstract long mo21773e();

    public Chunk(DataSource hVar, DataSpec dataSpec, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        this.f15774i = (DataSource) Assertions.m20406a(hVar);
        this.f15767b = (DataSpec) Assertions.m20406a(dataSpec);
        this.f15768c = i;
        this.f15769d = format;
        this.f15770e = i2;
        this.f15771f = obj;
        this.f15772g = j;
        this.f15773h = j2;
    }

    /* renamed from: d */
    public final long m22199d() {
        return this.f15773h - this.f15772g;
    }
}
