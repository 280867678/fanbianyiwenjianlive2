package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeObserveOn<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Scheduler f37590b;

    /* loaded from: classes2.dex */
    static final class ObserveOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37591a;

        /* renamed from: b */
        public final Scheduler f37592b;

        /* renamed from: c */
        public T f37593c;

        /* renamed from: d */
        public Throwable f37594d;

        public ObserveOnMaybeObserver(MaybeObserver<? super T> maybeObserver, Scheduler scheduler) {
            this.f37591a = maybeObserver;
            this.f37592b = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37593c = t;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f37592b.mo4751a(this));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f37594d;
            if (th != null) {
                this.f37594d = null;
                this.f37591a.mo4500a(th);
                return;
            }
            T t = this.f37593c;
            if (t != null) {
                this.f37593c = null;
                this.f37591a.mo4496c(t);
                return;
            }
            this.f37591a.mo4497c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f37591a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f37592b.mo4751a(this));
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37594d = th;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f37592b.mo4751a(this));
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new ObserveOnMaybeObserver(maybeObserver, this.f37590b));
    }
}
