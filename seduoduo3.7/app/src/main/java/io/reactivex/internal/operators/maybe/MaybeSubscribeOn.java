package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeSubscribeOn<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Scheduler f37619b;

    /* loaded from: classes2.dex */
    static final class SubscribeOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final SequentialDisposable f37620a = new SequentialDisposable();

        /* renamed from: b */
        public final MaybeObserver<? super T> f37621b;

        public SubscribeOnMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37621b = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            this.f37620a.mo124a();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37621b.mo4496c(t);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37621b.mo4497c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37621b.mo4500a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class SubscribeTask<T> implements Runnable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37622a;

        /* renamed from: b */
        public final MaybeSource<T> f37623b;

        public SubscribeTask(MaybeObserver<? super T> maybeObserver, MaybeSource<T> maybeSource) {
            this.f37622a = maybeObserver;
            this.f37623b = maybeSource;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37623b.mo5723a(this.f37622a);
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(maybeObserver);
        maybeObserver.mo4502a(subscribeOnMaybeObserver);
        subscribeOnMaybeObserver.f37620a.m5600a(this.f37619b.mo4751a(new SubscribeTask(subscribeOnMaybeObserver, this.f37375a)));
    }
}
