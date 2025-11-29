package tencent.p305j2;

import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import tencent.p085c2.GlideContext;
import tencent.p085c2.Priority;
import tencent.p118d3.LogTime;
import tencent.p118d3.LruCache;
import tencent.p150e3.FactoryPools;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p212g2.Transformation;
import tencent.p305j2.ActiveResources;
import tencent.p305j2.DecodeJob;
import tencent.p305j2.EngineResource;
import tencent.p367l2.DiskCache;
import tencent.p367l2.DiskCacheAdapter;
import tencent.p367l2.DiskLruCacheFactory;
import tencent.p367l2.DiskLruCacheWrapper;
import tencent.p367l2.InternalCacheDiskCacheFactory;
import tencent.p367l2.LruResourceCache;
import tencent.p367l2.MemoryCache;
import tencent.p398m2.GlideExecutor;
import tencent.p427n0.Pools;
import tencent.p583s1.outline;
import tencent.p801z2.ResourceCallback;
import tencent.p801z2.SingleRequest;

/* renamed from: tencent.j2.l */
/* loaded from: classes.dex */
public class Engine implements EngineJobListener, MemoryCache.AbstractC3026a, EngineResource.AbstractC2562a {

    /* renamed from: i */
    public static final boolean f11259i = Log.isLoggable("Engine", 2);

    /* renamed from: a */
    public final Jobs f11260a;

    /* renamed from: b */
    public final EngineKeyFactory f11261b;

    /* renamed from: c */
    public final MemoryCache f11262c;

    /* renamed from: d */
    public final C2553b f11263d;

    /* renamed from: e */
    public final ResourceRecycler f11264e;

    /* renamed from: f */
    public final C2555c f11265f;

    /* renamed from: g */
    public final C2551a f11266g;

    /* renamed from: h */
    public final ActiveResources f11267h;

    /* compiled from: Engine.java */
    /* renamed from: tencent.j2.l$a */
    /* loaded from: classes.dex */
    public static class C2551a {

        /* renamed from: a */
        public final DecodeJob.AbstractC2542d f11268a;

        /* renamed from: b */
        public final Pools<DecodeJob<?>> f11269b = FactoryPools.m8952a(150, new C2552a());

        /* renamed from: c */
        public int f11270c;

        /* compiled from: Engine.java */
        /* renamed from: tencent.j2.l$a$a */
        /* loaded from: classes.dex */
        public class C2552a implements FactoryPools.AbstractC1689b<DecodeJob<?>> {
            public C2552a() {
            }

            @Override // tencent.p150e3.FactoryPools.AbstractC1689b
            /* renamed from: a */
            public DecodeJob<?> mo7249a() {
                C2551a aVar = C2551a.this;
                return new DecodeJob<>(aVar.f11268a, aVar.f11269b);
            }
        }

        public C2551a(DecodeJob.AbstractC2542d dVar) {
            this.f11268a = dVar;
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: tencent.j2.l$b */
    /* loaded from: classes.dex */
    public static class C2553b {

        /* renamed from: a */
        public final GlideExecutor f11271a;

        /* renamed from: b */
        public final GlideExecutor f11272b;

        /* renamed from: c */
        public final GlideExecutor f11273c;

        /* renamed from: d */
        public final GlideExecutor f11274d;

        /* renamed from: e */
        public final EngineJobListener f11275e;

        /* renamed from: f */
        public final EngineResource.AbstractC2562a f11276f;

        /* renamed from: g */
        public final Pools<EngineJob<?>> f11277g = FactoryPools.m8952a(150, new C2554a());

        /* compiled from: Engine.java */
        /* renamed from: tencent.j2.l$b$a */
        /* loaded from: classes.dex */
        public class C2554a implements FactoryPools.AbstractC1689b<EngineJob<?>> {
            public C2554a() {
            }

            @Override // tencent.p150e3.FactoryPools.AbstractC1689b
            /* renamed from: a */
            public EngineJob<?> mo7249a() {
                C2553b bVar = C2553b.this;
                return new EngineJob<>(bVar.f11271a, bVar.f11272b, bVar.f11273c, bVar.f11274d, bVar.f11275e, bVar.f11276f, bVar.f11277g);
            }
        }

        public C2553b(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener nVar, EngineResource.AbstractC2562a aVar5) {
            this.f11271a = aVar;
            this.f11272b = aVar2;
            this.f11273c = aVar3;
            this.f11274d = aVar4;
            this.f11275e = nVar;
            this.f11276f = aVar5;
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: tencent.j2.l$c */
    /* loaded from: classes.dex */
    public static class C2555c implements DecodeJob.AbstractC2542d {

        /* renamed from: a */
        public final DiskCache.AbstractC3020a f11278a;

        /* renamed from: b */
        public volatile DiskCache f11279b;

        public C2555c(DiskCache.AbstractC3020a aVar) {
            this.f11278a = aVar;
        }

        /* renamed from: a */
        public DiskCache m7915a() {
            if (this.f11279b == null) {
                synchronized (this) {
                    if (this.f11279b == null) {
                        DiskLruCacheFactory dVar = (DiskLruCacheFactory) this.f11278a;
                        InternalCacheDiskCacheFactory fVar = (InternalCacheDiskCacheFactory) dVar.f13054b;
                        File cacheDir = fVar.f13060a.getCacheDir();
                        DiskLruCacheWrapper eVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (fVar.f13061b != null) {
                            cacheDir = new File(cacheDir, fVar.f13061b);
                        }
                        if (cacheDir != null && (cacheDir.isDirectory() || cacheDir.mkdirs())) {
                            eVar = new DiskLruCacheWrapper(cacheDir, dVar.f13053a);
                        }
                        this.f11279b = eVar;
                    }
                    if (this.f11279b == null) {
                        this.f11279b = new DiskCacheAdapter();
                    }
                }
            }
            return this.f11279b;
        }
    }

    /* compiled from: Engine.java */
    /* renamed from: tencent.j2.l$d */
    /* loaded from: classes.dex */
    public class C2556d {

        /* renamed from: a */
        public final EngineJob<?> f11280a;

        /* renamed from: b */
        public final ResourceCallback f11281b;

        public C2556d(ResourceCallback gVar, EngineJob<?> mVar) {
            this.f11281b = gVar;
            this.f11280a = mVar;
        }
    }

    public Engine(MemoryCache iVar, DiskCache.AbstractC3020a aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, GlideExecutor aVar5, boolean z) {
        this.f11262c = iVar;
        C2555c cVar = new C2555c(aVar);
        this.f11265f = cVar;
        ActiveResources aVar6 = new ActiveResources(z);
        this.f11267h = aVar6;
        synchronized (this) {
            synchronized (aVar6) {
                aVar6.f11155d = this;
            }
        }
        this.f11261b = new EngineKeyFactory();
        this.f11260a = new Jobs();
        this.f11263d = new C2553b(aVar2, aVar3, aVar4, aVar5, this, this);
        this.f11266g = new C2551a(cVar);
        this.f11264e = new ResourceRecycler();
        ((LruResourceCache) iVar).f13062d = this;
    }

    /* renamed from: d */
    public static void m7919d(String str, long j, Key mVar) {
        StringBuilder V = outline.m3644V(str, " in ");
        V.append(LogTime.m9262a(j));
        V.append("ms, key: ");
        V.append(mVar);
        Log.v("Engine", V.toString());
    }

    @Override // tencent.p305j2.EngineResource.AbstractC2562a
    /* renamed from: a */
    public void mo7904a(Key mVar, EngineResource<?> qVar) {
        ActiveResources aVar = this.f11267h;
        synchronized (aVar) {
            ActiveResources.C2535b remove = aVar.f11153b.remove(mVar);
            if (remove != null) {
                remove.f11159c = null;
                remove.clear();
            }
        }
        if (qVar.f11322a) {
            ((LruResourceCache) this.f11262c).m9260d(mVar, qVar);
        } else {
            this.f11264e.m7889a(qVar, false);
        }
    }

    /* renamed from: b */
    public <R> C2556d m7921b(GlideContext eVar, Object obj, Key mVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority gVar, DiskCacheStrategy kVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options oVar, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback gVar2, Executor executor) {
        long j;
        if (f11259i) {
            int i3 = LogTime.f7202b;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        long j2 = j;
        Objects.requireNonNull(this.f11261b);
        EngineKey oVar2 = new EngineKey(obj, mVar, i, i2, map, cls, cls2, oVar);
        synchronized (this) {
            EngineResource<?> c = m7920c(oVar2, z3, j2);
            if (c == null) {
                return m7916g(eVar, obj, mVar, i, i2, cls, cls2, gVar, kVar, map, z, z2, oVar, z3, z4, z5, z6, gVar2, executor, oVar2, j2);
            }
            ((SingleRequest) gVar2).m397o(c, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final EngineResource<?> m7920c(EngineKey oVar, boolean z, long j) {
        EngineResource<?> qVar;
        Resource wVar;
        EngineResource<?> qVar2;
        if (!z) {
            return null;
        }
        ActiveResources aVar = this.f11267h;
        synchronized (aVar) {
            ActiveResources.C2535b bVar = aVar.f11153b.get(oVar);
            if (bVar == null) {
                qVar = null;
            } else {
                qVar = bVar.get();
                if (qVar == null) {
                    aVar.m7950b(bVar);
                }
            }
        }
        if (qVar != null) {
            qVar.m7906a();
        }
        if (qVar != null) {
            if (f11259i) {
                m7919d("Loaded resource from active resources", j, oVar);
            }
            return qVar;
        }
        LruResourceCache hVar = (LruResourceCache) this.f11262c;
        synchronized (hVar) {
            LruCache.C1478a aVar2 = (LruCache.C1478a) hVar.f7203a.remove(oVar);
            if (aVar2 == null) {
                wVar = null;
            } else {
                hVar.f7205c -= aVar2.f7207b;
                wVar = aVar2.f7206a;
            }
        }
        Resource wVar2 = wVar;
        if (wVar2 == null) {
            qVar2 = null;
        } else if (wVar2 instanceof EngineResource) {
            qVar2 = (EngineResource) wVar2;
        } else {
            qVar2 = new EngineResource<>(wVar2, true, true, oVar, this);
        }
        if (qVar2 != null) {
            qVar2.m7906a();
            this.f11267h.m7951a(oVar, qVar2);
        }
        if (qVar2 == null) {
            return null;
        }
        if (f11259i) {
            m7919d("Loaded resource from cache", j, oVar);
        }
        return qVar2;
    }

    /* renamed from: e */
    public synchronized void m7918e(EngineJob<?> mVar, Key mVar2, EngineResource<?> qVar) {
        if (qVar != null) {
            if (qVar.f11322a) {
                this.f11267h.m7951a(mVar2, qVar);
            }
        }
        Jobs tVar = this.f11260a;
        Objects.requireNonNull(tVar);
        Map<Key, EngineJob<?>> a = tVar.m7894a(mVar.f11298p);
        if (mVar.equals(a.get(mVar2))) {
            a.remove(mVar2);
        }
    }

    /* renamed from: f */
    public void m7917f(Resource<?> wVar) {
        if (wVar instanceof EngineResource) {
            ((EngineResource) wVar).m7905d();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9 A[Catch: all -> 0x0113, TryCatch #0 {, blocks: (B:19:0x00d3, B:21:0x00df, B:27:0x00e9, B:28:0x00ec, B:30:0x00f0, B:31:0x00f3, B:33:0x00f7, B:34:0x00fa, B:35:0x00fc), top: B:46:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ec A[Catch: all -> 0x0113, TryCatch #0 {, blocks: (B:19:0x00d3, B:21:0x00df, B:27:0x00e9, B:28:0x00ec, B:30:0x00f0, B:31:0x00f3, B:33:0x00f7, B:34:0x00fa, B:35:0x00fc), top: B:46:0x00d3 }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <R> tencent.p305j2.Engine.C2556d m7916g(tencent.p085c2.GlideContext r17, java.lang.Object r18, tencent.p212g2.Key r19, int r20, int r21, java.lang.Class<?> r22, java.lang.Class<R> r23, tencent.p085c2.Priority r24, tencent.p305j2.DiskCacheStrategy r25, java.util.Map<java.lang.Class<?>, tencent.p212g2.Transformation<?>> r26, boolean r27, boolean r28, tencent.p212g2.Options r29, boolean r30, boolean r31, boolean r32, boolean r33, tencent.p801z2.ResourceCallback r34, java.util.concurrent.Executor r35, tencent.p305j2.EngineKey r36, long r37) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p305j2.Engine.m7916g(tencent.c2.e, java.lang.Object, tencent.g2.m, int, int, java.lang.Class, java.lang.Class, tencent.c2.g, tencent.j2.k, java.util.Map, boolean, boolean, tencent.g2.o, boolean, boolean, boolean, boolean, tencent.z2.g, java.util.concurrent.Executor, tencent.j2.o, long):tencent.j2.l$d");
    }
}
