package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class ActiveResources {

    /* renamed from: a */
    public final boolean f11458a;

    /* renamed from: b */
    public final Executor f11459b;
    @VisibleForTesting

    /* renamed from: c */
    public final Map<Key, ResourceWeakReference> f11460c;

    /* renamed from: d */
    public final ReferenceQueue<EngineResource<?>> f11461d;

    /* renamed from: e */
    public EngineResource.ResourceListener f11462e;

    /* renamed from: f */
    public volatile boolean f11463f;
    @Nullable

    /* renamed from: g */
    public volatile DequeuedResourceCallback f11464g;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface DequeuedResourceCallback {
        /* renamed from: a */
        void m32965a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {

        /* renamed from: a */
        public final Key f11466a;

        /* renamed from: b */
        public final boolean f11467b;
        @Nullable

        /* renamed from: c */
        public Resource<?> f11468c;

        public ResourceWeakReference(@NonNull Key key, @NonNull EngineResource<?> engineResource, @NonNull ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z) {
            super(engineResource, referenceQueue);
            Resource<?> resource;
            Preconditions.m32081a(key);
            this.f11466a = key;
            if (!engineResource.m32855e() || !z) {
                resource = null;
            } else {
                Resource<?> d = engineResource.m32856d();
                Preconditions.m32081a(d);
                resource = d;
            }
            this.f11468c = resource;
            this.f11467b = engineResource.m32855e();
        }

        /* renamed from: a */
        public void m32964a() {
            this.f11468c = null;
            clear();
        }
    }

    public ActiveResources(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bumptech.glide.load.engine.ActiveResources.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull final Runnable runnable) {
                return new Thread(new Runnable() { // from class: com.bumptech.glide.load.engine.ActiveResources.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        runnable.run();
                    }
                }, "glide-active-resources");
            }
        }));
    }

    /* renamed from: a */
    public void m32967a(EngineResource.ResourceListener resourceListener) {
        synchronized (resourceListener) {
            synchronized (this) {
                this.f11462e = resourceListener;
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public synchronized EngineResource<?> m32966b(Key key) {
        ResourceWeakReference resourceWeakReference = this.f11460c.get(key);
        if (resourceWeakReference == null) {
            return null;
        }
        EngineResource<?> engineResource = resourceWeakReference.get();
        if (engineResource == null) {
            m32968a(resourceWeakReference);
        }
        return engineResource;
    }

    @VisibleForTesting
    public ActiveResources(boolean z, Executor executor) {
        this.f11460c = new HashMap();
        this.f11461d = new ReferenceQueue<>();
        this.f11458a = z;
        this.f11459b = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.engine.ActiveResources.2
            @Override // java.lang.Runnable
            public void run() {
                ActiveResources.this.m32971a();
            }
        });
    }

    /* renamed from: a */
    public synchronized void m32969a(Key key, EngineResource<?> engineResource) {
        ResourceWeakReference put = this.f11460c.put(key, new ResourceWeakReference(key, engineResource, this.f11461d, this.f11458a));
        if (put != null) {
            put.m32964a();
        }
    }

    /* renamed from: a */
    public synchronized void m32970a(Key key) {
        ResourceWeakReference remove = this.f11460c.remove(key);
        if (remove != null) {
            remove.m32964a();
        }
    }

    /* renamed from: a */
    public void m32968a(@NonNull ResourceWeakReference resourceWeakReference) {
        synchronized (this) {
            this.f11460c.remove(resourceWeakReference.f11466a);
            if (resourceWeakReference.f11467b && resourceWeakReference.f11468c != null) {
                this.f11462e.mo32853a(resourceWeakReference.f11466a, new EngineResource<>(resourceWeakReference.f11468c, true, false, resourceWeakReference.f11466a, this.f11462e));
            }
        }
    }

    /* renamed from: a */
    public void m32971a() {
        while (!this.f11463f) {
            try {
                m32968a((ResourceWeakReference) this.f11461d.remove());
                DequeuedResourceCallback dequeuedResourceCallback = this.f11464g;
                if (dequeuedResourceCallback != null) {
                    dequeuedResourceCallback.m32965a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
