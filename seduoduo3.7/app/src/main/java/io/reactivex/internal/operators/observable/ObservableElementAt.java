package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class ObservableElementAt<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38264b;

    /* renamed from: c */
    public final T f38265c;

    /* renamed from: d */
    public final boolean f38266d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new ElementAtObserver(observer, this.f38264b, this.f38265c, this.f38266d));
    }

    /* loaded from: classes2.dex */
    static final class ElementAtObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38267a;

        /* renamed from: b */
        public final long f38268b;

        /* renamed from: c */
        public final T f38269c;

        /* renamed from: d */
        public final boolean f38270d;

        /* renamed from: e */
        public Disposable f38271e;

        /* renamed from: f */
        public long f38272f;

        /* renamed from: g */
        public boolean f38273g;

        public ElementAtObserver(Observer<? super T> observer, long j, T t, boolean z) {
            this.f38267a = observer;
            this.f38268b = j;
            this.f38269c = t;
            this.f38270d = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38271e, disposable)) {
                this.f38271e = disposable;
                this.f38267a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38273g) {
                this.f38273g = true;
                T t = this.f38269c;
                if (t != null || !this.f38270d) {
                    if (t != null) {
                        this.f38267a.mo118a((Observer<? super T>) t);
                    }
                    this.f38267a.mo115c();
                    return;
                }
                this.f38267a.mo117a((Throwable) new NoSuchElementException());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38271e.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38271e.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38273g) {
                long j = this.f38272f;
                if (j == this.f38268b) {
                    this.f38273g = true;
                    this.f38271e.mo124a();
                    this.f38267a.mo118a((Observer<? super T>) t);
                    this.f38267a.mo115c();
                    return;
                }
                this.f38272f = j + 1;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38273g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38273g = true;
            this.f38267a.mo117a(th);
        }
    }
}
