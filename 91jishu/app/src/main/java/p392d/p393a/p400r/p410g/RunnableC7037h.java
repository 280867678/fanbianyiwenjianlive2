package p392d.p393a.p400r.p410g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p401a.AbstractC6948a;

/* renamed from: d.a.r.g.h */
/* loaded from: classes2.dex */
public final class RunnableC7037h extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, AbstractC6928b {

    /* renamed from: a */
    static final Object f28973a = new Object();

    /* renamed from: b */
    static final Object f28974b = new Object();

    /* renamed from: c */
    static final Object f28975c = new Object();

    /* renamed from: d */
    static final Object f28976d = new Object();

    /* renamed from: e */
    final Runnable f28977e;

    public RunnableC7037h(Runnable runnable, AbstractC6948a abstractC6948a) {
        super(3);
        this.f28977e = runnable;
        lazySet(0, abstractC6948a);
    }

    /* renamed from: a */
    public void m2326a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f28976d) {
                return;
            }
            if (obj == f28974b) {
                future.cancel(false);
                return;
            } else if (obj == f28975c) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f28976d || obj5 == (obj3 = f28974b) || obj5 == (obj4 = f28975c)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f28976d || obj == (obj2 = f28973a) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((AbstractC6948a) obj).mo2410c(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean compareAndSet;
        Object obj4;
        Object obj5;
        lazySet(2, Thread.currentThread());
        try {
            this.f28977e.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != f28973a) {
                    ((AbstractC6948a) obj4).mo2410c(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 == f28974b) {
                        return;
                    }
                    return;
                } while (!compareAndSet(1, obj5, f28976d));
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!compareAndSet);
            }
        }
        lazySet(2, null);
        obj4 = get(0);
        if (obj4 != f28973a && compareAndSet(0, obj4, f28976d) && obj4 != null) {
            ((AbstractC6948a) obj4).mo2410c(this);
        }
        do {
            obj5 = get(1);
            if (obj5 == f28974b || obj5 == f28975c) {
                return;
            }
        } while (!compareAndSet(1, obj5, f28976d));
    }
}
