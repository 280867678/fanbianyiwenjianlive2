package com.bumptech.glide.load.p245b;

import android.support.p025v4.p033f.C0357k;
import android.util.Log;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.DecodeJob;
import com.bumptech.glide.load.p245b.EngineResource;
import com.bumptech.glide.load.p245b.p247b.DiskCache;
import com.bumptech.glide.load.p245b.p247b.DiskCacheAdapter;
import com.bumptech.glide.load.p245b.p247b.MemoryCache;
import com.bumptech.glide.load.p245b.p248c.GlideExecutor;
import com.bumptech.glide.p237e.ResourceCallback;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.LogTime;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.load.b.k */
/* loaded from: classes.dex */
public class Engine implements MemoryCache.AbstractC2767a, EngineJobListener, EngineResource.AbstractC2806a {

    /* renamed from: a */
    private static final boolean f13965a = Log.isLoggable("Engine", 2);

    /* renamed from: b */
    private final Jobs f13966b;

    /* renamed from: c */
    private final EngineKeyFactory f13967c;

    /* renamed from: d */
    private final MemoryCache f13968d;

    /* renamed from: e */
    private final C2797b f13969e;

    /* renamed from: f */
    private final ResourceRecycler f13970f;

    /* renamed from: g */
    private final C2799c f13971g;

    /* renamed from: h */
    private final C2795a f13972h;

    /* renamed from: i */
    private final ActiveResources f13973i;

    public Engine(MemoryCache hVar, DiskCache.AbstractC2761a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, boolean z) {
        this(hVar, aVar, aVar2, aVar3, aVar4, aVar5, null, null, null, null, null, null, z);
    }

    Engine(MemoryCache hVar, DiskCache.AbstractC2761a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, Jobs sVar, EngineKeyFactory oVar, ActiveResources aVar6, C2797b bVar, C2795a aVar7, ResourceRecycler yVar, boolean z) {
        this.f13968d = hVar;
        this.f13971g = new C2799c(aVar);
        ActiveResources aVar8 = aVar6 == null ? new ActiveResources(z) : aVar6;
        this.f13973i = aVar8;
        aVar8.m11070a(this);
        this.f13967c = oVar == null ? new EngineKeyFactory() : oVar;
        this.f13966b = sVar == null ? new Jobs() : sVar;
        this.f13969e = bVar == null ? new C2797b(aVar2, aVar3, aVar4, aVar5, this) : bVar;
        this.f13972h = aVar7 == null ? new C2795a(this.f13971g) : aVar7;
        this.f13970f = yVar == null ? new ResourceRecycler() : yVar;
        hVar.mo10972a(this);
    }

    /* renamed from: a */
    public synchronized <R> C2800d m10878a(GlideContext eVar, Object obj, Key gVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority gVar2, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options jVar2, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback iVar, Executor executor) {
        long a = f13965a ? LogTime.m11226a() : 0L;
        EngineKey a2 = this.f13967c.m10836a(obj, gVar, i, i2, map, cls, cls2, jVar2);
        EngineResource<?> a3 = m10875a(a2, z3);
        if (a3 != null) {
            iVar.mo11302a(a3, DataSource.MEMORY_CACHE);
            if (f13965a) {
                m10874a("Loaded resource from active resources", a, a2);
            }
            return null;
        }
        EngineResource<?> b = m10872b(a2, z3);
        if (b != null) {
            iVar.mo11302a(b, DataSource.MEMORY_CACHE);
            if (f13965a) {
                m10874a("Loaded resource from cache", a, a2);
            }
            return null;
        }
        EngineJob<?> a4 = this.f13966b.m10816a(a2, z6);
        if (a4 != null) {
            a4.m10862a(iVar, executor);
            if (f13965a) {
                m10874a("Added to existing load", a, a2);
            }
            return new C2800d(iVar, a4);
        }
        EngineJob<R> a5 = this.f13969e.m10869a(a2, z3, z4, z5, z6);
        DecodeJob<R> a6 = this.f13972h.m10871a(eVar, obj, a2, gVar, i, i2, cls, cls2, gVar2, jVar, map, z, z2, z6, jVar2, a5);
        this.f13966b.m10817a((Key) a2, (EngineJob<?>) a5);
        a5.m10862a(iVar, executor);
        a5.m10855b(a6);
        if (f13965a) {
            m10874a("Started new load", a, a2);
        }
        return new C2800d(iVar, a5);
    }

    /* renamed from: a */
    private static void m10874a(String str, long j, Key gVar) {
        Log.v("Engine", str + " in " + LogTime.m11225a(j) + "ms, key: " + gVar);
    }

    /* renamed from: a */
    private EngineResource<?> m10875a(Key gVar, boolean z) {
        if (!z) {
            return null;
        }
        EngineResource<?> b = this.f13973i.m11067b(gVar);
        if (b != null) {
            b.m10832g();
        }
        return b;
    }

    /* renamed from: b */
    private EngineResource<?> m10872b(Key gVar, boolean z) {
        if (!z) {
            return null;
        }
        EngineResource<?> a = m10876a(gVar);
        if (a != null) {
            a.m10832g();
            this.f13973i.m11068a(gVar, a);
        }
        return a;
    }

    /* renamed from: a */
    private EngineResource<?> m10876a(Key gVar) {
        Resource<?> a = this.f13968d.mo10971a(gVar);
        if (a == null) {
            return null;
        }
        if (a instanceof EngineResource) {
            return (EngineResource) a;
        }
        return new EngineResource<>(a, true, true);
    }

    /* renamed from: a */
    public void m10877a(Resource<?> vVar) {
        if (vVar instanceof EngineResource) {
            ((EngineResource) vVar).m10831h();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // com.bumptech.glide.load.p245b.EngineJobListener
    /* renamed from: a */
    public synchronized void mo10837a(EngineJob<?> lVar, Key gVar, EngineResource<?> pVar) {
        if (pVar != null) {
            pVar.m10834a(gVar, this);
            if (pVar.m10833b()) {
                this.f13973i.m11068a(gVar, pVar);
            }
        }
        this.f13966b.m10814b(gVar, lVar);
    }

    @Override // com.bumptech.glide.load.p245b.EngineJobListener
    /* renamed from: a */
    public synchronized void mo10838a(EngineJob<?> lVar, Key gVar) {
        this.f13966b.m10814b(gVar, lVar);
    }

    @Override // com.bumptech.glide.load.p245b.p247b.MemoryCache.AbstractC2767a
    /* renamed from: b */
    public void mo10873b(Resource<?> vVar) {
        this.f13970f.m10802a(vVar);
    }

    @Override // com.bumptech.glide.load.p245b.EngineResource.AbstractC2806a
    /* renamed from: a */
    public synchronized void mo10830a(Key gVar, EngineResource<?> pVar) {
        this.f13973i.m11069a(gVar);
        if (pVar.m10833b()) {
            this.f13968d.mo10970b(gVar, pVar);
        } else {
            this.f13970f.m10802a(pVar);
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.b.k$d */
    /* loaded from: classes.dex */
    public class C2800d {

        /* renamed from: b */
        private final EngineJob<?> f13988b;

        /* renamed from: c */
        private final ResourceCallback f13989c;

        C2800d(ResourceCallback iVar, EngineJob<?> lVar) {
            this.f13989c = iVar;
            this.f13988b = lVar;
        }

        /* renamed from: a */
        public void m10866a() {
            synchronized (Engine.this) {
                this.f13988b.m10853c(this.f13989c);
            }
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.b.k$c */
    /* loaded from: classes.dex */
    private static class C2799c implements DecodeJob.AbstractC2785d {

        /* renamed from: a */
        private final DiskCache.AbstractC2761a f13985a;

        /* renamed from: b */
        private volatile DiskCache f13986b;

        C2799c(DiskCache.AbstractC2761a aVar) {
            this.f13985a = aVar;
        }

        @Override // com.bumptech.glide.load.p245b.DecodeJob.AbstractC2785d
        /* renamed from: a */
        public DiskCache mo10867a() {
            if (this.f13986b == null) {
                synchronized (this) {
                    if (this.f13986b == null) {
                        this.f13986b = this.f13985a.mo10983a();
                    }
                    if (this.f13986b == null) {
                        this.f13986b = new DiskCacheAdapter();
                    }
                }
            }
            return this.f13986b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.b.k$a */
    /* loaded from: classes.dex */
    public static class C2795a {

        /* renamed from: a */
        final DecodeJob.AbstractC2785d f13974a;

        /* renamed from: b */
        final C0357k.AbstractC0358a<DecodeJob<?>> f13975b = FactoryPools.m11253a(150, new FactoryPools.AbstractC2716a<DecodeJob<?>>() { // from class: com.bumptech.glide.load.b.k.a.1
            /* renamed from: a */
            public DecodeJob<?> mo10805b() {
                return new DecodeJob<>(C2795a.this.f13974a, C2795a.this.f13975b);
            }
        });

        /* renamed from: c */
        private int f13976c;

        C2795a(DecodeJob.AbstractC2785d dVar) {
            this.f13974a = dVar;
        }

        /* renamed from: a */
        <R> DecodeJob<R> m10871a(GlideContext eVar, Object obj, EngineKey nVar, Key gVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority gVar2, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options jVar2, DecodeJob.AbstractC2782a<R> aVar) {
            DecodeJob hVar = (DecodeJob) C2725j.m11214a(this.f13975b.mo11247a());
            int i3 = this.f13976c;
            this.f13976c = i3 + 1;
            return hVar.m10919a(eVar, obj, nVar, gVar, i, i2, cls, cls2, gVar2, jVar, map, z, z2, z3, jVar2, aVar, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.b.k$b */
    /* loaded from: classes.dex */
    public static class C2797b {

        /* renamed from: a */
        final GlideExecutor f13978a;

        /* renamed from: b */
        final GlideExecutor f13979b;

        /* renamed from: c */
        final GlideExecutor f13980c;

        /* renamed from: d */
        final GlideExecutor f13981d;

        /* renamed from: e */
        final EngineJobListener f13982e;

        /* renamed from: f */
        final C0357k.AbstractC0358a<EngineJob<?>> f13983f = FactoryPools.m11253a(150, new FactoryPools.AbstractC2716a<EngineJob<?>>() { // from class: com.bumptech.glide.load.b.k.b.1
            /* renamed from: a */
            public EngineJob<?> mo10805b() {
                return new EngineJob<>(C2797b.this.f13978a, C2797b.this.f13979b, C2797b.this.f13980c, C2797b.this.f13981d, C2797b.this.f13982e, C2797b.this.f13983f);
            }
        });

        C2797b(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar) {
            this.f13978a = aVar;
            this.f13979b = aVar2;
            this.f13980c = aVar3;
            this.f13981d = aVar4;
            this.f13982e = mVar;
        }

        /* renamed from: a */
        <R> EngineJob<R> m10869a(Key gVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((EngineJob) C2725j.m11214a(this.f13983f.mo11247a())).m10858a(gVar, z, z2, z3, z4);
        }
    }
}
