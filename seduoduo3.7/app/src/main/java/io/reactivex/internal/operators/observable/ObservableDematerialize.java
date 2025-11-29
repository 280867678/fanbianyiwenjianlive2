package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableDematerialize<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends Notification<R>> f38226b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f37911a.mo4970a(new DematerializeObserver(observer, this.f38226b));
    }

    /* loaded from: classes2.dex */
    static final class DematerializeObserver<T, R> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38227a;

        /* renamed from: b */
        public final Function<? super T, ? extends Notification<R>> f38228b;

        /* renamed from: c */
        public boolean f38229c;

        /* renamed from: d */
        public Disposable f38230d;

        public DematerializeObserver(Observer<? super R> observer, Function<? super T, ? extends Notification<R>> function) {
            this.f38227a = observer;
            this.f38228b = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38230d, disposable)) {
                this.f38230d = disposable;
                this.f38227a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38229c) {
                this.f38229c = true;
                this.f38227a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38230d.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38230d.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38229c) {
                try {
                    Notification<R> apply = this.f38228b.apply(t);
                    ObjectHelper.m5573a(apply, "The selector returned a null Notification");
                    Notification<R> notification = apply;
                    if (notification.m5716e()) {
                        this.f38230d.mo124a();
                        mo117a(notification.m5719b());
                    } else if (notification.m5717d()) {
                        this.f38230d.mo124a();
                        mo115c();
                    } else {
                        this.f38227a.mo118a((Observer<? super R>) notification.m5718c());
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38230d.mo124a();
                    mo117a(th);
                }
            } else if (t instanceof Notification) {
                Notification notification2 = (Notification) t;
                if (notification2.m5716e()) {
                    RxJavaPlugins.m4582b(notification2.m5719b());
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38229c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38229c = true;
            this.f38227a.mo117a(th);
        }
    }
}
