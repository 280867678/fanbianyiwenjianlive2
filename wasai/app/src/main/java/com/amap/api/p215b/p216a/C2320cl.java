package com.amap.api.p215b.p216a;

import com.amap.api.p215b.p216a.AbstractRunnableC2322cm;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPool.java */
/* renamed from: com.amap.api.b.a.cl */
/* loaded from: classes.dex */
public final class C2320cl {

    /* renamed from: a */
    private static C2320cl f11229a;

    /* renamed from: b */
    private ExecutorService f11230b;

    /* renamed from: c */
    private ConcurrentHashMap<AbstractRunnableC2322cm, Future<?>> f11231c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private AbstractRunnableC2322cm.AbstractC2323a f11232d = new AbstractRunnableC2322cm.AbstractC2323a() { // from class: com.amap.api.b.a.cl.1
        @Override // com.amap.api.p215b.p216a.AbstractRunnableC2322cm.AbstractC2323a
        /* renamed from: a */
        public void mo13325a(AbstractRunnableC2322cm cmVar) {
        }

        @Override // com.amap.api.p215b.p216a.AbstractRunnableC2322cm.AbstractC2323a
        /* renamed from: b */
        public void mo13324b(AbstractRunnableC2322cm cmVar) {
            C2320cl.this.m13327a(cmVar, false);
        }
    };

    /* renamed from: a */
    public static C2320cl m13329a(int i) {
        return new C2320cl(i);
    }

    private C2320cl(int i) {
        try {
            this.f11230b = new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        } catch (Throwable th) {
            C2226ae.m13664c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m13327a(AbstractRunnableC2322cm cmVar, boolean z) {
        try {
            Future<?> remove = this.f11231c.remove(cmVar);
            if (z && remove != null) {
                remove.cancel(true);
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }
}
