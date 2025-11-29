package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleObserveOn<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39520a;

    /* renamed from: b */
    public final Scheduler f39521b;

    public SingleObserveOn(SingleSource<T> singleSource, Scheduler scheduler) {
        this.f39520a = singleSource;
        this.f39521b = scheduler;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39520a.mo5655a(new ObserveOnSingleObserver(singleObserver, this.f39521b));
    }

    /* loaded from: classes2.dex */
    static final class ObserveOnSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39522a;

        /* renamed from: b */
        public final Scheduler f39523b;

        /* renamed from: c */
        public T f39524c;

        /* renamed from: d */
        public Throwable f39525d;

        public ObserveOnSingleObserver(SingleObserver<? super T> singleObserver, Scheduler scheduler) {
            this.f39522a = singleObserver;
            this.f39523b = scheduler;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f39522a.mo4477a(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39524c = t;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f39523b.mo4751a(this));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f39525d;
            if (th != null) {
                this.f39522a.mo4475a(th);
            } else {
                this.f39522a.mo4472c((T) this.f39524c);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39525d = th;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f39523b.mo4751a(this));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }
}
