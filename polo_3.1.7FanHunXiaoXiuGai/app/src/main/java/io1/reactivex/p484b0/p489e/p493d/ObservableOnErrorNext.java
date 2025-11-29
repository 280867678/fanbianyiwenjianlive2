package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.e.d.q */
/* loaded from: classes2.dex */
public final class ObservableOnErrorNext<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super Throwable, ? extends ObservableSource<? extends T>> f20645c;

    /* renamed from: d */
    public final boolean f20646d;

    /* compiled from: ObservableOnErrorNext.java */
    /* renamed from: f.a.b0.e.d.q$a */
    /* loaded from: classes2.dex */
    public static final class C6182a<T> implements Observer<T> {

        /* renamed from: b */
        public final Observer<? super T> f20647b;

        /* renamed from: c */
        public final Function<? super Throwable, ? extends ObservableSource<? extends T>> f20648c;

        /* renamed from: d */
        public final boolean f20649d;

        /* renamed from: e */
        public final SequentialDisposable f20650e = new SequentialDisposable();

        /* renamed from: f */
        public boolean f20651f;

        /* renamed from: g */
        public boolean f20652g;

        public C6182a(Observer<? super T> rVar, Function<? super Throwable, ? extends ObservableSource<? extends T>> hVar, boolean z) {
            this.f20647b = rVar;
            this.f20648c = hVar;
            this.f20649d = z;
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.f20652g) {
                this.f20652g = true;
                this.f20651f = true;
                this.f20647b.onComplete();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (!this.f20651f) {
                this.f20651f = true;
                if (!this.f20649d || (th instanceof Exception)) {
                    try {
                        ObservableSource pVar = (ObservableSource) this.f20648c.apply(th);
                        if (pVar == null) {
                            NullPointerException nullPointerException = new NullPointerException("Observable is null");
                            nullPointerException.initCause(th);
                            this.f20647b.onError(nullPointerException);
                            return;
                        }
                        pVar.mo118a(this);
                    } catch (Throwable th2) {
                        Exceptions.m440b(th2);
                        this.f20647b.onError(new CompositeException(th, th2));
                    }
                } else {
                    this.f20647b.onError(th);
                }
            } else if (this.f20652g) {
                RxJavaPlugins.m586b(th);
            } else {
                this.f20647b.onError(th);
            }
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.f20652g) {
                this.f20647b.onNext(t);
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            this.f20650e.replace(bVar);
        }
    }

    public ObservableOnErrorNext(ObservableSource<T> pVar, Function<? super Throwable, ? extends ObservableSource<? extends T>> hVar, boolean z) {
        super(pVar);
        this.f20645c = hVar;
        this.f20646d = z;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        C6182a aVar = new C6182a(rVar, this.f20645c, this.f20646d);
        rVar.onSubscribe(aVar.f20650e);
        this.f20595b.mo118a(aVar);
    }
}
