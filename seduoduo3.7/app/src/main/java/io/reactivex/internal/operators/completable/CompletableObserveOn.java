package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableObserveOn extends Completable {

    /* renamed from: a */
    public final CompletableSource f35791a;

    /* renamed from: b */
    public final Scheduler f35792b;

    /* loaded from: classes2.dex */
    static final class ObserveOnCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {

        /* renamed from: a */
        public final CompletableObserver f35793a;

        /* renamed from: b */
        public final Scheduler f35794b;

        /* renamed from: c */
        public Throwable f35795c;

        public ObserveOnCompletableObserver(CompletableObserver completableObserver, Scheduler scheduler) {
            this.f35793a = completableObserver;
            this.f35794b = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f35794b.mo4751a(this));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f35795c;
            if (th != null) {
                this.f35795c = null;
                this.f35793a.mo4506a(th);
                return;
            }
            this.f35793a.mo4503c();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f35793a.mo4508a(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35795c = th;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f35794b.mo4751a(this));
        }
    }

    public CompletableObserveOn(CompletableSource completableSource, Scheduler scheduler) {
        this.f35791a = completableSource;
        this.f35792b = scheduler;
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35791a.mo5750a(new ObserveOnCompletableObserver(completableObserver, this.f35792b));
    }
}
