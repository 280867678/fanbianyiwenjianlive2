package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.util.C2280k;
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
    final Map<AbstractC2119c, C2127b> f13413a;

    /* renamed from: b */
    private final boolean f13414b;

    /* renamed from: c */
    private final Executor f13415c;

    /* renamed from: d */
    private final ReferenceQueue<EngineResource<?>> f13416d;

    /* renamed from: e */
    private EngineResource.AbstractC2197a f13417e;

    /* renamed from: f */
    private volatile boolean f13418f;
    @Nullable

    /* renamed from: g */
    private volatile AbstractC2126a f13419g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2126a {
        /* renamed from: a */
        void m28254a();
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
        this.f13413a = new HashMap();
        this.f13416d = new ReferenceQueue<>();
        this.f13414b = z;
        this.f13415c = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.engine.a.2
            @Override // java.lang.Runnable
            public void run() {
                ActiveResources.this.m28262a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28257a(EngineResource.AbstractC2197a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f13417e = aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m28260a(AbstractC2119c cVar, EngineResource<?> pVar) {
        C2127b put = this.f13413a.put(cVar, new C2127b(cVar, pVar, this.f13416d, this.f13414b));
        if (put != null) {
            put.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m28261a(AbstractC2119c cVar) {
        C2127b remove = this.f13413a.remove(cVar);
        if (remove != null) {
            remove.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public synchronized EngineResource<?> m28255b(AbstractC2119c cVar) {
        C2127b bVar = this.f13413a.get(cVar);
        if (bVar == null) {
            return null;
        }
        EngineResource<?> pVar = (EngineResource) bVar.get();
        if (pVar == null) {
            m28258a(bVar);
        }
        return pVar;
    }

    /* renamed from: a */
    void m28258a(@NonNull C2127b bVar) {
        synchronized (this) {
            this.f13413a.remove(bVar.f13423a);
            if (bVar.f13424b && bVar.f13425c != null) {
                this.f13417e.mo27954a(bVar.f13423a, new EngineResource<>(bVar.f13425c, true, false, bVar.f13423a, this.f13417e));
            }
        }
    }

    /* renamed from: a */
    void m28262a() {
        while (!this.f13418f) {
            try {
                m28258a((C2127b) this.f13416d.remove());
                AbstractC2126a aVar = this.f13419g;
                if (aVar != null) {
                    aVar.m28254a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    void m28259a(AbstractC2126a aVar) {
        this.f13419g = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: b */
    public void m28256b() {
        this.f13418f = true;
        Executor executor = this.f13415c;
        if (executor instanceof ExecutorService) {
            com.bumptech.glide.util.Executors.m27343a((ExecutorService) executor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a$b */
    /* loaded from: classes.dex */
    public static final class C2127b extends WeakReference<EngineResource<?>> {

        /* renamed from: a */
        final AbstractC2119c f13423a;

        /* renamed from: b */
        final boolean f13424b;
        @Nullable

        /* renamed from: c */
        Resource<?> f13425c;

        C2127b(@NonNull AbstractC2119c cVar, @NonNull EngineResource<?> pVar, @NonNull ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.f13423a = (AbstractC2119c) C2280k.m27322a(cVar);
            this.f13425c = (!pVar.m27957b() || !z) ? null : (Resource) C2280k.m27322a(pVar.m27958a());
            this.f13424b = pVar.m27957b();
        }

        void a() {
            this.f13425c = null;
            clear();
        }
    }
}
