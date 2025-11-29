package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class SingleEquals<T> extends Single<Boolean> {

    /* renamed from: a */
    public final SingleSource<? extends T> f39445a;

    /* renamed from: b */
    public final SingleSource<? extends T> f39446b;

    /* loaded from: classes2.dex */
    static class InnerObserver<T> implements SingleObserver<T> {

        /* renamed from: a */
        public final int f39447a;

        /* renamed from: b */
        public final CompositeDisposable f39448b;

        /* renamed from: c */
        public final Object[] f39449c;

        /* renamed from: d */
        public final SingleObserver<? super Boolean> f39450d;

        /* renamed from: e */
        public final AtomicInteger f39451e;

        public InnerObserver(int i, CompositeDisposable compositeDisposable, Object[] objArr, SingleObserver<? super Boolean> singleObserver, AtomicInteger atomicInteger) {
            this.f39447a = i;
            this.f39448b = compositeDisposable;
            this.f39449c = objArr;
            this.f39450d = singleObserver;
            this.f39451e = atomicInteger;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39448b.mo5602b(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39449c[this.f39447a] = t;
            if (this.f39451e.incrementAndGet() == 2) {
                SingleObserver<? super Boolean> singleObserver = this.f39450d;
                Object[] objArr = this.f39449c;
                singleObserver.mo4472c(Boolean.valueOf(ObjectHelper.m5574a(objArr[0], objArr[1])));
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            int i;
            do {
                i = this.f39451e.get();
                if (i >= 2) {
                    RxJavaPlugins.m4582b(th);
                    return;
                }
            } while (!this.f39451e.compareAndSet(i, 2));
            this.f39448b.mo124a();
            this.f39450d.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.mo4477a(compositeDisposable);
        this.f39445a.mo5655a(new InnerObserver(0, compositeDisposable, objArr, singleObserver, atomicInteger));
        this.f39446b.mo5655a(new InnerObserver(1, compositeDisposable, objArr, singleObserver, atomicInteger));
    }
}
