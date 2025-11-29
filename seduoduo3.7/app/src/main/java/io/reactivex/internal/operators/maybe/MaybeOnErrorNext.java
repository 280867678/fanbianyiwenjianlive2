package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeOnErrorNext<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super Throwable, ? extends MaybeSource<? extends T>> f37599b;

    /* renamed from: c */
    public final boolean f37600c;

    /* loaded from: classes2.dex */
    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37601a;

        /* renamed from: b */
        public final Function<? super Throwable, ? extends MaybeSource<? extends T>> f37602b;

        /* renamed from: c */
        public final boolean f37603c;

        /* loaded from: classes2.dex */
        static final class NextMaybeObserver<T> implements MaybeObserver<T> {

            /* renamed from: a */
            public final MaybeObserver<? super T> f37604a;

            /* renamed from: b */
            public final AtomicReference<Disposable> f37605b;

            public NextMaybeObserver(MaybeObserver<? super T> maybeObserver, AtomicReference<Disposable> atomicReference) {
                this.f37604a = maybeObserver;
                this.f37605b = atomicReference;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this.f37605b, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(T t) {
                this.f37604a.mo4496c(t);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37604a.mo4500a(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37604a.mo4497c();
            }
        }

        public OnErrorNextMaybeObserver(MaybeObserver<? super T> maybeObserver, Function<? super Throwable, ? extends MaybeSource<? extends T>> function, boolean z) {
            this.f37601a = maybeObserver;
            this.f37602b = function;
            this.f37603c = z;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37601a.mo4496c(t);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f37601a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37601a.mo4497c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            if (this.f37603c || (th instanceof Exception)) {
                try {
                    MaybeSource<? extends T> apply = this.f37602b.apply(th);
                    ObjectHelper.m5573a(apply, "The resumeFunction returned a null MaybeSource");
                    MaybeSource<? extends T> maybeSource = apply;
                    DisposableHelper.m5616a((AtomicReference<Disposable>) this, (Disposable) null);
                    maybeSource.mo5723a(new NextMaybeObserver(this.f37601a, this));
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f37601a.mo4500a(new CompositeException(th, th2));
                }
            } else {
                this.f37601a.mo4500a(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new OnErrorNextMaybeObserver(maybeObserver, this.f37599b, this.f37600c));
    }
}
