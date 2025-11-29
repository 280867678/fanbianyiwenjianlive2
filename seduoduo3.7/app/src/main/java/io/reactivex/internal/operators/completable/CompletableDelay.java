package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableDelay extends Completable {

    /* renamed from: a */
    public final CompletableSource f35719a;

    /* renamed from: b */
    public final long f35720b;

    /* renamed from: c */
    public final TimeUnit f35721c;

    /* renamed from: d */
    public final Scheduler f35722d;

    /* renamed from: e */
    public final boolean f35723e;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35719a.mo5750a(new Delay(completableObserver, this.f35720b, this.f35721c, this.f35722d, this.f35723e));
    }

    /* loaded from: classes2.dex */
    static final class Delay extends AtomicReference<Disposable> implements CompletableObserver, Runnable, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35724a;

        /* renamed from: b */
        public final long f35725b;

        /* renamed from: c */
        public final TimeUnit f35726c;

        /* renamed from: d */
        public final Scheduler f35727d;

        /* renamed from: e */
        public final boolean f35728e;

        /* renamed from: f */
        public Throwable f35729f;

        public Delay(CompletableObserver completableObserver, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
            this.f35724a = completableObserver;
            this.f35725b = j;
            this.f35726c = timeUnit;
            this.f35727d = scheduler;
            this.f35728e = z;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f35724a.mo4508a(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f35727d.mo4750a(this, this.f35725b, this.f35726c));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f35729f;
            this.f35729f = null;
            if (th != null) {
                this.f35724a.mo4506a(th);
            } else {
                this.f35724a.mo4503c();
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35729f = th;
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, this.f35727d.mo4750a(this, this.f35728e ? this.f35725b : 0L, this.f35726c));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }
}
