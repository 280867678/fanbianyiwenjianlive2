package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeDelay<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final long f37427b;

    /* renamed from: c */
    public final TimeUnit f37428c;

    /* renamed from: d */
    public final Scheduler f37429d;

    /* loaded from: classes2.dex */
    static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37430a;

        /* renamed from: b */
        public final long f37431b;

        /* renamed from: c */
        public final TimeUnit f37432c;

        /* renamed from: d */
        public final Scheduler f37433d;

        /* renamed from: e */
        public T f37434e;

        /* renamed from: f */
        public Throwable f37435f;

        public DelayMaybeObserver(MaybeObserver<? super T> maybeObserver, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f37430a = maybeObserver;
            this.f37431b = j;
            this.f37432c = timeUnit;
            this.f37433d = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        /* renamed from: b */
        public void m5230b() {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f37433d.mo4750a(this, this.f37431b, this.f37432c));
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37434e = t;
            m5230b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f37435f;
            if (th != null) {
                this.f37430a.mo4500a(th);
                return;
            }
            T t = this.f37434e;
            if (t != null) {
                this.f37430a.mo4496c(t);
            } else {
                this.f37430a.mo4497c();
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f37430a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            m5230b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37435f = th;
            m5230b();
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new DelayMaybeObserver(maybeObserver, this.f37427b, this.f37428c, this.f37429d));
    }
}
