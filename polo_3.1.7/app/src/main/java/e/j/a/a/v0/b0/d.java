package e.j.a.a.v0.b0;

import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.v0.b0.c;
import e.j.a.a.v0.h;
import e.j.a.a.v0.j;
import e.j.a.a.v0.t;

/* compiled from: CacheDataSourceFactory.java */
/* loaded from: classes.dex */
public final class d implements j.a {

    /* renamed from: a  reason: collision with root package name */
    public final Cache f10688a;

    /* renamed from: b  reason: collision with root package name */
    public final j.a f10689b;

    /* renamed from: c  reason: collision with root package name */
    public final j.a f10690c;

    /* renamed from: d  reason: collision with root package name */
    public final h.a f10691d;

    /* renamed from: e  reason: collision with root package name */
    public final int f10692e;

    /* renamed from: f  reason: collision with root package name */
    public final c.a f10693f;

    public d(Cache cache, j.a aVar, int i2) {
        this(cache, aVar, i2, 2097152L);
    }

    public d(Cache cache, j.a aVar, int i2, long j) {
        this(cache, aVar, new t(), new b(cache, j), i2, null);
    }

    @Override // e.j.a.a.v0.j.a
    public c a() {
        Cache cache = this.f10688a;
        j a2 = this.f10689b.a();
        j a3 = this.f10690c.a();
        h.a aVar = this.f10691d;
        return new c(cache, a2, a3, aVar != null ? aVar.a() : null, this.f10692e, this.f10693f);
    }

    public d(Cache cache, j.a aVar, j.a aVar2, h.a aVar3, int i2, c.a aVar4) {
        this.f10688a = cache;
        this.f10689b = aVar;
        this.f10690c = aVar2;
        this.f10691d = aVar3;
        this.f10692e = i2;
        this.f10693f = aVar4;
    }
}
