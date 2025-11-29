package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.e.d.r */
/* loaded from: classes2.dex */
public final class ObservableOnErrorReturn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super Throwable, ? extends T> f20653c;

    /* compiled from: ObservableOnErrorReturn.java */
    /* renamed from: f.a.b0.e.d.r$a */
    /* loaded from: classes2.dex */
    public static final class C6183a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super T> f20654b;

        /* renamed from: c */
        public final Function<? super Throwable, ? extends T> f20655c;

        /* renamed from: d */
        public Disposable f20656d;

        public C6183a(Observer<? super T> rVar, Function<? super Throwable, ? extends T> hVar) {
            this.f20654b = rVar;
            this.f20655c = hVar;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20656d.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20656d.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f20654b.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            try {
                Object apply = this.f20655c.apply(th);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.f20654b.onError(nullPointerException);
                    return;
                }
                this.f20654b.onNext(apply);
                this.f20654b.onComplete();
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                this.f20654b.onError(new CompositeException(th, th2));
            }
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.f20654b.onNext(t);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20656d, bVar)) {
                this.f20656d = bVar;
                this.f20654b.onSubscribe(this);
            }
        }
    }

    public ObservableOnErrorReturn(ObservableSource<T> pVar, Function<? super Throwable, ? extends T> hVar) {
        super(pVar);
        this.f20653c = hVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6183a(rVar, this.f20653c));
    }
}
