package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableTakeUntilCompletable extends Completable {

    /* renamed from: a */
    public final Completable f35818a;

    /* renamed from: b */
    public final CompletableSource f35819b;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(completableObserver);
        completableObserver.mo4508a(takeUntilMainObserver);
        this.f35819b.mo5750a(takeUntilMainObserver.f35821b);
        this.f35818a.mo5750a(takeUntilMainObserver);
    }

    /* loaded from: classes2.dex */
    static final class TakeUntilMainObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35820a;

        /* renamed from: b */
        public final OtherObserver f35821b = new OtherObserver(this);

        /* renamed from: c */
        public final AtomicBoolean f35822c = new AtomicBoolean();

        /* loaded from: classes2.dex */
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final TakeUntilMainObserver f35823a;

            public OtherObserver(TakeUntilMainObserver takeUntilMainObserver) {
                this.f35823a = takeUntilMainObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f35823a.m5536b();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f35823a.m5535b(th);
            }
        }

        public TakeUntilMainObserver(CompletableObserver completableObserver) {
            this.f35820a = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f35822c.compareAndSet(false, true)) {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
                DisposableHelper.m5617a(this.f35821b);
            }
        }

        /* renamed from: b */
        public void m5536b() {
            if (this.f35822c.compareAndSet(false, true)) {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
                this.f35820a.mo4503c();
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (this.f35822c.compareAndSet(false, true)) {
                DisposableHelper.m5617a(this.f35821b);
                this.f35820a.mo4503c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35822c.get();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        /* renamed from: b */
        public void m5535b(Throwable th) {
            if (this.f35822c.compareAndSet(false, true)) {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
                this.f35820a.mo4506a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35822c.compareAndSet(false, true)) {
                DisposableHelper.m5617a(this.f35821b);
                this.f35820a.mo4506a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
