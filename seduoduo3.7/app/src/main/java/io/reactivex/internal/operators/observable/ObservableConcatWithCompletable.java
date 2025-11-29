package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableConcatWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final CompletableSource f38156b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new ConcatWithObserver(observer, this.f38156b));
    }

    /* loaded from: classes2.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, CompletableObserver, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38157a;

        /* renamed from: b */
        public CompletableSource f38158b;

        /* renamed from: c */
        public boolean f38159c;

        public ConcatWithObserver(Observer<? super T> observer, CompletableSource completableSource) {
            this.f38157a = observer;
            this.f38158b = completableSource;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable) && !this.f38159c) {
                this.f38157a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f38159c) {
                this.f38157a.mo115c();
                return;
            }
            this.f38159c = true;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, (Disposable) null);
            CompletableSource completableSource = this.f38158b;
            this.f38158b = null;
            completableSource.mo5750a(this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38157a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38157a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }
}
