package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.engine.p147b.DiskCacheAdapter;
import com.bumptech.glide.load.engine.p147b.MemoryCache;
import com.bumptech.glide.load.engine.p148c.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.p157a.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.load.engine.k */
/* loaded from: classes.dex */
public class Engine implements MemoryCache.AbstractC2152a, EngineJobListener, EngineResource.AbstractC2197a {

    /* renamed from: b */
    private static final int f13704b = 150;

    /* renamed from: d */
    private final Jobs f13706d;

    /* renamed from: e */
    private final EngineKeyFactory f13707e;

    /* renamed from: f */
    private final MemoryCache f13708f;

    /* renamed from: g */
    private final C2188b f13709g;

    /* renamed from: h */
    private final ResourceRecycler f13710h;

    /* renamed from: i */
    private final C2190c f13711i;

    /* renamed from: j */
    private final C2186a f13712j;

    /* renamed from: k */
    private final ActiveResources f13713k;

    /* renamed from: a */
    private static final String f13703a = "Engine";

    /* renamed from: c */
    private static final boolean f13705c = Log.isLoggable(f13703a, 2);

    public Engine(MemoryCache jVar, DiskCache.AbstractC2141a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, boolean z) {
        this(jVar, aVar, aVar2, aVar3, aVar4, aVar5, null, null, null, null, null, null, z);
    }

    @VisibleForTesting
    Engine(MemoryCache jVar, DiskCache.AbstractC2141a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, Jobs rVar, EngineKeyFactory oVar, ActiveResources aVar6, C2188b bVar, C2186a aVar7, ResourceRecycler xVar, boolean z) {
        this.f13708f = jVar;
        this.f13711i = new C2190c(aVar);
        ActiveResources aVar8 = aVar6 == null ? new ActiveResources(z) : aVar6;
        this.f13713k = aVar8;
        aVar8.m28257a(this);
        this.f13707e = oVar == null ? new EngineKeyFactory() : oVar;
        this.f13706d = rVar == null ? new Jobs() : rVar;
        this.f13709g = bVar == null ? new C2188b(aVar2, aVar3, aVar4, aVar5, this, this) : bVar;
        this.f13712j = aVar7 == null ? new C2186a(this.f13711i) : aVar7;
        this.f13710h = xVar == null ? new ResourceRecycler() : xVar;
        jVar.mo28141a(this);
    }

    /* renamed from: a */
    public <R> C2191d m28007a(GlideContext eVar, Object obj, AbstractC2119c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options fVar, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback hVar, Executor executor) {
        long a = f13705c ? LogTime.m27341a() : 0L;
        EngineKey a2 = this.f13707e.m27959a(obj, cVar, i, i2, map, cls, cls2, fVar);
        synchronized (this) {
            EngineResource<?> a3 = m28004a(a2, z3, a);
            if (a3 == null) {
                return m28006a(eVar, obj, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, fVar, z3, z4, z5, z6, hVar, executor, a2, a);
            }
            hVar.mo27420a(a3, DataSource.MEMORY_CACHE);
            return null;
        }
    }

    /* renamed from: a */
    private <R> C2191d m28006a(GlideContext eVar, Object obj, AbstractC2119c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options fVar, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback hVar, Executor executor, EngineKey nVar, long j) {
        EngineJob<?> a = this.f13706d.m27951a(nVar, z6);
        if (a != null) {
            a.m27982a(hVar, executor);
            if (f13705c) {
                m28002a("Added to existing load", j, nVar);
            }
            return new C2191d(hVar, a);
        }
        EngineJob<R> a2 = this.f13709g.m27994a(nVar, z3, z4, z5, z6);
        DecodeJob<R> a3 = this.f13712j.m27997a(eVar, obj, nVar, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, z6, fVar, a2);
        this.f13706d.m27952a((AbstractC2119c) nVar, (EngineJob<?>) a2);
        a2.m27982a(hVar, executor);
        a2.m27980b(a3);
        if (f13705c) {
            m28002a("Started new load", j, nVar);
        }
        return new C2191d(hVar, a2);
    }

    @Nullable
    /* renamed from: a */
    private EngineResource<?> m28004a(EngineKey nVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        EngineResource<?> a = m28005a(nVar);
        if (a != null) {
            if (f13705c) {
                m28002a("Loaded resource from active resources", j, nVar);
            }
            return a;
        }
        EngineResource<?> b = m28000b(nVar);
        if (b == null) {
            return null;
        }
        if (f13705c) {
            m28002a("Loaded resource from cache", j, nVar);
        }
        return b;
    }

    /* renamed from: a */
    private static void m28002a(String str, long j, AbstractC2119c cVar) {
        Log.v(f13703a, str + " in " + LogTime.m27340a(j) + "ms, key: " + cVar);
    }

    @Nullable
    /* renamed from: a */
    private EngineResource<?> m28005a(AbstractC2119c cVar) {
        EngineResource<?> b = this.f13713k.m28255b(cVar);
        if (b != null) {
            b.m27956g();
        }
        return b;
    }

    /* renamed from: b */
    private EngineResource<?> m28000b(AbstractC2119c cVar) {
        EngineResource<?> c = m27998c(cVar);
        if (c != null) {
            c.m27956g();
            this.f13713k.m28260a(cVar, c);
        }
        return c;
    }

    /* renamed from: c */
    private EngineResource<?> m27998c(AbstractC2119c cVar) {
        Resource<?> a = this.f13708f.mo28142a(cVar);
        if (a == null) {
            return null;
        }
        if (a instanceof EngineResource) {
            return (EngineResource) a;
        }
        return new EngineResource<>(a, true, true, cVar, this);
    }

    /* renamed from: a */
    public void m28003a(Resource<?> uVar) {
        if (uVar instanceof EngineResource) {
            ((EngineResource) uVar).m27955h();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /* renamed from: a */
    public synchronized void mo27960a(EngineJob<?> lVar, AbstractC2119c cVar, EngineResource<?> pVar) {
        if (pVar != null) {
            if (pVar.m27957b()) {
                this.f13713k.m28260a(cVar, pVar);
            }
        }
        this.f13706d.m27949b(cVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /* renamed from: a */
    public synchronized void mo27961a(EngineJob<?> lVar, AbstractC2119c cVar) {
        this.f13706d.m27949b(cVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.p147b.MemoryCache.AbstractC2152a
    /* renamed from: b */
    public void mo27999b(@NonNull Resource<?> uVar) {
        this.f13710h.m27938a(uVar, true);
    }

    @Override // com.bumptech.glide.load.engine.EngineResource.AbstractC2197a
    /* renamed from: a */
    public void mo27954a(AbstractC2119c cVar, EngineResource<?> pVar) {
        this.f13713k.m28261a(cVar);
        if (pVar.m27957b()) {
            this.f13708f.mo28139b(cVar, pVar);
        } else {
            this.f13710h.m27938a(pVar, false);
        }
    }

    /* renamed from: a */
    public void m28008a() {
        this.f13711i.mo27992a().mo28157a();
    }

    @VisibleForTesting
    /* renamed from: b */
    public void m28001b() {
        this.f13709g.m27995a();
        this.f13711i.m27991b();
        this.f13713k.m28256b();
    }

    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.engine.k$d */
    /* loaded from: classes.dex */
    public class C2191d {

        /* renamed from: b */
        private final EngineJob<?> f13729b;

        /* renamed from: c */
        private final ResourceCallback f13730c;

        C2191d(ResourceCallback hVar, EngineJob<?> lVar) {
            this.f13730c = hVar;
            this.f13729b = lVar;
        }

        /* renamed from: a */
        public void m27990a() {
            synchronized (Engine.this) {
                this.f13729b.m27977c(this.f13730c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Engine.java */
    /* renamed from: com.bumptech.glide.load.engine.k$c */
    /* loaded from: classes.dex */
    public static class C2190c implements DecodeJob.AbstractC2176d {

        /* renamed from: a */
        private final DiskCache.AbstractC2141a f13726a;

        /* renamed from: b */
        private volatile DiskCache f13727b;

        C2190c(DiskCache.AbstractC2141a aVar) {
            this.f13726a = aVar;
        }

        @VisibleForTesting
        /* renamed from: b */
        synchronized void m27991b() {
            if (this.f13727b != null) {
                this.f13727b.mo28157a();
            }
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC2176d
        /* renamed from: a */
        public DiskCache mo27992a() {
            if (this.f13727b == null) {
                synchronized (this) {
                    if (this.f13727b == null) {
                        this.f13727b = this.f13726a.mo28158a();
                    }
                    if (this.f13727b == null) {
                        this.f13727b = new DiskCacheAdapter();
                    }
                }
            }
            return this.f13727b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.k$a */
    /* loaded from: classes.dex */
    public static class C2186a {

        /* renamed from: a */
        final DecodeJob.AbstractC2176d f13714a;

        /* renamed from: b */
        final C0534h.AbstractC0535a<DecodeJob<?>> f13715b = FactoryPools.m27373b(Engine.f13704b, new FactoryPools.AbstractC2270a<DecodeJob<?>>() { // from class: com.bumptech.glide.load.engine.k.a.1
            /* renamed from: a */
            public DecodeJob<?> mo27370b() {
                return new DecodeJob<>(C2186a.this.f13714a, C2186a.this.f13715b);
            }
        });

        /* renamed from: c */
        private int f13716c;

        C2186a(DecodeJob.AbstractC2176d dVar) {
            this.f13714a = dVar;
        }

        /* renamed from: a */
        <R> DecodeJob<R> m27997a(GlideContext eVar, Object obj, EngineKey nVar, AbstractC2119c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy jVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options fVar, DecodeJob.AbstractC2173a<R> aVar) {
            DecodeJob hVar = (DecodeJob) C2280k.m27322a(this.f13715b.mo27369a());
            int i3 = this.f13716c;
            this.f13716c = i3 + 1;
            return hVar.m28049a(eVar, obj, nVar, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, z3, fVar, aVar, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.k$b */
    /* loaded from: classes.dex */
    public static class C2188b {

        /* renamed from: a */
        final GlideExecutor f13718a;

        /* renamed from: b */
        final GlideExecutor f13719b;

        /* renamed from: c */
        final GlideExecutor f13720c;

        /* renamed from: d */
        final GlideExecutor f13721d;

        /* renamed from: e */
        final EngineJobListener f13722e;

        /* renamed from: f */
        final EngineResource.AbstractC2197a f13723f;

        /* renamed from: g */
        final C0534h.AbstractC0535a<EngineJob<?>> f13724g = FactoryPools.m27373b(Engine.f13704b, new FactoryPools.AbstractC2270a<EngineJob<?>>() { // from class: com.bumptech.glide.load.engine.k.b.1
            /* renamed from: a */
            public EngineJob<?> mo27370b() {
                return new EngineJob<>(C2188b.this.f13718a, C2188b.this.f13719b, C2188b.this.f13720c, C2188b.this.f13721d, C2188b.this.f13722e, C2188b.this.f13723f, C2188b.this.f13724g);
            }
        });

        C2188b(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, EngineResource.AbstractC2197a aVar5) {
            this.f13718a = aVar;
            this.f13719b = aVar2;
            this.f13720c = aVar3;
            this.f13721d = aVar4;
            this.f13722e = mVar;
            this.f13723f = aVar5;
        }

        @VisibleForTesting
        /* renamed from: a */
        void m27995a() {
            Executors.m27343a(this.f13718a);
            Executors.m27343a(this.f13719b);
            Executors.m27343a(this.f13720c);
            Executors.m27343a(this.f13721d);
        }

        /* renamed from: a */
        <R> EngineJob<R> m27994a(AbstractC2119c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((EngineJob) C2280k.m27322a(this.f13724g.mo27369a())).m27987a(cVar, z, z2, z3, z4);
        }
    }
}
