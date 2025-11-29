package p393d.p394a.p401r.p411g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p402a.AbstractC6921a;

/* renamed from: d.a.r.g.h */
/* loaded from: classes2.dex */
public final class RunnableC7010h extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, AbstractC6901b {

    /* renamed from: a */
    static final Object f26124a = new Object();

    /* renamed from: b */
    static final Object f26125b = new Object();

    /* renamed from: c */
    static final Object f26126c = new Object();

    /* renamed from: d */
    static final Object f26127d = new Object();

    /* renamed from: e */
    final Runnable f26128e;

    public RunnableC7010h(Runnable runnable, AbstractC6921a abstractC6921a) {
        super(3);
        this.f26128e = runnable;
        lazySet(0, abstractC6921a);
    }

    /* renamed from: a */
    public void mo24727a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f26127d) {
                return;
            }
            if (obj == f26125b) {
                future.cancel(false);
                return;
            } else if (obj == f26126c) {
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

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f26127d || obj5 == (obj3 = f26125b) || obj5 == (obj4 = f26126c)) {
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
            if (obj == f26127d || obj == (obj2 = f26124a) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((AbstractC6921a) obj).mo24629c(this);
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
            this.f26128e.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != f26124a) {
                    ((AbstractC6921a) obj4).mo24629c(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 == f26125b) {
                        return;
                    }
                    return;
                } while (!compareAndSet(1, obj5, f26127d));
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
        if (obj4 != f26124a && compareAndSet(0, obj4, f26127d) && obj4 != null) {
            ((AbstractC6921a) obj4).mo24629c(this);
        }
        do {
            obj5 = get(1);
            if (obj5 == f26125b || obj5 == f26126c) {
                return;
            }
        } while (!compareAndSet(1, obj5, f26127d));
    }
}
