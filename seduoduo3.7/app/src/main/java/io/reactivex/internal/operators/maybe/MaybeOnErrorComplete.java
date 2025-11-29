package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class MaybeOnErrorComplete<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super Throwable> f37595b;

    /* loaded from: classes2.dex */
    static final class OnErrorCompleteMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37596a;

        /* renamed from: b */
        public final Predicate<? super Throwable> f37597b;

        /* renamed from: c */
        public Disposable f37598c;

        public OnErrorCompleteMaybeObserver(MaybeObserver<? super T> maybeObserver, Predicate<? super Throwable> predicate) {
            this.f37596a = maybeObserver;
            this.f37597b = predicate;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37598c, disposable)) {
                this.f37598c = disposable;
                this.f37596a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37596a.mo4496c(t);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37598c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37596a.mo4497c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            try {
                if (this.f37597b.test(th)) {
                    this.f37596a.mo4497c();
                } else {
                    this.f37596a.mo4500a(th);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f37596a.mo4500a(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37598c.mo124a();
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new OnErrorCompleteMaybeObserver(maybeObserver, this.f37595b));
    }
}
