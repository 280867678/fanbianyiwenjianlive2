package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class CompletableTimeout extends Completable {

    /* renamed from: a */
    public final CompletableSource f35824a;

    /* renamed from: b */
    public final long f35825b;

    /* renamed from: c */
    public final TimeUnit f35826c;

    /* renamed from: d */
    public final Scheduler f35827d;

    /* renamed from: e */
    public final CompletableSource f35828e;

    /* loaded from: classes2.dex */
    final class DisposeTask implements Runnable {

        /* renamed from: a */
        public final AtomicBoolean f35829a;

        /* renamed from: b */
        public final CompositeDisposable f35830b;

        /* renamed from: c */
        public final CompletableObserver f35831c;

        /* loaded from: classes2.dex */
        final class DisposeObserver implements CompletableObserver {
            public DisposeObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposeTask.this.f35830b.mo5602b(disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                DisposeTask.this.f35830b.mo124a();
                DisposeTask.this.f35831c.mo4503c();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                DisposeTask.this.f35830b.mo124a();
                DisposeTask.this.f35831c.mo4506a(th);
            }
        }

        public DisposeTask(AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, CompletableObserver completableObserver) {
            this.f35829a = atomicBoolean;
            this.f35830b = compositeDisposable;
            this.f35831c = completableObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f35829a.compareAndSet(false, true)) {
                this.f35830b.m5644b();
                CompletableTimeout completableTimeout = CompletableTimeout.this;
                CompletableSource completableSource = completableTimeout.f35828e;
                if (completableSource == null) {
                    this.f35831c.mo4506a(new TimeoutException(ExceptionHelper.m4677a(completableTimeout.f35825b, completableTimeout.f35826c)));
                } else {
                    completableSource.mo5750a(new DisposeObserver());
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeOutObserver implements CompletableObserver {

        /* renamed from: a */
        public final CompositeDisposable f35832a;

        /* renamed from: b */
        public final AtomicBoolean f35833b;

        /* renamed from: c */
        public final CompletableObserver f35834c;

        public TimeOutObserver(CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean, CompletableObserver completableObserver) {
            this.f35832a = compositeDisposable;
            this.f35833b = atomicBoolean;
            this.f35834c = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35832a.mo5602b(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (this.f35833b.compareAndSet(false, true)) {
                this.f35832a.mo124a();
                this.f35834c.mo4503c();
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35833b.compareAndSet(false, true)) {
                this.f35832a.mo124a();
                this.f35834c.mo4506a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo4508a(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        compositeDisposable.mo5602b(this.f35827d.mo4750a(new DisposeTask(atomicBoolean, compositeDisposable, completableObserver), this.f35825b, this.f35826c));
        this.f35824a.mo5750a(new TimeOutObserver(compositeDisposable, atomicBoolean, completableObserver));
    }
}
