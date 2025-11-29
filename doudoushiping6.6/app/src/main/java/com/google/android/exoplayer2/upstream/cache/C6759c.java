package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.AbstractC6780g;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6797r;
import com.google.android.exoplayer2.upstream.cache.C6755b;

/* renamed from: com.google.android.exoplayer2.upstream.cache.c */
/* loaded from: classes4.dex */
public final class C6759c implements AbstractC6782h.AbstractC6783a {

    /* renamed from: a */
    private final Cache f22261a;

    /* renamed from: b */
    private final AbstractC6782h.AbstractC6783a f22262b;

    /* renamed from: c */
    private final AbstractC6782h.AbstractC6783a f22263c;

    /* renamed from: d */
    private final AbstractC6780g.AbstractC6781a f22264d;

    /* renamed from: e */
    private final int f22265e;

    /* renamed from: f */
    private final C6755b.AbstractC6757b f22266f;

    public C6759c(Cache cache, AbstractC6782h.AbstractC6783a aVar) {
        this(cache, aVar, 0);
    }

    public C6759c(Cache cache, AbstractC6782h.AbstractC6783a aVar, int i) {
        this(cache, aVar, i, 2097152L);
    }

    public C6759c(Cache cache, AbstractC6782h.AbstractC6783a aVar, int i, long j) {
        this(cache, aVar, new C6797r(), new C6754a(cache, j), i, null);
    }

    public C6759c(Cache cache, AbstractC6782h.AbstractC6783a aVar, AbstractC6782h.AbstractC6783a aVar2, AbstractC6780g.AbstractC6781a aVar3, int i, C6755b.AbstractC6757b bVar) {
        this.f22261a = cache;
        this.f22262b = aVar;
        this.f22263c = aVar2;
        this.f22264d = aVar3;
        this.f22265e = i;
        this.f22266f = bVar;
    }

    /* renamed from: b */
    public C6755b mo47852a() {
        Cache cache = this.f22261a;
        AbstractC6782h a = this.f22262b.mo47852a();
        AbstractC6782h a2 = this.f22263c.mo47852a();
        AbstractC6780g.AbstractC6781a aVar = this.f22264d;
        return new C6755b(cache, a, a2, aVar != null ? aVar.mo47909a() : null, this.f22265e, this.f22266f);
    }
}
