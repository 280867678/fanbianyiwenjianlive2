package com.google.android.exoplayer2.source.p189a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.source.a.c */
/* loaded from: classes.dex */
public abstract class Chunk implements Loader.AbstractC2838c {

    /* renamed from: b */
    public final DataSpec f17793b;

    /* renamed from: c */
    public final int f17794c;

    /* renamed from: d */
    public final Format f17795d;

    /* renamed from: e */
    public final int f17796e;
    @Nullable

    /* renamed from: f */
    public final Object f17797f;

    /* renamed from: g */
    public final long f17798g;

    /* renamed from: h */
    public final long f17799h;

    /* renamed from: i */
    protected final DataSource f17800i;

    /* renamed from: e */
    public abstract long mo24358e();

    public Chunk(DataSource hVar, DataSpec dataSpec, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        this.f17800i = (DataSource) Assertions.m22991a(hVar);
        this.f17793b = (DataSpec) Assertions.m22991a(dataSpec);
        this.f17794c = i;
        this.f17795d = format;
        this.f17796e = i2;
        this.f17797f = obj;
        this.f17798g = j;
        this.f17799h = j2;
    }

    /* renamed from: d */
    public final long m24784d() {
        return this.f17799h - this.f17798g;
    }
}
