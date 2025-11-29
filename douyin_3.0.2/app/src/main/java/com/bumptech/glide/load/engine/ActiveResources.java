package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.util.C1995k;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.bumptech.glide.load.engine.a */
/* loaded from: classes.dex */
final class ActiveResources {
    @VisibleForTesting

    /* renamed from: a */
    final Map<Key, C1842b> f11669a;

    /* renamed from: b */
    private final boolean f11670b;

    /* renamed from: c */
    private final Executor f11671c;

    /* renamed from: d */
    private final ReferenceQueue<EngineResource<?>> f11672d;

    /* renamed from: e */
    private EngineResource.AbstractC1912a f11673e;

    /* renamed from: f */
    private volatile boolean f11674f;
    @Nullable

    /* renamed from: g */
    private volatile AbstractC1841a f11675g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1841a {
        /* renamed from: a */
        void m25121a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActiveResources(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bumptech.glide.load.engine.a.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull final Runnable runnable) {
                return new Thread(new Runnable() { // from class: com.bumptech.glide.load.engine.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        runnable.run();
                    }
                }, "glide-active-resources");
            }
        }));
    }

    @VisibleForTesting
    ActiveResources(boolean z, Executor executor) {
        this.f11669a = new HashMap();
        this.f11672d = new ReferenceQueue<>();
        this.f11670b = z;
        this.f11671c = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.engine.a.2
            @Override // java.lang.Runnable
            public void run() {
                ActiveResources.this.m25129a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25124a(EngineResource.AbstractC1912a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f11673e = aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m25127a(Key cVar, EngineResource<?> pVar) {
        C1842b put = this.f11669a.put(cVar, new C1842b(cVar, pVar, this.f11672d, this.f11670b));
        if (put != null) {
            put.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m25128a(Key cVar) {
        C1842b remove = this.f11669a.remove(cVar);
        if (remove != null) {
            remove.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public synchronized EngineResource<?> m25122b(Key cVar) {
        C1842b bVar = this.f11669a.get(cVar);
        if (bVar == null) {
            return null;
        }
        EngineResource<?> pVar = (EngineResource) bVar.get();
        if (pVar == null) {
            m25125a(bVar);
        }
        return pVar;
    }

    /* renamed from: a */
    void m25125a(@NonNull C1842b bVar) {
        synchronized (this) {
            this.f11669a.remove(bVar.f11679a);
            if (bVar.f11680b && bVar.f11681c != null) {
                this.f11673e.mo24821a(bVar.f11679a, new EngineResource<>(bVar.f11681c, true, false, bVar.f11679a, this.f11673e));
            }
        }
    }

    /* renamed from: a */
    void m25129a() {
        while (!this.f11674f) {
            try {
                m25125a((C1842b) this.f11672d.remove());
                AbstractC1841a aVar = this.f11675g;
                if (aVar != null) {
                    aVar.m25121a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    void m25126a(AbstractC1841a aVar) {
        this.f11675g = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: b */
    public void m25123b() {
        this.f11674f = true;
        Executor executor = this.f11671c;
        if (executor instanceof ExecutorService) {
            com.bumptech.glide.util.Executors.m24210a((ExecutorService) executor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$b */
    /* loaded from: classes.dex */
    public static final class C1842b extends WeakReference<EngineResource<?>> {

        /* renamed from: a */
        final Key f11679a;

        /* renamed from: b */
        final boolean f11680b;
        @Nullable

        /* renamed from: c */
        Resource<?> f11681c;

        C1842b(@NonNull Key cVar, @NonNull EngineResource<?> pVar, @NonNull ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.f11679a = (Key) C1995k.m24189a(cVar);
            this.f11681c = (!pVar.m24824b() || !z) ? null : (Resource) C1995k.m24189a(pVar.m24825a());
            this.f11680b = pVar.m24824b();
        }

        void a() {
            this.f11681c = null;
            clear();
        }
    }
}
