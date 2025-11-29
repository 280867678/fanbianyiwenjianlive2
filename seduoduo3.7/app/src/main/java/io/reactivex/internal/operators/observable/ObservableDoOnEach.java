package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableDoOnEach<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Consumer<? super T> f38251b;

    /* renamed from: c */
    public final Consumer<? super Throwable> f38252c;

    /* renamed from: d */
    public final Action f38253d;

    /* renamed from: e */
    public final Action f38254e;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DoOnEachObserver(observer, this.f38251b, this.f38252c, this.f38253d, this.f38254e));
    }

    /* loaded from: classes2.dex */
    static final class DoOnEachObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38255a;

        /* renamed from: b */
        public final Consumer<? super T> f38256b;

        /* renamed from: c */
        public final Consumer<? super Throwable> f38257c;

        /* renamed from: d */
        public final Action f38258d;

        /* renamed from: e */
        public final Action f38259e;

        /* renamed from: f */
        public Disposable f38260f;

        /* renamed from: g */
        public boolean f38261g;

        public DoOnEachObserver(Observer<? super T> observer, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2) {
            this.f38255a = observer;
            this.f38256b = consumer;
            this.f38257c = consumer2;
            this.f38258d = action;
            this.f38259e = action2;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38260f, disposable)) {
                this.f38260f = disposable;
                this.f38255a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38261g) {
                try {
                    this.f38258d.run();
                    this.f38261g = true;
                    this.f38255a.mo115c();
                    try {
                        this.f38259e.run();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        RxJavaPlugins.m4582b(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    mo117a(th2);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38260f.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38260f.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38261g) {
                try {
                    this.f38256b.accept(t);
                    this.f38255a.mo118a((Observer<? super T>) t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38260f.mo124a();
                    mo117a(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38261g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38261g = true;
            try {
                this.f38257c.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f38255a.mo117a(th);
            try {
                this.f38259e.run();
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                RxJavaPlugins.m4582b(th3);
            }
        }
    }
}
