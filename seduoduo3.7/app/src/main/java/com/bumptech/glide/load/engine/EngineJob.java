package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {

    /* renamed from: a */
    public static final EngineResourceFactory f11587a = new EngineResourceFactory();

    /* renamed from: b */
    public final ResourceCallbacksAndExecutors f11588b;

    /* renamed from: c */
    public final StateVerifier f11589c;

    /* renamed from: d */
    public final EngineResource.ResourceListener f11590d;

    /* renamed from: e */
    public final Pools.Pool<EngineJob<?>> f11591e;

    /* renamed from: f */
    public final EngineResourceFactory f11592f;

    /* renamed from: g */
    public final EngineJobListener f11593g;

    /* renamed from: h */
    public final GlideExecutor f11594h;

    /* renamed from: i */
    public final GlideExecutor f11595i;

    /* renamed from: j */
    public final GlideExecutor f11596j;

    /* renamed from: k */
    public final GlideExecutor f11597k;

    /* renamed from: l */
    public final AtomicInteger f11598l;

    /* renamed from: m */
    public Key f11599m;

    /* renamed from: n */
    public boolean f11600n;

    /* renamed from: o */
    public boolean f11601o;

    /* renamed from: p */
    public boolean f11602p;

    /* renamed from: q */
    public boolean f11603q;

    /* renamed from: r */
    public Resource<?> f11604r;

    /* renamed from: s */
    public DataSource f11605s;

    /* renamed from: t */
    public boolean f11606t;

    /* renamed from: u */
    public GlideException f11607u;

    /* renamed from: v */
    public boolean f11608v;

    /* renamed from: w */
    public EngineResource<?> f11609w;

    /* renamed from: x */
    public DecodeJob<R> f11610x;

    /* renamed from: y */
    public volatile boolean f11611y;

    /* renamed from: z */
    public boolean f11612z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class CallLoadFailed implements Runnable {

        /* renamed from: a */
        public final ResourceCallback f11613a;

        public CallLoadFailed(ResourceCallback resourceCallback) {
            this.f11613a = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f11613a.mo32222a()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f11588b.m32864a(this.f11613a)) {
                        EngineJob.this.m32878a(this.f11613a);
                    }
                    EngineJob.this.m32876b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class CallResourceReady implements Runnable {

        /* renamed from: a */
        public final ResourceCallback f11614a;

        public CallResourceReady(ResourceCallback resourceCallback) {
            this.f11614a = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f11614a.mo32222a()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f11588b.m32864a(this.f11614a)) {
                        EngineJob.this.f11609w.m32857c();
                        EngineJob.this.m32874b(this.f11614a);
                        EngineJob.this.m32873c(this.f11614a);
                    }
                    EngineJob.this.m32876b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class EngineResourceFactory {
        /* renamed from: a */
        public <R> EngineResource<R> m32866a(Resource<R> resource, boolean z, Key key, EngineResource.ResourceListener resourceListener) {
            return new EngineResource<>(resource, z, true, key, resourceListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ResourceCallbackAndExecutor {

        /* renamed from: a */
        public final ResourceCallback f11615a;

        /* renamed from: b */
        public final Executor f11616b;

        public ResourceCallbackAndExecutor(ResourceCallback resourceCallback, Executor executor) {
            this.f11615a = resourceCallback;
            this.f11616b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ResourceCallbackAndExecutor) {
                return this.f11615a.equals(((ResourceCallbackAndExecutor) obj).f11615a);
            }
            return false;
        }

        public int hashCode() {
            return this.f11615a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ResourceCallbacksAndExecutors implements Iterable<ResourceCallbackAndExecutor> {

        /* renamed from: a */
        public final List<ResourceCallbackAndExecutor> f11617a;

        public ResourceCallbacksAndExecutors() {
            this(new ArrayList(2));
        }

        /* renamed from: b */
        public static ResourceCallbackAndExecutor m32862b(ResourceCallback resourceCallback) {
            return new ResourceCallbackAndExecutor(resourceCallback, Executors.m32098a());
        }

        /* renamed from: a */
        public void m32863a(ResourceCallback resourceCallback, Executor executor) {
            this.f11617a.add(new ResourceCallbackAndExecutor(resourceCallback, executor));
        }

        /* renamed from: c */
        public void m32861c(ResourceCallback resourceCallback) {
            this.f11617a.remove(m32862b(resourceCallback));
        }

        public void clear() {
            this.f11617a.clear();
        }

        public boolean isEmpty() {
            return this.f11617a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<ResourceCallbackAndExecutor> iterator() {
            return this.f11617a.iterator();
        }

        public int size() {
            return this.f11617a.size();
        }

        public ResourceCallbacksAndExecutors(List<ResourceCallbackAndExecutor> list) {
            this.f11617a = list;
        }

        /* renamed from: a */
        public boolean m32864a(ResourceCallback resourceCallback) {
            return this.f11617a.contains(m32862b(resourceCallback));
        }

        /* renamed from: a */
        public ResourceCallbacksAndExecutors m32865a() {
            return new ResourceCallbacksAndExecutors(new ArrayList(this.f11617a));
        }
    }

    public EngineJob(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools.Pool<EngineJob<?>> pool) {
        this(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, engineJobListener, resourceListener, pool, f11587a);
    }

    @VisibleForTesting
    /* renamed from: a */
    public synchronized EngineJob<R> m32882a(Key key, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f11599m = key;
        this.f11600n = z;
        this.f11601o = z2;
        this.f11602p = z3;
        this.f11603q = z4;
        return this;
    }

    /* renamed from: b */
    public synchronized void m32875b(DecodeJob<R> decodeJob) {
        this.f11610x = decodeJob;
        (decodeJob.m32914s() ? this.f11594h : m32872d()).execute(decodeJob);
    }

    /* renamed from: c */
    public synchronized void m32873c(ResourceCallback resourceCallback) {
        boolean z;
        this.f11589c.mo32029b();
        this.f11588b.m32861c(resourceCallback);
        if (this.f11588b.isEmpty()) {
            m32884a();
            if (!this.f11606t && !this.f11608v) {
                z = false;
                if (z && this.f11598l.get() == 0) {
                    m32867i();
                }
            }
            z = true;
            if (z) {
                m32867i();
            }
        }
    }

    /* renamed from: d */
    public final GlideExecutor m32872d() {
        if (this.f11601o) {
            return this.f11596j;
        }
        return this.f11602p ? this.f11597k : this.f11595i;
    }

    /* renamed from: e */
    public final boolean m32871e() {
        return this.f11608v || this.f11606t || this.f11611y;
    }

    /* renamed from: f */
    public void m32870f() {
        synchronized (this) {
            this.f11589c.mo32029b();
            if (this.f11611y) {
                m32867i();
            } else if (this.f11588b.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!this.f11608v) {
                this.f11608v = true;
                Key key = this.f11599m;
                ResourceCallbacksAndExecutors a = this.f11588b.m32865a();
                m32883a(a.size() + 1);
                this.f11593g.mo32859a(this, key, null);
                Iterator<ResourceCallbackAndExecutor> it = a.iterator();
                while (it.hasNext()) {
                    ResourceCallbackAndExecutor next = it.next();
                    next.f11616b.execute(new CallLoadFailed(next.f11615a));
                }
                m32876b();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
    }

    /* renamed from: g */
    public void m32869g() {
        synchronized (this) {
            this.f11589c.mo32029b();
            if (this.f11611y) {
                this.f11604r.mo32404a();
                m32867i();
            } else if (this.f11588b.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!this.f11606t) {
                this.f11609w = this.f11592f.m32866a(this.f11604r, this.f11600n, this.f11599m, this.f11590d);
                this.f11606t = true;
                ResourceCallbacksAndExecutors a = this.f11588b.m32865a();
                m32883a(a.size() + 1);
                this.f11593g.mo32859a(this, this.f11599m, this.f11609w);
                Iterator<ResourceCallbackAndExecutor> it = a.iterator();
                while (it.hasNext()) {
                    ResourceCallbackAndExecutor next = it.next();
                    next.f11616b.execute(new CallResourceReady(next.f11615a));
                }
                m32876b();
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    /* renamed from: h */
    public boolean m32868h() {
        return this.f11603q;
    }

    /* renamed from: i */
    public final synchronized void m32867i() {
        if (this.f11599m != null) {
            this.f11588b.clear();
            this.f11599m = null;
            this.f11609w = null;
            this.f11604r = null;
            this.f11608v = false;
            this.f11611y = false;
            this.f11606t = false;
            this.f11612z = false;
            this.f11610x.m32926a(false);
            this.f11610x = null;
            this.f11607u = null;
            this.f11605s = null;
            this.f11591e.mo32038a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @VisibleForTesting
    public EngineJob(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools.Pool<EngineJob<?>> pool, EngineResourceFactory engineResourceFactory) {
        this.f11588b = new ResourceCallbacksAndExecutors();
        this.f11589c = StateVerifier.m32031a();
        this.f11598l = new AtomicInteger();
        this.f11594h = glideExecutor;
        this.f11595i = glideExecutor2;
        this.f11596j = glideExecutor3;
        this.f11597k = glideExecutor4;
        this.f11593g = engineJobListener;
        this.f11590d = resourceListener;
        this.f11591e = pool;
        this.f11592f = engineResourceFactory;
    }

    /* renamed from: b */
    public void m32874b(ResourceCallback resourceCallback) {
        try {
            resourceCallback.mo32216a(this.f11609w, this.f11605s, this.f11612z);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    /* renamed from: a */
    public synchronized void m32877a(ResourceCallback resourceCallback, Executor executor) {
        this.f11589c.mo32029b();
        this.f11588b.m32863a(resourceCallback, executor);
        boolean z = true;
        if (this.f11606t) {
            m32883a(1);
            executor.execute(new CallResourceReady(resourceCallback));
        } else if (this.f11608v) {
            m32883a(1);
            executor.execute(new CallLoadFailed(resourceCallback));
        } else {
            if (this.f11611y) {
                z = false;
            }
            Preconditions.m32077a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    /* renamed from: b */
    public void m32876b() {
        EngineResource<?> engineResource;
        synchronized (this) {
            this.f11589c.mo32029b();
            Preconditions.m32077a(m32871e(), "Not yet complete!");
            int decrementAndGet = this.f11598l.decrementAndGet();
            Preconditions.m32077a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                engineResource = this.f11609w;
                m32867i();
            } else {
                engineResource = null;
            }
        }
        if (engineResource != null) {
            engineResource.m32854f();
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    @NonNull
    /* renamed from: c */
    public StateVerifier mo32037c() {
        return this.f11589c;
    }

    /* renamed from: a */
    public void m32878a(ResourceCallback resourceCallback) {
        try {
            resourceCallback.mo32218a(this.f11607u);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    /* renamed from: a */
    public void m32884a() {
        if (!m32871e()) {
            this.f11611y = true;
            this.f11610x.m32938a();
            this.f11593g.mo32860a(this, this.f11599m);
        }
    }

    /* renamed from: a */
    public synchronized void m32883a(int i) {
        Preconditions.m32077a(m32871e(), "Not yet complete!");
        if (this.f11598l.getAndAdd(i) == 0 && this.f11609w != null) {
            this.f11609w.m32857c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    /* renamed from: a */
    public void mo32879a(Resource<R> resource, DataSource dataSource, boolean z) {
        synchronized (this) {
            this.f11604r = resource;
            this.f11605s = dataSource;
            this.f11612z = z;
        }
        m32869g();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    /* renamed from: a */
    public void mo32880a(GlideException glideException) {
        synchronized (this) {
            this.f11607u = glideException;
        }
        m32870f();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    /* renamed from: a */
    public void mo32881a(DecodeJob<?> decodeJob) {
        m32872d().execute(decodeJob);
    }
}
