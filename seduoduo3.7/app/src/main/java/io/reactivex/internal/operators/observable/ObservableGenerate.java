package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableGenerate<T, S> extends Observable<T> {

    /* renamed from: a */
    public final Callable<S> f38387a;

    /* renamed from: b */
    public final BiFunction<S, Emitter<T>, S> f38388b;

    /* renamed from: c */
    public final Consumer<? super S> f38389c;

    /* loaded from: classes2.dex */
    static final class GeneratorDisposable<T, S> implements Emitter<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38390a;

        /* renamed from: b */
        public final BiFunction<S, ? super Emitter<T>, S> f38391b;

        /* renamed from: c */
        public final Consumer<? super S> f38392c;

        /* renamed from: d */
        public S f38393d;

        /* renamed from: e */
        public volatile boolean f38394e;

        /* renamed from: f */
        public boolean f38395f;

        /* renamed from: g */
        public boolean f38396g;

        public GeneratorDisposable(Observer<? super T> observer, BiFunction<S, ? super Emitter<T>, S> biFunction, Consumer<? super S> consumer, S s) {
            this.f38390a = observer;
            this.f38391b = biFunction;
            this.f38392c = consumer;
            this.f38393d = s;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38394e = true;
        }

        /* renamed from: b */
        public void m5048b() {
            S s = this.f38393d;
            if (this.f38394e) {
                this.f38393d = null;
                m5047b(s);
                return;
            }
            BiFunction<S, ? super Emitter<T>, S> biFunction = this.f38391b;
            while (!this.f38394e) {
                this.f38396g = false;
                try {
                    s = biFunction.apply(s, this);
                    if (this.f38395f) {
                        this.f38394e = true;
                        this.f38393d = null;
                        m5047b(s);
                        return;
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38393d = null;
                    this.f38394e = true;
                    mo5049a(th);
                    m5047b(s);
                    return;
                }
            }
            this.f38393d = null;
            m5047b(s);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38394e;
        }

        @Override // io.reactivex.Emitter
        /* renamed from: a */
        public void mo5049a(Throwable th) {
            if (this.f38395f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f38395f = true;
            this.f38390a.mo117a(th);
        }

        /* renamed from: b */
        public final void m5047b(S s) {
            try {
                this.f38392c.accept(s);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        try {
            GeneratorDisposable generatorDisposable = new GeneratorDisposable(observer, this.f38388b, this.f38389c, this.f38387a.call());
            observer.mo119a((Disposable) generatorDisposable);
            generatorDisposable.m5048b();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }
}
