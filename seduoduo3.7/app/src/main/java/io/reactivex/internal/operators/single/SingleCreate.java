package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class SingleCreate<T> extends Single<T> {

    /* renamed from: a */
    public final SingleOnSubscribe<T> f39370a;

    public SingleCreate(SingleOnSubscribe<T> singleOnSubscribe) {
        this.f39370a = singleOnSubscribe;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        Emitter emitter = new Emitter(singleObserver);
        singleObserver.mo4477a(emitter);
        try {
            this.f39370a.mo5657a(emitter);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            emitter.m4839b(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class Emitter<T> extends AtomicReference<Disposable> implements SingleEmitter<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39371a;

        public Emitter(SingleObserver<? super T> singleObserver) {
            this.f39371a = singleObserver;
        }

        @Override // io.reactivex.SingleEmitter
        /* renamed from: a */
        public boolean mo4840a(Throwable th) {
            Disposable andSet;
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || (andSet = getAndSet(disposableHelper)) == DisposableHelper.DISPOSED) {
                return false;
            }
            try {
                this.f39371a.mo4475a(th);
            } finally {
                if (andSet != null) {
                    andSet.mo124a();
                }
            }
        }

        /* renamed from: b */
        public void m4839b(Throwable th) {
            if (!mo4840a(th)) {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.SingleEmitter
        /* renamed from: c */
        public void mo4838c(T t) {
            Disposable andSet;
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper && (andSet = getAndSet(disposableHelper)) != DisposableHelper.DISPOSED) {
                try {
                    if (t == null) {
                        this.f39371a.mo4475a(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } else {
                        this.f39371a.mo4472c(t);
                    }
                    if (andSet != null) {
                        andSet.mo124a();
                    }
                } catch (Throwable th) {
                    if (andSet != null) {
                        andSet.mo124a();
                    }
                    throw th;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", Emitter.class.getSimpleName(), super.toString());
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }
}
