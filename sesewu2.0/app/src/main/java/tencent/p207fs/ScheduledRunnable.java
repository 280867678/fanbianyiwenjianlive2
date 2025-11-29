package tencent.p207fs;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableContainer;

/* renamed from: tencent.fs.h */
/* loaded from: classes.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {

    /* renamed from: a */
    public static final Object f9439a = new Object();

    /* renamed from: b */
    public static final Object f9440b = new Object();

    /* renamed from: c */
    public static final Object f9441c = new Object();

    /* renamed from: d */
    public static final Object f9442d = new Object();
    private static final long serialVersionUID = -6120223772001106981L;
    public final Runnable actual;

    public ScheduledRunnable(Runnable runnable, DisposableContainer aVar) {
        super(3);
        this.actual = runnable;
        lazySet(0, aVar);
    }

    /* renamed from: a */
    public void m8532a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj != f9442d) {
                if (obj == f9440b) {
                    future.cancel(false);
                    return;
                } else if (obj == f9441c) {
                    future.cancel(true);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f9442d || obj5 == (obj3 = f9440b) || obj5 == (obj4 = f9441c)) {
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
            if (obj == f9442d || obj == (obj2 = f9439a) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((DisposableContainer) obj).mo1731a(this);
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        Object obj = get(0);
        return obj == f9439a || obj == f9442d;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean compareAndSet;
        lazySet(2, Thread.currentThread());
        try {
            this.actual.run();
        } finally {
            try {
                lazySet(2, null);
                obj = get(0);
                if (obj == f9439a) {
                    ((DisposableContainer) obj).mo1731a(this);
                }
                do {
                    obj2 = get(1);
                    if (obj2 == f9440b) {
                        return;
                    }
                    return;
                } while (!compareAndSet(1, obj2, f9442d));
            } catch (Throwable th) {
                do {
                    if (obj3 != obj4) {
                        if (obj3 == obj5) {
                            break;
                        }
                    } else {
                        break;
                    }
                } while (!compareAndSet);
            }
        }
        lazySet(2, null);
        obj = get(0);
        if (!(obj == f9439a || !compareAndSet(0, obj, f9442d) || obj == null)) {
            ((DisposableContainer) obj).mo1731a(this);
        }
        do {
            obj2 = get(1);
            if (obj2 == f9440b || obj2 == f9441c) {
                return;
            }
        } while (!compareAndSet(1, obj2, f9442d));
    }
}
