package com.luck.picture.lib.rxbus2;

import android.support.annotation.NonNull;
import com.luck.picture.lib.rxbus2.RxUtils;
import f.a.d0.b;
import f.a.m;
import f.a.n;
import f.a.o;
import f.a.r;
import f.a.x.c.a;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class RxUtils {

    /* loaded from: classes.dex */
    public static abstract class RxSimpleTask<T> {
        @NonNull
        public T doSth(Object... objArr) {
            return getDefault();
        }

        public T getDefault() {
            return null;
        }

        public void onComplete() {
        }

        public void onError(Throwable th) {
        }

        public void onNext(T t) {
        }
    }

    public static /* synthetic */ void a(RxSimpleTask rxSimpleTask, Object[] objArr, n nVar) throws Exception {
        Object doSth = rxSimpleTask.doSth(objArr);
        if (doSth == null) {
            doSth = new Object();
        }
        nVar.onNext(doSth);
        nVar.onComplete();
    }

    public static /* synthetic */ void b(RxSimpleTask rxSimpleTask, Object[] objArr, n nVar) throws Exception {
        Object doSth = rxSimpleTask.doSth(objArr);
        if (doSth == null) {
            doSth = new Object();
        }
        nVar.onNext(doSth);
        nVar.onComplete();
    }

    public static <T> b computation(RxSimpleTask rxSimpleTask, Object... objArr) {
        return computation(0L, rxSimpleTask, objArr);
    }

    public static <T> void io(RxSimpleTask rxSimpleTask) {
        io(0L, rxSimpleTask);
    }

    public static <T> void newThread(RxSimpleTask rxSimpleTask, Object... objArr) {
        newThread(0L, rxSimpleTask, objArr);
    }

    public static <T> b computation(long j, final RxSimpleTask rxSimpleTask, final Object... objArr) {
        m<T> a2 = m.a(new o() { // from class: e.p.a.a.i.b
            @Override // f.a.o
            public final void subscribe(n nVar) {
                RxUtils.a(RxUtils.RxSimpleTask.this, objArr, nVar);
            }
        }).b(j, TimeUnit.MILLISECONDS).b(f.a.f0.b.a()).a(a.a());
        b<T> bVar = new b<T>() { // from class: com.luck.picture.lib.rxbus2.RxUtils.1
            @Override // f.a.r
            public void onComplete() {
                if (!isDisposed()) {
                    RxSimpleTask.this.onComplete();
                }
            }

            @Override // f.a.r
            public void onError(Throwable th) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onError(th);
                }
            }

            @Override // f.a.r
            public void onNext(T t) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onNext(t);
                }
            }
        };
        a2.a((r) bVar);
        return bVar;
    }

    public static <T> void io(long j, final RxSimpleTask rxSimpleTask) {
        m.a(new o() { // from class: e.p.a.a.i.c
            @Override // f.a.o
            public final void subscribe(n nVar) {
                RxUtils.a(RxUtils.RxSimpleTask.this, nVar);
            }
        }).b(j, TimeUnit.MILLISECONDS).b(f.a.f0.b.b()).a(a.a()).a((r) new b<T>() { // from class: com.luck.picture.lib.rxbus2.RxUtils.3
            @Override // f.a.r
            public void onComplete() {
                if (!isDisposed()) {
                    RxSimpleTask.this.onComplete();
                }
            }

            @Override // f.a.r
            public void onError(Throwable th) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onError(th);
                }
            }

            @Override // f.a.r
            public void onNext(T t) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onNext(t);
                }
            }
        });
    }

    public static <T> void newThread(long j, final RxSimpleTask rxSimpleTask, final Object... objArr) {
        m.a(new o() { // from class: e.p.a.a.i.a
            @Override // f.a.o
            public final void subscribe(n nVar) {
                RxUtils.b(RxUtils.RxSimpleTask.this, objArr, nVar);
            }
        }).b(j, TimeUnit.MILLISECONDS).b(f.a.f0.b.c()).a(a.a()).a((r) new b<T>() { // from class: com.luck.picture.lib.rxbus2.RxUtils.2
            @Override // f.a.r
            public void onComplete() {
                if (!isDisposed()) {
                    RxSimpleTask.this.onComplete();
                }
            }

            @Override // f.a.r
            public void onError(Throwable th) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onError(th);
                }
            }

            @Override // f.a.r
            public void onNext(T t) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onNext(t);
                }
            }
        });
    }

    public static /* synthetic */ void a(RxSimpleTask rxSimpleTask, n nVar) throws Exception {
        Object doSth = rxSimpleTask.doSth(new Object[0]);
        if (doSth == null) {
            doSth = new Object();
        }
        nVar.onNext(doSth);
        nVar.onComplete();
    }
}
