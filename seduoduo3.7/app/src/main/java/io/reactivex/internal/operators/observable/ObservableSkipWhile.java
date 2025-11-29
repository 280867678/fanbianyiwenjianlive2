package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class ObservableSkipWhile<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super T> f38853b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new SkipWhileObserver(observer, this.f38853b));
    }

    /* loaded from: classes2.dex */
    static final class SkipWhileObserver<T> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38854a;

        /* renamed from: b */
        public final Predicate<? super T> f38855b;

        /* renamed from: c */
        public Disposable f38856c;

        /* renamed from: d */
        public boolean f38857d;

        public SkipWhileObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            this.f38854a = observer;
            this.f38855b = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38856c, disposable)) {
                this.f38856c = disposable;
                this.f38854a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38854a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38856c.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38856c.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38857d) {
                this.f38854a.mo118a((Observer<? super T>) t);
                return;
            }
            try {
                if (!this.f38855b.test(t)) {
                    this.f38857d = true;
                    this.f38854a.mo118a((Observer<? super T>) t);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38856c.mo124a();
                this.f38854a.mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38854a.mo117a(th);
        }
    }
}
