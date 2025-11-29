package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.p;
import com.bumptech.glide.util.e;
import com.bumptech.glide.util.k;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActiveResources.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3733a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f3734b;
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    final Map<com.bumptech.glide.load.c, d> f3735c;

    /* renamed from: d  reason: collision with root package name */
    private final ReferenceQueue<p<?>> f3736d;
    private p.a e;
    private volatile boolean f;
    @Nullable
    private volatile c g;

    /* compiled from: ActiveResources.java */
    /* renamed from: com.bumptech.glide.load.engine.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class ThreadFactoryC0139a implements ThreadFactory {

        /* compiled from: ActiveResources.java */
        /* renamed from: com.bumptech.glide.load.engine.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0140a implements Runnable {
            final /* synthetic */ Runnable o0;

            RunnableC0140a(Runnable runnable) {
                this.o0 = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.o0.run();
            }
        }

        ThreadFactoryC0139a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0140a(runnable), "glide-active-resources");
        }
    }

    /* compiled from: ActiveResources.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class d extends WeakReference<p<?>> {

        /* renamed from: a  reason: collision with root package name */
        final com.bumptech.glide.load.c f3737a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f3738b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        u<?> f3739c;

        d(@NonNull com.bumptech.glide.load.c cVar, @NonNull p<?> pVar, @NonNull ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.f3737a = (com.bumptech.glide.load.c) k.a(cVar);
            this.f3739c = (!pVar.e() || !z) ? null : (u) k.a(pVar.d());
            this.f3738b = pVar.e();
        }

        void a() {
            this.f3739c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0139a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public synchronized p<?> b(com.bumptech.glide.load.c cVar) {
        d dVar = this.f3735c.get(cVar);
        if (dVar == null) {
            return null;
        }
        p<?> pVar = dVar.get();
        if (pVar == null) {
            a(dVar);
        }
        return pVar;
    }

    @VisibleForTesting
    a(boolean z, Executor executor) {
        this.f3735c = new HashMap();
        this.f3736d = new ReferenceQueue<>();
        this.f3733a = z;
        this.f3734b = executor;
        executor.execute(new b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public void b() {
        this.f = true;
        Executor executor = this.f3734b;
        if (executor instanceof ExecutorService) {
            e.a((ExecutorService) executor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(com.bumptech.glide.load.c cVar, p<?> pVar) {
        d put = this.f3735c.put(cVar, new d(cVar, pVar, this.f3736d, this.f3733a));
        if (put != null) {
            put.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(com.bumptech.glide.load.c cVar) {
        d remove = this.f3735c.remove(cVar);
        if (remove != null) {
            remove.a();
        }
    }

    void a(@NonNull d dVar) {
        synchronized (this) {
            this.f3735c.remove(dVar.f3737a);
            if (dVar.f3738b && dVar.f3739c != null) {
                this.e.a(dVar.f3737a, new p<>(dVar.f3739c, true, false, dVar.f3737a, this.e));
            }
        }
    }

    void a() {
        while (!this.f) {
            try {
                a((d) this.f3736d.remove());
                c cVar = this.g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @VisibleForTesting
    void a(c cVar) {
        this.g = cVar;
    }
}
