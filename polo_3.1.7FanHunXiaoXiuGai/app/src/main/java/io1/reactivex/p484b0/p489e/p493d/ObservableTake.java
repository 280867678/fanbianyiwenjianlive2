package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.e.d.w */
/* loaded from: classes2.dex */
public final class ObservableTake<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f20668c;

    /* compiled from: ObservableTake.java */
    /* renamed from: f.a.b0.e.d.w$a */
    /* loaded from: classes2.dex */
    public static final class C6186a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super T> f20669b;

        /* renamed from: c */
        public boolean f20670c;

        /* renamed from: d */
        public Disposable f20671d;

        /* renamed from: e */
        public long f20672e;

        public C6186a(Observer<? super T> rVar, long j) {
            this.f20669b = rVar;
            this.f20672e = j;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20671d.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20671d.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.f20670c) {
                this.f20670c = true;
                this.f20671d.dispose();
                this.f20669b.onComplete();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.f20670c) {
                RxJavaPlugins.m586b(th);
                return;
            }
            this.f20670c = true;
            this.f20671d.dispose();
            this.f20669b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.f20670c) {
                long j = this.f20672e;
                this.f20672e = j - 1;
                if (j > 0) {
                    boolean z = this.f20672e == 0;
                    this.f20669b.onNext(t);
                    if (z) {
                        onComplete();
                    }
                }
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20671d, bVar)) {
                this.f20671d = bVar;
                if (this.f20672e == 0) {
                    this.f20670c = true;
                    bVar.dispose();
                    EmptyDisposable.complete(this.f20669b);
                    return;
                }
                this.f20669b.onSubscribe(this);
            }
        }
    }

    public ObservableTake(ObservableSource<T> pVar, long j) {
        super(pVar);
        this.f20668c = j;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6186a(rVar, this.f20668c));
    }
}
