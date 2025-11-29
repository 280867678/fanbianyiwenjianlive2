package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ObservableUsing<T, D> extends Observable<T> {

    /* renamed from: a */
    public final Callable<? extends D> f39017a;

    /* renamed from: b */
    public final Function<? super D, ? extends ObservableSource<? extends T>> f39018b;

    /* renamed from: c */
    public final Consumer<? super D> f39019c;

    /* renamed from: d */
    public final boolean f39020d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        try {
            D call = this.f39017a.call();
            try {
                ObservableSource<? extends T> apply = this.f39018b.apply(call);
                ObjectHelper.m5573a(apply, "The sourceSupplier returned a null ObservableSource");
                apply.mo4970a(new UsingObserver(observer, call, this.f39019c, this.f39020d));
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                try {
                    this.f39019c.accept(call);
                    EmptyDisposable.m5606a(th, observer);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    EmptyDisposable.m5606a(new CompositeException(th, th2), observer);
                }
            }
        } catch (Throwable th3) {
            Exceptions.m5628b(th3);
            EmptyDisposable.m5606a(th3, observer);
        }
    }

    /* loaded from: classes2.dex */
    static final class UsingObserver<T, D> extends AtomicBoolean implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f39021a;

        /* renamed from: b */
        public final D f39022b;

        /* renamed from: c */
        public final Consumer<? super D> f39023c;

        /* renamed from: d */
        public final boolean f39024d;

        /* renamed from: e */
        public Disposable f39025e;

        public UsingObserver(Observer<? super T> observer, D d, Consumer<? super D> consumer, boolean z) {
            this.f39021a = observer;
            this.f39022b = d;
            this.f39023c = consumer;
            this.f39024d = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39025e, disposable)) {
                this.f39025e = disposable;
                this.f39021a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m4917b() {
            if (compareAndSet(false, true)) {
                try {
                    this.f39023c.accept((D) this.f39022b);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f39024d) {
                if (compareAndSet(false, true)) {
                    try {
                        this.f39023c.accept((D) this.f39022b);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f39021a.mo117a(th);
                        return;
                    }
                }
                this.f39025e.mo124a();
                this.f39021a.mo115c();
                return;
            }
            this.f39021a.mo115c();
            this.f39025e.mo124a();
            m4917b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f39021a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f39024d) {
                if (compareAndSet(false, true)) {
                    try {
                        this.f39023c.accept((D) this.f39022b);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                this.f39025e.mo124a();
                this.f39021a.mo117a(th);
                return;
            }
            this.f39021a.mo117a(th);
            this.f39025e.mo124a();
            m4917b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            m4917b();
            this.f39025e.mo124a();
        }
    }
}
