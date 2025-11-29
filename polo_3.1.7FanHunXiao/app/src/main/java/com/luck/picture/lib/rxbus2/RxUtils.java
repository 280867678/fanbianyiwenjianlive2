package com.luck.picture.lib.rxbus2;

import android.support.annotation.NonNull;
import com.luck.picture.lib.rxbus2.RxUtils;
import java.util.concurrent.TimeUnit;
import p481f.p482a.Observable;
import p481f.p482a.ObservableEmitter;
import p481f.p482a.ObservableOnSubscribe;
import p481f.p482a.Observer;
import p481f.p482a.p499d0.DisposableObserver;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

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

    /* renamed from: a */
    public static /* synthetic */ void m18691a(RxSimpleTask rxSimpleTask, Object[] objArr, ObservableEmitter nVar) throws Exception {
        Object doSth = rxSimpleTask.doSth(objArr);
        if (doSth == null) {
            doSth = new Object();
        }
        nVar.onNext(doSth);
        nVar.onComplete();
    }

    /* renamed from: b */
    public static /* synthetic */ void m18690b(RxSimpleTask rxSimpleTask, Object[] objArr, ObservableEmitter nVar) throws Exception {
        Object doSth = rxSimpleTask.doSth(objArr);
        if (doSth == null) {
            doSth = new Object();
        }
        nVar.onNext(doSth);
        nVar.onComplete();
    }

    public static <T> DisposableObserver computation(RxSimpleTask rxSimpleTask, Object... objArr) {
        return computation(0L, rxSimpleTask, objArr);
    }

    /* renamed from: io */
    public static <T> void m18688io(RxSimpleTask rxSimpleTask) {
        m18689io(0L, rxSimpleTask);
    }

    public static <T> void newThread(RxSimpleTask rxSimpleTask, Object... objArr) {
        newThread(0L, rxSimpleTask, objArr);
    }

    public static <T> DisposableObserver computation(long j, final RxSimpleTask rxSimpleTask, final Object... objArr) {
        Observable<T> a = Observable.m515a(new ObservableOnSubscribe() { // from class: e.p.a.a.i.b
            @Override // p481f.p482a.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter nVar) {
                RxUtils.m18691a(RxUtils.RxSimpleTask.this, objArr, nVar);
            }
        }).m496b(j, TimeUnit.MILLISECONDS).m489b(Schedulers.m550a()).m507a(AndroidSchedulers.m453a());
        DisposableObserver<T> bVar = new DisposableObserver<T>() { // from class: com.luck.picture.lib.rxbus2.RxUtils.1
            @Override // p481f.p482a.Observer
            public void onComplete() {
                if (!isDisposed()) {
                    RxSimpleTask.this.onComplete();
                }
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onError(th);
                }
            }

            @Override // p481f.p482a.Observer
            public void onNext(T t) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onNext(t);
                }
            }
        };
        a.mo118a((Observer) bVar);
        return bVar;
    }

    /* renamed from: io */
    public static <T> void m18689io(long j, final RxSimpleTask rxSimpleTask) {
        Observable.m515a(new ObservableOnSubscribe() { // from class: e.p.a.a.i.c
            @Override // p481f.p482a.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter nVar) {
                RxUtils.m18692a(RxUtils.RxSimpleTask.this, nVar);
            }
        }).m496b(j, TimeUnit.MILLISECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new DisposableObserver<T>() { // from class: com.luck.picture.lib.rxbus2.RxUtils.3
            @Override // p481f.p482a.Observer
            public void onComplete() {
                if (!isDisposed()) {
                    RxSimpleTask.this.onComplete();
                }
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onError(th);
                }
            }

            @Override // p481f.p482a.Observer
            public void onNext(T t) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onNext(t);
                }
            }
        });
    }

    public static <T> void newThread(long j, final RxSimpleTask rxSimpleTask, final Object... objArr) {
        Observable.m515a(new ObservableOnSubscribe() { // from class: e.p.a.a.i.a
            @Override // p481f.p482a.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter nVar) {
                RxUtils.m18690b(RxUtils.RxSimpleTask.this, objArr, nVar);
            }
        }).m496b(j, TimeUnit.MILLISECONDS).m489b(Schedulers.m548c()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new DisposableObserver<T>() { // from class: com.luck.picture.lib.rxbus2.RxUtils.2
            @Override // p481f.p482a.Observer
            public void onComplete() {
                if (!isDisposed()) {
                    RxSimpleTask.this.onComplete();
                }
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onError(th);
                }
            }

            @Override // p481f.p482a.Observer
            public void onNext(T t) {
                if (!isDisposed()) {
                    RxSimpleTask.this.onNext(t);
                }
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m18692a(RxSimpleTask rxSimpleTask, ObservableEmitter nVar) throws Exception {
        Object doSth = rxSimpleTask.doSth(new Object[0]);
        if (doSth == null) {
            doSth = new Object();
        }
        nVar.onNext(doSth);
        nVar.onComplete();
    }
}
