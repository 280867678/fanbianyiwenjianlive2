package com.bumptech.glide.load.p245b;

import android.os.Process;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p245b.EngineResource;
import com.bumptech.glide.p241g.C2725j;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.a */
/* loaded from: classes.dex */
public final class ActiveResources {

    /* renamed from: a */
    final Map<Key, C2750b> f13761a;

    /* renamed from: b */
    private final boolean f13762b;

    /* renamed from: c */
    private final Executor f13763c;

    /* renamed from: d */
    private final ReferenceQueue<EngineResource<?>> f13764d;

    /* renamed from: e */
    private EngineResource.AbstractC2806a f13765e;

    /* renamed from: f */
    private volatile boolean f13766f;

    /* renamed from: g */
    private volatile AbstractC2749a f13767g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    /* renamed from: com.bumptech.glide.load.b.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2749a {
        /* renamed from: a */
        void m11066a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActiveResources(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bumptech.glide.load.b.a.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                return new Thread(new Runnable() { // from class: com.bumptech.glide.load.b.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        runnable.run();
                    }
                }, "glide-active-resources");
            }
        }));
    }

    ActiveResources(boolean z, Executor executor) {
        this.f13761a = new HashMap();
        this.f13764d = new ReferenceQueue<>();
        this.f13762b = z;
        this.f13763c = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.b.a.2
            @Override // java.lang.Runnable
            public void run() {
                ActiveResources.this.m11072a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11070a(EngineResource.AbstractC2806a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f13765e = aVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m11068a(Key gVar, EngineResource<?> pVar) {
        C2750b put = this.f13761a.put(gVar, new C2750b(gVar, pVar, this.f13764d, this.f13762b));
        if (put != null) {
            put.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m11069a(Key gVar) {
        C2750b remove = this.f13761a.remove(gVar);
        if (remove != null) {
            remove.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized EngineResource<?> m11067b(Key gVar) {
        C2750b bVar = this.f13761a.get(gVar);
        if (bVar == null) {
            return null;
        }
        EngineResource<?> pVar = (EngineResource) bVar.get();
        if (pVar == null) {
            m11071a(bVar);
        }
        return pVar;
    }

    /* renamed from: a */
    void m11071a(C2750b bVar) {
        synchronized (this.f13765e) {
            synchronized (this) {
                this.f13761a.remove(bVar.f13771a);
                if (bVar.f13772b && bVar.f13773c != null) {
                    EngineResource<?> pVar = new EngineResource<>(bVar.f13773c, true, false);
                    pVar.m10834a(bVar.f13771a, this.f13765e);
                    this.f13765e.mo10830a(bVar.f13771a, pVar);
                }
            }
        }
    }

    /* renamed from: a */
    void m11072a() {
        while (!this.f13766f) {
            try {
                m11071a((C2750b) this.f13764d.remove());
                AbstractC2749a aVar = this.f13767g;
                if (aVar != null) {
                    aVar.m11066a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    /* renamed from: com.bumptech.glide.load.b.a$b */
    /* loaded from: classes.dex */
    public static final class C2750b extends WeakReference<EngineResource<?>> {

        /* renamed from: a */
        final Key f13771a;

        /* renamed from: b */
        final boolean f13772b;

        /* renamed from: c */
        Resource<?> f13773c;

        C2750b(Key gVar, EngineResource<?> pVar, ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.f13771a = (Key) C2725j.m11214a(gVar);
            this.f13773c = (!pVar.m10833b() || !z) ? null : (Resource) C2725j.m11214a(pVar.m10835a());
            this.f13772b = pVar.m10833b();
        }

        void a() {
            this.f13773c = null;
            clear();
        }
    }
}
