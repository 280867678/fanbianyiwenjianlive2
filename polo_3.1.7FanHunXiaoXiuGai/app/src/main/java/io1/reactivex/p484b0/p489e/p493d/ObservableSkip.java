package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.DisposableHelper;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.b0.e.d.v */
/* loaded from: classes2.dex */
public final class ObservableSkip<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f20664c;

    /* compiled from: ObservableSkip.java */
    /* renamed from: f.a.b0.e.d.v$a */
    /* loaded from: classes2.dex */
    public static final class C6185a<T> implements Observer<T>, Disposable {

        /* renamed from: b */
        public final Observer<? super T> f20665b;

        /* renamed from: c */
        public long f20666c;

        /* renamed from: d */
        public Disposable f20667d;

        public C6185a(Observer<? super T> rVar, long j) {
            this.f20665b = rVar;
            this.f20666c = j;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.f20667d.dispose();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20667d.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f20665b.onComplete();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f20665b.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            long j = this.f20666c;
            if (j != 0) {
                this.f20666c = j - 1;
            } else {
                this.f20665b.onNext(t);
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.f20667d, bVar)) {
                this.f20667d = bVar;
                this.f20665b.onSubscribe(this);
            }
        }
    }

    public ObservableSkip(ObservableSource<T> pVar, long j) {
        super(pVar);
        this.f20664c = j;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new C6185a(rVar, this.f20664c));
    }
}
