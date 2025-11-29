package tencent.p305j2;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import tencent.p212g2.Key;
import tencent.p305j2.EngineResource;

/* renamed from: tencent.j2.a */
/* loaded from: classes.dex */
public final class ActiveResources {

    /* renamed from: a */
    public final boolean f11152a;

    /* renamed from: b */
    public final Map<Key, C2535b> f11153b = new HashMap();

    /* renamed from: c */
    public final ReferenceQueue<EngineResource<?>> f11154c = new ReferenceQueue<>();

    /* renamed from: d */
    public EngineResource.AbstractC2562a f11155d;

    /* compiled from: ActiveResources.java */
    /* renamed from: tencent.j2.a$a */
    /* loaded from: classes.dex */
    public class ThreadFactoryC2533a implements ThreadFactory {

        /* compiled from: ActiveResources.java */
        /* renamed from: tencent.j2.a$a$a */
        /* loaded from: classes.dex */
        public class RunnableC2534a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Runnable f11156a;

            public RunnableC2534a(ThreadFactoryC2533a aVar, Runnable runnable) {
                this.f11156a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f11156a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC2534a(this, runnable), "glide-active-resources");
        }
    }

    /* compiled from: ActiveResources.java */
    /* renamed from: tencent.j2.a$b */
    /* loaded from: classes.dex */
    public static final class C2535b extends WeakReference<EngineResource<?>> {

        /* renamed from: a */
        public final Key f11157a;

        /* renamed from: b */
        public final boolean f11158b;

        /* renamed from: c */
        public Resource<?> f11159c;

        public C2535b(Key mVar, EngineResource<?> qVar, ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z) {
            super(qVar, referenceQueue);
            Resource<?> wVar;
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.f11157a = mVar;
            if (!qVar.f11322a || !z) {
                wVar = null;
            } else {
                wVar = qVar.f11324c;
                Objects.requireNonNull(wVar, "Argument must not be null");
            }
            this.f11159c = wVar;
            this.f11158b = qVar.f11322a;
        }
    }

    public ActiveResources(boolean z) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC2533a());
        this.f11152a = z;
        newSingleThreadExecutor.execute(new RunnableC2536b(this));
    }

    /* renamed from: a */
    public synchronized void m7951a(Key mVar, EngineResource<?> qVar) {
        C2535b put = this.f11153b.put(mVar, new C2535b(mVar, qVar, this.f11154c, this.f11152a));
        if (put != null) {
            put.f11159c = null;
            put.clear();
        }
    }

    /* renamed from: b */
    public void m7950b(C2535b bVar) {
        Resource<?> wVar;
        synchronized (this) {
            this.f11153b.remove(bVar.f11157a);
            if (bVar.f11158b && (wVar = bVar.f11159c) != null) {
                this.f11155d.mo7904a(bVar.f11157a, new EngineResource<>(wVar, true, false, bVar.f11157a, this.f11155d));
            }
        }
    }
}
