package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.DiskCacheAdapter;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class Engine implements EngineJobListener, MemoryCache.ResourceRemovedListener, EngineResource.ResourceListener {

    /* renamed from: a */
    public static final boolean f11564a = Log.isLoggable("Engine", 2);

    /* renamed from: b */
    public final Jobs f11565b;

    /* renamed from: c */
    public final EngineKeyFactory f11566c;

    /* renamed from: d */
    public final MemoryCache f11567d;

    /* renamed from: e */
    public final EngineJobFactory f11568e;

    /* renamed from: f */
    public final ResourceRecycler f11569f;

    /* renamed from: g */
    public final LazyDiskCacheProvider f11570g;

    /* renamed from: h */
    public final DecodeJobFactory f11571h;

    /* renamed from: i */
    public final ActiveResources f11572i;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class DecodeJobFactory {

        /* renamed from: a */
        public final DecodeJob.DiskCacheProvider f11573a;

        /* renamed from: b */
        public final Pools.Pool<DecodeJob<?>> f11574b = FactoryPools.m32045a(150, new FactoryPools.Factory<DecodeJob<?>>() { // from class: com.bumptech.glide.load.engine.Engine.DecodeJobFactory.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            /* renamed from: a */
            public DecodeJob<?> mo32040a() {
                DecodeJobFactory decodeJobFactory = DecodeJobFactory.this;
                return new DecodeJob<>(decodeJobFactory.f11573a, decodeJobFactory.f11574b);
            }
        });

        /* renamed from: c */
        public int f11575c;

        public DecodeJobFactory(DecodeJob.DiskCacheProvider diskCacheProvider) {
            this.f11573a = diskCacheProvider;
        }

        /* renamed from: a */
        public <R> DecodeJob<R> m32888a(GlideContext glideContext, Object obj, EngineKey engineKey, Key key, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, boolean z3, Options options, DecodeJob.Callback<R> callback) {
            DecodeJob<?> a = this.f11574b.mo32039a();
            Preconditions.m32081a(a);
            DecodeJob<?> decodeJob = a;
            int i3 = this.f11575c;
            this.f11575c = i3 + 1;
            return (DecodeJob<R>) decodeJob.m32937a(glideContext, obj, engineKey, key, i, i2, cls, cls2, priority, diskCacheStrategy, map, z, z2, z3, options, callback, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class EngineJobFactory {

        /* renamed from: a */
        public final GlideExecutor f11576a;

        /* renamed from: b */
        public final GlideExecutor f11577b;

        /* renamed from: c */
        public final GlideExecutor f11578c;

        /* renamed from: d */
        public final GlideExecutor f11579d;

        /* renamed from: e */
        public final EngineJobListener f11580e;

        /* renamed from: f */
        public final EngineResource.ResourceListener f11581f;

        /* renamed from: g */
        public final Pools.Pool<EngineJob<?>> f11582g = FactoryPools.m32045a(150, new FactoryPools.Factory<EngineJob<?>>() { // from class: com.bumptech.glide.load.engine.Engine.EngineJobFactory.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            /* renamed from: a */
            public EngineJob<?> mo32040a() {
                EngineJobFactory engineJobFactory = EngineJobFactory.this;
                return new EngineJob<>(engineJobFactory.f11576a, engineJobFactory.f11577b, engineJobFactory.f11578c, engineJobFactory.f11579d, engineJobFactory.f11580e, engineJobFactory.f11581f, engineJobFactory.f11582g);
            }
        });

        public EngineJobFactory(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener) {
            this.f11576a = glideExecutor;
            this.f11577b = glideExecutor2;
            this.f11578c = glideExecutor3;
            this.f11579d = glideExecutor4;
            this.f11580e = engineJobListener;
            this.f11581f = resourceListener;
        }

        /* renamed from: a */
        public <R> EngineJob<R> m32887a(Key key, boolean z, boolean z2, boolean z3, boolean z4) {
            EngineJob<?> a = this.f11582g.mo32039a();
            Preconditions.m32081a(a);
            return (EngineJob<R>) a.m32882a(key, z, z2, z3, z4);
        }
    }

    /* loaded from: classes.dex */
    private static class LazyDiskCacheProvider implements DecodeJob.DiskCacheProvider {

        /* renamed from: a */
        public final DiskCache.Factory f11583a;

        /* renamed from: b */
        public volatile DiskCache f11584b;

        public LazyDiskCacheProvider(DiskCache.Factory factory) {
            this.f11583a = factory;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.DiskCacheProvider
        /* renamed from: a */
        public DiskCache mo32886a() {
            if (this.f11584b == null) {
                synchronized (this) {
                    if (this.f11584b == null) {
                        this.f11584b = this.f11583a.build();
                    }
                    if (this.f11584b == null) {
                        this.f11584b = new DiskCacheAdapter();
                    }
                }
            }
            return this.f11584b;
        }
    }

    /* loaded from: classes.dex */
    public class LoadStatus {

        /* renamed from: a */
        public final EngineJob<?> f11585a;

        /* renamed from: b */
        public final ResourceCallback f11586b;

        public LoadStatus(ResourceCallback resourceCallback, EngineJob<?> engineJob) {
            this.f11586b = resourceCallback;
            this.f11585a = engineJob;
        }

        /* renamed from: a */
        public void m32885a() {
            synchronized (Engine.this) {
                this.f11585a.m32873c(this.f11586b);
            }
        }
    }

    public Engine(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, boolean z) {
        this(memoryCache, factory, glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, null, null, null, null, null, null, z);
    }

    /* renamed from: a */
    public <R> LoadStatus m32896a(GlideContext glideContext, Object obj, Key key, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options options, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback resourceCallback, Executor executor) {
        long a = f11564a ? LogTime.m32096a() : 0L;
        EngineKey a2 = this.f11566c.m32858a(obj, key, i, i2, map, cls, cls2, options);
        synchronized (this) {
            EngineResource<?> a3 = m32893a(a2, z3, a);
            if (a3 == null) {
                return m32895a(glideContext, obj, key, i, i2, cls, cls2, priority, diskCacheStrategy, map, z, z2, options, z3, z4, z5, z6, resourceCallback, executor, a2, a);
            }
            resourceCallback.mo32216a(a3, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public final EngineResource<?> m32891b(Key key) {
        EngineResource<?> b = this.f11572i.m32966b(key);
        if (b != null) {
            b.m32857c();
        }
        return b;
    }

    /* renamed from: c */
    public final EngineResource<?> m32889c(Key key) {
        EngineResource<?> a = m32894a(key);
        if (a != null) {
            a.m32857c();
            this.f11572i.m32969a(key, a);
        }
        return a;
    }

    @VisibleForTesting
    public Engine(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, Jobs jobs, EngineKeyFactory engineKeyFactory, ActiveResources activeResources, EngineJobFactory engineJobFactory, DecodeJobFactory decodeJobFactory, ResourceRecycler resourceRecycler, boolean z) {
        this.f11567d = memoryCache;
        this.f11570g = new LazyDiskCacheProvider(factory);
        ActiveResources activeResources2 = activeResources == null ? new ActiveResources(z) : activeResources;
        this.f11572i = activeResources2;
        activeResources2.m32967a(this);
        this.f11566c = engineKeyFactory == null ? new EngineKeyFactory() : engineKeyFactory;
        this.f11565b = jobs == null ? new Jobs() : jobs;
        this.f11568e = engineJobFactory == null ? new EngineJobFactory(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, this, this) : engineJobFactory;
        this.f11571h = decodeJobFactory == null ? new DecodeJobFactory(this.f11570g) : decodeJobFactory;
        this.f11569f = resourceRecycler == null ? new ResourceRecycler() : resourceRecycler;
        memoryCache.mo32728a(this);
    }

    /* renamed from: b */
    public void m32890b(Resource<?> resource) {
        if (resource instanceof EngineResource) {
            ((EngineResource) resource).m32854f();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    /* renamed from: a */
    public final <R> LoadStatus m32895a(GlideContext glideContext, Object obj, Key key, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, Options options, boolean z3, boolean z4, boolean z5, boolean z6, ResourceCallback resourceCallback, Executor executor, EngineKey engineKey, long j) {
        EngineJob<?> a = this.f11565b.m32839a(engineKey, z6);
        if (a != null) {
            a.m32877a(resourceCallback, executor);
            if (f11564a) {
                m32892a("Added to existing load", j, engineKey);
            }
            return new LoadStatus(resourceCallback, a);
        }
        EngineJob<R> a2 = this.f11568e.m32887a(engineKey, z3, z4, z5, z6);
        DecodeJob<R> a3 = this.f11571h.m32888a(glideContext, obj, engineKey, key, i, i2, cls, cls2, priority, diskCacheStrategy, map, z, z2, z6, options, a2);
        this.f11565b.m32840a((Key) engineKey, (EngineJob<?>) a2);
        a2.m32877a(resourceCallback, executor);
        a2.m32875b(a3);
        if (f11564a) {
            m32892a("Started new load", j, engineKey);
        }
        return new LoadStatus(resourceCallback, a2);
    }

    @Nullable
    /* renamed from: a */
    public final EngineResource<?> m32893a(EngineKey engineKey, boolean z, long j) {
        if (!z) {
            return null;
        }
        EngineResource<?> b = m32891b(engineKey);
        if (b != null) {
            if (f11564a) {
                m32892a("Loaded resource from active resources", j, engineKey);
            }
            return b;
        }
        EngineResource<?> c = m32889c(engineKey);
        if (c == null) {
            return null;
        }
        if (f11564a) {
            m32892a("Loaded resource from cache", j, engineKey);
        }
        return c;
    }

    /* renamed from: a */
    public static void m32892a(String str, long j, Key key) {
        Log.v("Engine", str + " in " + LogTime.m32095a(j) + "ms, key: " + key);
    }

    /* renamed from: a */
    public final EngineResource<?> m32894a(Key key) {
        Resource<?> a = this.f11567d.mo32730a(key);
        if (a == null) {
            return null;
        }
        if (a instanceof EngineResource) {
            return (EngineResource) a;
        }
        return new EngineResource<>(a, true, true, key, this);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /* renamed from: a */
    public synchronized void mo32859a(EngineJob<?> engineJob, Key key, EngineResource<?> engineResource) {
        if (engineResource != null) {
            if (engineResource.m32855e()) {
                this.f11572i.m32969a(key, engineResource);
            }
        }
        this.f11565b.m32837b(key, engineJob);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    /* renamed from: a */
    public synchronized void mo32860a(EngineJob<?> engineJob, Key key) {
        this.f11565b.m32837b(key, engineJob);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache.ResourceRemovedListener
    /* renamed from: a */
    public void mo32732a(@NonNull Resource<?> resource) {
        this.f11569f.m32828a(resource, true);
    }

    @Override // com.bumptech.glide.load.engine.EngineResource.ResourceListener
    /* renamed from: a */
    public void mo32853a(Key key, EngineResource<?> engineResource) {
        this.f11572i.m32970a(key);
        if (engineResource.m32855e()) {
            this.f11567d.mo32729a(key, engineResource);
        } else {
            this.f11569f.m32828a(engineResource, false);
        }
    }
}
