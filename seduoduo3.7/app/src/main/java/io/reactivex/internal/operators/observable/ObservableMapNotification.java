package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableMapNotification<T, R> extends AbstractObservableWithUpstream<T, ObservableSource<? extends R>> {

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<? extends R>> f38531b;

    /* renamed from: c */
    public final Function<? super Throwable, ? extends ObservableSource<? extends R>> f38532c;

    /* renamed from: d */
    public final Callable<? extends ObservableSource<? extends R>> f38533d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super ObservableSource<? extends R>> observer) {
        this.f37911a.mo4970a(new MapNotificationObserver(observer, this.f38531b, this.f38532c, this.f38533d));
    }

    /* loaded from: classes2.dex */
    static final class MapNotificationObserver<T, R> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super ObservableSource<? extends R>> f38534a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f38535b;

        /* renamed from: c */
        public final Function<? super Throwable, ? extends ObservableSource<? extends R>> f38536c;

        /* renamed from: d */
        public final Callable<? extends ObservableSource<? extends R>> f38537d;

        /* renamed from: e */
        public Disposable f38538e;

        public MapNotificationObserver(Observer<? super ObservableSource<? extends R>> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, Function<? super Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable) {
            this.f38534a = observer;
            this.f38535b = function;
            this.f38536c = function2;
            this.f38537d = callable;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38538e, disposable)) {
                this.f38538e = disposable;
                this.f38534a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            try {
                ObservableSource<? extends R> call = this.f38537d.call();
                ObjectHelper.m5573a(call, "The onComplete ObservableSource returned is null");
                this.f38534a.mo118a((Observer<? super ObservableSource<? extends R>>) call);
                this.f38534a.mo115c();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38534a.mo117a(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38538e.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38538e.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            try {
                ObservableSource<? extends R> apply = this.f38535b.apply(t);
                ObjectHelper.m5573a(apply, "The onNext ObservableSource returned is null");
                this.f38534a.mo118a((Observer<? super ObservableSource<? extends R>>) apply);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38534a.mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            try {
                ObservableSource<? extends R> apply = this.f38536c.apply(th);
                ObjectHelper.m5573a(apply, "The onError ObservableSource returned is null");
                this.f38534a.mo118a((Observer<? super ObservableSource<? extends R>>) apply);
                this.f38534a.mo115c();
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f38534a.mo117a((Throwable) new CompositeException(th, th2));
            }
        }
    }
}
