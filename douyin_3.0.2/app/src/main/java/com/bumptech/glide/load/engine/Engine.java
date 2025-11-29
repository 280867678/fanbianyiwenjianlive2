package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.engine.p140b.DiskCacheAdapter;
import com.bumptech.glide.load.engine.p140b.MemoryCache;
import com.bumptech.glide.load.engine.p141c.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.p150a.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.load.engine.k */
/* loaded from: classes.dex */
public class Engine implements MemoryCache.AbstractC1867a, EngineJobListener, EngineResource.AbstractC1912a {

    /* renamed from: b */
    private static final int f11960b = 150;

    /* renamed from: d */
    private final Jobs f11962d;

    /* renamed from: e */
    private final EngineKeyFactory f11963e;

    /* renamed from: f */
    private final MemoryCache f11964f;

    /* renamed from: g */
    private final C1903b f11965g;

    /* renamed from: h */
    private final ResourceRecycler f11966h;

    /* renamed from: i */
    private final C1905c f11967i;

    /* renamed from: j */
    private final C1901a f11968j;

    /* renamed from: k */
    private final ActiveResources f11969k;

    /* renamed from: a */
    private static final String f11959a = "Engine";

    /* renamed from: c */
    private static final boolean f11961c = Log.isLoggable(f11959a, 2);

    public Engine(MemoryCache jVar, DiskCache.AbstractC1856a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, boolean z) {
        this(jVar, aVar, aVar2, aVar3, aVar4, aVar5, null, null, null, null, null, null, z);
    }

    @VisibleForTesting
    Engine(MemoryCache jVar, DiskCache.AbstractC1856a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, Jobs rVar, EngineKeyFactory oVar, ActiveResources aVar6, C1903b bVar, C1901a aVar7, ResourceRecycler xVar, boolean z) {
        this.f11964f = jVar;
        this.f11967i = new C1905c(aVar);
        ActiveResources aVar8 = aVar6 == null ? new ActiveResources(z) : aVar6;
        this.f11969k = aVar8;
        aVar8.m25124a(this);
        this.f11963e = oVar == null ? new EngineKeyFactory() : oVar;
        this.f11962d = rVar == null ? new Jobs() : rVar;
        this.f11965g = bVar == null ? new C1903b(aVar2, aVar3, aVar4, aVar5, this, this) : bVar;
        this.f11968j = aVar7 == null ? new C1901a(this.f11967i) : aVar7;
        this.f11966h = xVar == null ? new ResourceRecycler() : xVar;
        jVar.mo25008a(this);
    }

    /* renamed from: a */
    public <R> C1906d m24874a(GlideContext eVar, Object obj, Key cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options fVar, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback hVar, Executor executor) {
        long a = f11961c ? LogTime.m24208a() : 0L;
        EngineKey a2 = this.f11963e.m24826a(obj, cVar, i, i2, map, cls, cls2, fVar);
        synchronized (this) {
            EngineResource<?> a3 = m24871a(a2, z3, a);
            if (a3 == null) {
                return m24873a(eVar, obj, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, fVar, z3, z4, z5, z6, hVar, executor, a2, a);
            }
            hVar.mo24287a(a3, DataSource.MEMORY_CACHE);
            return null;
        }
    }

    /* renamed from: a */
    private <R> C1906d m24873a(GlideContext eVar, Object obj, Key cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options fVar, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback hVar, Executor executor, EngineKey nVar, long j) {
        EngineJob<?> a = this.f11962d.m24818a(nVar, z6);
        if (a != null) {
            a.m24849a(hVar, executor);
            if (f11961c) {
                m24869a("Added to existing load", j, nVar);
            }
            return new C1906d(hVar, a);
        }
        EngineJob<R> a2 = this.f11965g.m24861a(nVar, z3, z4, z5, z6);
        DecodeJob<R> a3 = this.f11968j.m24864a(eVar, obj, nVar, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, z6, fVar, a2);
        this.f11962d.m24819a((Key) nVar, (EngineJob<?>) a2);
        a2.m24849a(hVar, executor);
        a2.m24847b(a3);
        if (f11961c) {
            m24869a("Started new load", j, nVar);
        }
        return new C1906d(hVar, a2);
    }

    @Nullable
    /* renamed from: a */
    private EngineResource<?> m24871a(EngineKey nVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        EngineResource<?> a = m24872a(nVar);
        if (a != null) {
            if (f11961c) {
                m24869a("Loaded resource from active resources", j, nVar);
            }
            return a;
        }
        EngineResource<?> b = m24867b(nVar);
        if (b == null) {
            return null;
        }
        if (f11961c) {
            m24869a("Loaded resource from cache", j, nVar);
        }
        return b;
    }

    /* renamed from: a */
    private static void m24869a(String str, long j, Key cVar) {
        Log.v(f11959a, str + " in " + LogTime.m24207a(j) + "ms, key: " + cVar);
    }

    @Nullable
    /* renamed from: a */
    private EngineResource<?> m24872a(Key cVar) {
        EngineResource<?> b = this.f11969k.m25122b(cVar);
        if (b != null) {
            b.m24823g();
        }
        return b;
    }

    /* renamed from: b */
    private EngineResource<?> m24867b(Key cVar) {
        EngineResource<?> c = m24865c(cVar);
        if (c != null) {
            c.m24823g();
            this.f11969k.m25127a(cVar, c);
        }
        return c;
    }

    /* renamed from: c */
    private EngineResource<?> m24865c(Key cVar) {
        Resource<?> a = this.f11964f.mo25009a(cVar);
        if (a == null) {
            return null;
        }
        if (a instanceof EngineResource) {
            return (EngineResource) a;
        }
        return new EngineResource<>(a, true, true, cVar, this);
    }

    /* renamed from: a */
    public void m24870a(Resource<?> uVar) {
        if (uVar instanceof EngineResource) {
            ((EngineResource) uVar).m24822h();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /* renamed from: a */
    public synchronized void mo24827a(EngineJob<?> lVar, Key cVar, EngineResource<?> pVar) {
        if (pVar != null) {
            if (pVar.m24824b()) {
                this.f11969k.m25127a(cVar, pVar);
            }
        }
        this.f11962d.m24816b(cVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /* renamed from: a */
    public synchronized void mo24828a(EngineJob<?> lVar, Key cVar) {
        this.f11962d.m24816b(cVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.p140b.MemoryCache.AbstractC1867a
    /* renamed from: b */
    public void mo24866b(@NonNull Resource<?> uVar) {
        this.f11966h.m24805a(uVar, true);
    }

    @Override // com.bumptech.glide.load.engine.EngineResource.AbstractC1912a
    /* renamed from: a */
    public void mo24821a(Key cVar, EngineResource<?> pVar) {
        this.f11969k.m25128a(cVar);
        if (pVar.m24824b()) {
            this.f11964f.mo25006b(cVar, pVar);
        } else {
            this.f11966h.m24805a(pVar, false);
        }
    }

    /* renamed from: a */
    public void m24875a() {
        this.f11967i.mo24859a().mo25024a();
    }

    @VisibleForTesting
    /* renamed from: b */
    public void m24868b() {
        this.f11965g.m24862a();
        this.f11967i.m24858b();
        this.f11969k.m25123b();
    }

    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.engine.k$d */
    /* loaded from: classes.dex */
    public class C1906d {

        /* renamed from: b */
        private final EngineJob<?> f11985b;

        /* renamed from: c */
        private final ResourceCallback f11986c;

        C1906d(ResourceCallback hVar, EngineJob<?> lVar) {
            this.f11986c = hVar;
            this.f11985b = lVar;
        }

        /* renamed from: a */
        public void m24857a() {
            synchronized (Engine.this) {
                this.f11985b.m24844c(this.f11986c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.engine.k$c */
    /* loaded from: classes.dex */
    public static class C1905c implements DecodeJob.AbstractC1891d {

        /* renamed from: a */
        private final DiskCache.AbstractC1856a f11982a;

        /* renamed from: b */
        private volatile DiskCache f11983b;

        C1905c(DiskCache.AbstractC1856a aVar) {
            this.f11982a = aVar;
        }

        @VisibleForTesting
        /* renamed from: b */
        synchronized void m24858b() {
            if (this.f11983b != null) {
                this.f11983b.mo25024a();
            }
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC1891d
        /* renamed from: a */
        public DiskCache mo24859a() {
            if (this.f11983b == null) {
                synchronized (this) {
                    if (this.f11983b == null) {
                        this.f11983b = this.f11982a.mo25025a();
                    }
                    if (this.f11983b == null) {
                        this.f11983b = new DiskCacheAdapter();
                    }
                }
            }
            return this.f11983b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.k$a */
    /* loaded from: classes.dex */
    public static class C1901a {

        /* renamed from: a */
        final DecodeJob.AbstractC1891d f11970a;

        /* renamed from: b */
        final C0414h.AbstractC0415a<DecodeJob<?>> f11971b = FactoryPools.m24240b(Engine.f11960b, new FactoryPools.AbstractC1985a<DecodeJob<?>>() { // from class: com.bumptech.glide.load.engine.k.a.1
            /* renamed from: a */
            public DecodeJob<?> mo24237b() {
                return new DecodeJob<>(C1901a.this.f11970a, C1901a.this.f11971b);
            }
        });

        /* renamed from: c */
        private int f11972c;

        C1901a(DecodeJob.AbstractC1891d dVar) {
            this.f11970a = dVar;
        }

        /* renamed from: a */
        <R> DecodeJob<R> m24864a(GlideContext eVar, Object obj, EngineKey nVar, Key cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options fVar, DecodeJob.AbstractC1888a<R> aVar) {
            DecodeJob hVar = (DecodeJob) C1995k.m24189a(this.f11971b.mo24236a());
            int i3 = this.f11972c;
            this.f11972c = i3 + 1;
            return hVar.m24916a(eVar, obj, nVar, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, z3, fVar, aVar, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.k$b */
    /* loaded from: classes.dex */
    public static class C1903b {

        /* renamed from: a */
        final GlideExecutor f11974a;

        /* renamed from: b */
        final GlideExecutor f11975b;

        /* renamed from: c */
        final GlideExecutor f11976c;

        /* renamed from: d */
        final GlideExecutor f11977d;

        /* renamed from: e */
        final EngineJobListener f11978e;

        /* renamed from: f */
        final EngineResource.AbstractC1912a f11979f;

        /* renamed from: g */
        final C0414h.AbstractC0415a<EngineJob<?>> f11980g = FactoryPools.m24240b(Engine.f11960b, new FactoryPools.AbstractC1985a<EngineJob<?>>() { // from class: com.bumptech.glide.load.engine.k.b.1
            /* renamed from: a */
            public EngineJob<?> mo24237b() {
                return new EngineJob<>(C1903b.this.f11974a, C1903b.this.f11975b, C1903b.this.f11976c, C1903b.this.f11977d, C1903b.this.f11978e, C1903b.this.f11979f, C1903b.this.f11980g);
            }
        });

        C1903b(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, EngineResource.AbstractC1912a aVar5) {
            this.f11974a = aVar;
            this.f11975b = aVar2;
            this.f11976c = aVar3;
            this.f11977d = aVar4;
            this.f11978e = mVar;
            this.f11979f = aVar5;
        }

        @VisibleForTesting
        /* renamed from: a */
        void m24862a() {
            Executors.m24210a(this.f11974a);
            Executors.m24210a(this.f11975b);
            Executors.m24210a(this.f11976c);
            Executors.m24210a(this.f11977d);
        }

        /* renamed from: a */
        <R> EngineJob<R> m24861a(Key cVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((EngineJob) C1995k.m24189a(this.f11980g.mo24236a())).m24854a(cVar, z, z2, z3, z4);
        }
    }
}
