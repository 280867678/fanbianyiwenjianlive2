package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;

/* loaded from: classes2.dex */
public final class ObservableSkipUntil<T, U> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final ObservableSource<U> f38843b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
        serializedObserver.mo119a((Disposable) arrayCompositeDisposable);
        SkipUntilObserver skipUntilObserver = new SkipUntilObserver(serializedObserver, arrayCompositeDisposable);
        this.f38843b.mo4970a(new SkipUntil(arrayCompositeDisposable, skipUntilObserver, serializedObserver));
        this.f37911a.mo4970a(skipUntilObserver);
    }

    /* loaded from: classes2.dex */
    final class SkipUntil implements Observer<U> {

        /* renamed from: a */
        public final ArrayCompositeDisposable f38844a;

        /* renamed from: b */
        public final SkipUntilObserver<T> f38845b;

        /* renamed from: c */
        public final SerializedObserver<T> f38846c;

        /* renamed from: d */
        public Disposable f38847d;

        public SkipUntil(ArrayCompositeDisposable arrayCompositeDisposable, SkipUntilObserver<T> skipUntilObserver, SerializedObserver<T> serializedObserver) {
            this.f38844a = arrayCompositeDisposable;
            this.f38845b = skipUntilObserver;
            this.f38846c = serializedObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38847d, disposable)) {
                this.f38847d = disposable;
                this.f38844a.m5620a(1, disposable);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38845b.f38851d = true;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(U u) {
            this.f38847d.mo124a();
            this.f38845b.f38851d = true;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38844a.mo124a();
            this.f38846c.mo117a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class SkipUntilObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final Observer<? super T> f38848a;

        /* renamed from: b */
        public final ArrayCompositeDisposable f38849b;

        /* renamed from: c */
        public Disposable f38850c;

        /* renamed from: d */
        public volatile boolean f38851d;

        /* renamed from: e */
        public boolean f38852e;

        public SkipUntilObserver(Observer<? super T> observer, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.f38848a = observer;
            this.f38849b = arrayCompositeDisposable;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38850c, disposable)) {
                this.f38850c = disposable;
                this.f38849b.m5620a(0, disposable);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38849b.mo124a();
            this.f38848a.mo115c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38852e) {
                this.f38848a.mo118a((Observer<? super T>) t);
            } else if (this.f38851d) {
                this.f38852e = true;
                this.f38848a.mo118a((Observer<? super T>) t);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38849b.mo124a();
            this.f38848a.mo117a(th);
        }
    }
}
