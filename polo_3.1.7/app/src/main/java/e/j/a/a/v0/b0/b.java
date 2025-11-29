package e.j.a.a.v0.b0;

import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import e.j.a.a.v0.h;

/* compiled from: CacheDataSinkFactory.java */
/* loaded from: classes.dex */
public final class b implements h.a {

    /* renamed from: a  reason: collision with root package name */
    public final Cache f10676a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10677b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10678c;

    public b(Cache cache, long j) {
        this(cache, j, 20480);
    }

    @Override // e.j.a.a.v0.h.a
    public h a() {
        return new CacheDataSink(this.f10676a, this.f10677b, this.f10678c);
    }

    public b(Cache cache, long j, int i2) {
        this.f10676a = cache;
        this.f10677b = j;
        this.f10678c = i2;
    }
}
