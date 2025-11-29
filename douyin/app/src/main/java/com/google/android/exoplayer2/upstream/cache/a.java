package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.g;

/* compiled from: CacheDataSinkFactory.java */
/* loaded from: classes.dex */
public final class a implements g.a {

    /* renamed from: a  reason: collision with root package name */
    private final Cache f5530a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5531b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5532c;

    public a(Cache cache, long j) {
        this(cache, j, CacheDataSink.l);
    }

    @Override // com.google.android.exoplayer2.upstream.g.a
    public g a() {
        return new CacheDataSink(this.f5530a, this.f5531b, this.f5532c);
    }

    public a(Cache cache, long j, int i) {
        this.f5530a = cache;
        this.f5531b = j;
        this.f5532c = i;
    }
}
