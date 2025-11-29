package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableOnErrorNext<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super Throwable, ? extends ObservableSource<? extends T>> f38586b;

    /* renamed from: c */
    public final boolean f38587c;

    /* loaded from: classes2.dex */
    static final class OnErrorNextObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38588a;

        /* renamed from: b */
        public final Function<? super Throwable, ? extends ObservableSource<? extends T>> f38589b;

        /* renamed from: c */
        public final boolean f38590c;

        /* renamed from: d */
        public final SequentialDisposable f38591d = new SequentialDisposable();

        /* renamed from: e */
        public boolean f38592e;

        /* renamed from: f */
        public boolean f38593f;

        public OnErrorNextObserver(Observer<? super T> observer, Function<? super Throwable, ? extends ObservableSource<? extends T>> function, boolean z) {
            this.f38588a = observer;
            this.f38589b = function;
            this.f38590c = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38591d.m5600a(disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38593f) {
                this.f38593f = true;
                this.f38592e = true;
                this.f38588a.mo115c();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38593f) {
                this.f38588a.mo118a((Observer<? super T>) t);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f38592e) {
                this.f38592e = true;
                if (!this.f38590c || (th instanceof Exception)) {
                    try {
                        ObservableSource<? extends T> apply = this.f38589b.apply(th);
                        if (apply == null) {
                            NullPointerException nullPointerException = new NullPointerException("Observable is null");
                            nullPointerException.initCause(th);
                            this.f38588a.mo117a((Throwable) nullPointerException);
                            return;
                        }
                        apply.mo4970a(this);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        this.f38588a.mo117a((Throwable) new CompositeException(th, th2));
                    }
                } else {
                    this.f38588a.mo117a(th);
                }
            } else if (this.f38593f) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f38588a.mo117a(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        OnErrorNextObserver onErrorNextObserver = new OnErrorNextObserver(observer, this.f38586b, this.f38587c);
        observer.mo119a((Disposable) onErrorNextObserver.f38591d);
        this.f37911a.mo4970a(onErrorNextObserver);
    }
}
