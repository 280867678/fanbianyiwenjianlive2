package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class SingleDoFinally<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39419a;

    /* renamed from: b */
    public final Action f39420b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39419a.mo5655a(new DoFinallyObserver(singleObserver, this.f39420b));
    }

    /* loaded from: classes2.dex */
    static final class DoFinallyObserver<T> extends AtomicInteger implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39421a;

        /* renamed from: b */
        public final Action f39422b;

        /* renamed from: c */
        public Disposable f39423c;

        public DoFinallyObserver(SingleObserver<? super T> singleObserver, Action action) {
            this.f39421a = singleObserver;
            this.f39422b = action;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39423c, disposable)) {
                this.f39423c = disposable;
                this.f39421a.mo4477a(this);
            }
        }

        /* renamed from: b */
        public void m4836b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f39422b.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39421a.mo4472c(t);
            m4836b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39423c.mo123d();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39421a.mo4475a(th);
            m4836b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39423c.mo124a();
            m4836b();
        }
    }
}
