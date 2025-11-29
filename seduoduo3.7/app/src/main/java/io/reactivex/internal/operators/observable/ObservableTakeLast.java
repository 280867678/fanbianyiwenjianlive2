package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* loaded from: classes2.dex */
public final class ObservableTakeLast<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final int f38891b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new TakeLastObserver(observer, this.f38891b));
    }

    /* loaded from: classes2.dex */
    static final class TakeLastObserver<T> extends ArrayDeque<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38892a;

        /* renamed from: b */
        public final int f38893b;

        /* renamed from: c */
        public Disposable f38894c;

        /* renamed from: d */
        public volatile boolean f38895d;

        public TakeLastObserver(Observer<? super T> observer, int i) {
            this.f38892a = observer;
            this.f38893b = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38894c, disposable)) {
                this.f38894c = disposable;
                this.f38892a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            Observer<? super T> observer = this.f38892a;
            while (!this.f38895d) {
                Object obj = (T) poll();
                if (obj != null) {
                    observer.mo118a((Observer<? super T>) obj);
                } else if (!this.f38895d) {
                    observer.mo115c();
                    return;
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38895d;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38893b == size()) {
                poll();
            }
            offer(t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38892a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38895d) {
                this.f38895d = true;
                this.f38894c.mo124a();
            }
        }
    }
}
