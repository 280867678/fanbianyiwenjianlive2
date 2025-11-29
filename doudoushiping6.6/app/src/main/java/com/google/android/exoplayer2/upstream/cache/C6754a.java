package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.AbstractC6780g;

/* renamed from: com.google.android.exoplayer2.upstream.cache.a */
/* loaded from: classes4.dex */
public final class C6754a implements AbstractC6780g.AbstractC6781a {

    /* renamed from: a */
    private final Cache f22229a;

    /* renamed from: b */
    private final long f22230b;

    /* renamed from: c */
    private final int f22231c;

    public C6754a(Cache cache, long j) {
        this(cache, j, CacheDataSink.f22217a);
    }

    public C6754a(Cache cache, long j, int i) {
        this.f22229a = cache;
        this.f22230b = j;
        this.f22231c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g.AbstractC6781a
    /* renamed from: a */
    public AbstractC6780g mo47909a() {
        return new CacheDataSink(this.f22229a, this.f22230b, this.f22231c);
    }
}
