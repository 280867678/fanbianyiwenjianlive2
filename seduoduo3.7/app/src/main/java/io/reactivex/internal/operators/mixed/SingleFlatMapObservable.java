package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleFlatMapObservable<T, R> extends Observable<R> {

    /* renamed from: a */
    public final SingleSource<T> f37907a;

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<? extends R>> f37908b;

    /* loaded from: classes2.dex */
    static final class FlatMapObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>, SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f37909a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f37910b;

        public FlatMapObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function) {
            this.f37909a = observer;
            this.f37910b = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(R r) {
            this.f37909a.mo118a((Observer<? super R>) r);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37909a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f37909a.mo117a(th);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                ObservableSource<? extends R> apply = this.f37910b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                apply.mo4970a(this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37909a.mo117a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(observer, this.f37908b);
        observer.mo119a((Disposable) flatMapObserver);
        this.f37907a.mo5655a(flatMapObserver);
    }
}
