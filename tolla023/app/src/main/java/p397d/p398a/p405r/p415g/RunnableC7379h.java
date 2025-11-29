package p397d.p398a.p405r.p415g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p406a.AbstractC7290a;

/* renamed from: d.a.r.g.h */
/* loaded from: classes2.dex */
public final class RunnableC7379h extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, AbstractC7270b {

    /* renamed from: a */
    static final Object f29731a = new Object();

    /* renamed from: b */
    static final Object f29732b = new Object();

    /* renamed from: c */
    static final Object f29733c = new Object();

    /* renamed from: d */
    static final Object f29734d = new Object();

    /* renamed from: e */
    final Runnable f29735e;

    public RunnableC7379h(Runnable runnable, AbstractC7290a abstractC7290a) {
        super(3);
        this.f29735e = runnable;
        lazySet(0, abstractC7290a);
    }

    /* renamed from: a */
    public void m2455a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f29734d) {
                return;
            }
            if (obj == f29732b) {
                future.cancel(false);
                return;
            } else if (obj == f29733c) {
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

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f29734d || obj5 == (obj3 = f29732b) || obj5 == (obj4 = f29733c)) {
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
            if (obj == f29734d || obj == (obj2 = f29731a) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((AbstractC7290a) obj).mo2539c(this);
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
            this.f29735e.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != f29731a) {
                    ((AbstractC7290a) obj4).mo2539c(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 == f29732b) {
                        return;
                    }
                    return;
                } while (!compareAndSet(1, obj5, f29734d));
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
        if (obj4 != f29731a && compareAndSet(0, obj4, f29734d) && obj4 != null) {
            ((AbstractC7290a) obj4).mo2539c(this);
        }
        do {
            obj5 = get(1);
            if (obj5 == f29732b || obj5 == f29733c) {
                return;
            }
        } while (!compareAndSet(1, obj5, f29734d));
    }
}
