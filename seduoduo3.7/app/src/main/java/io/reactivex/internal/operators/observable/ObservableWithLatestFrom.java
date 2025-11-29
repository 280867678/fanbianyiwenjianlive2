package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableWithLatestFrom<T, U, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final BiFunction<? super T, ? super U, ? extends R> f39138b;

    /* renamed from: c */
    public final ObservableSource<? extends U> f39139c;

    /* loaded from: classes2.dex */
    static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f39140a;

        /* renamed from: b */
        public final BiFunction<? super T, ? super U, ? extends R> f39141b;

        /* renamed from: c */
        public final AtomicReference<Disposable> f39142c = new AtomicReference<>();

        /* renamed from: d */
        public final AtomicReference<Disposable> f39143d = new AtomicReference<>();

        public WithLatestFromObserver(Observer<? super R> observer, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.f39140a = observer;
            this.f39141b = biFunction;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f39142c, disposable);
        }

        /* renamed from: b */
        public boolean m4893b(Disposable disposable) {
            return DisposableHelper.m5613c(this.f39143d, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            DisposableHelper.m5617a(this.f39143d);
            this.f39140a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f39142c.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            U u = get();
            if (u != null) {
                try {
                    R apply = this.f39141b.apply(t, u);
                    ObjectHelper.m5573a(apply, "The combiner returned a null value");
                    this.f39140a.mo118a((Observer<? super R>) apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    mo124a();
                    this.f39140a.mo117a(th);
                }
            }
        }

        /* renamed from: b */
        public void m4892b(Throwable th) {
            DisposableHelper.m5617a(this.f39142c);
            this.f39140a.mo117a(th);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            DisposableHelper.m5617a(this.f39143d);
            this.f39140a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f39142c);
            DisposableHelper.m5617a(this.f39143d);
        }
    }

    /* loaded from: classes2.dex */
    final class WithLatestFromOtherObserver implements Observer<U> {

        /* renamed from: a */
        public final WithLatestFromObserver<T, U, R> f39144a;

        public WithLatestFromOtherObserver(WithLatestFromObserver<T, U, R> withLatestFromObserver) {
            this.f39144a = withLatestFromObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f39144a.m4893b(disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(U u) {
            this.f39144a.lazySet(u);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39144a.m4892b(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(serializedObserver, this.f39138b);
        serializedObserver.mo119a((Disposable) withLatestFromObserver);
        this.f39139c.mo4970a(new WithLatestFromOtherObserver(withLatestFromObserver));
        this.f37911a.mo4970a(withLatestFromObserver);
    }
}
