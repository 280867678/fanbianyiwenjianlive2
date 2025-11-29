package com.google.android.exoplayer2.source.d0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.a;

/* compiled from: Chunk.java */
/* loaded from: classes.dex */
public abstract class c implements Loader.c {

    /* renamed from: a  reason: collision with root package name */
    public final DataSpec f5094a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5095b;

    /* renamed from: c  reason: collision with root package name */
    public final Format f5096c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5097d;
    @Nullable
    public final Object e;
    public final long f;
    public final long g;
    protected final h h;

    public c(h hVar, DataSpec dataSpec, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        this.h = (h) a.a(hVar);
        this.f5094a = (DataSpec) a.a(dataSpec);
        this.f5095b = i;
        this.f5096c = format;
        this.f5097d = i2;
        this.e = obj;
        this.f = j;
        this.g = j2;
    }

    public abstract long c();

    public final long d() {
        return this.g - this.f;
    }
}
