package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class CompletableMerge extends Completable {

    /* renamed from: a */
    public final Publisher<? extends CompletableSource> f35767a;

    /* renamed from: b */
    public final int f35768b;

    /* renamed from: c */
    public final boolean f35769c;

    /* loaded from: classes2.dex */
    static final class CompletableMergeSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35770a;

        /* renamed from: b */
        public final int f35771b;

        /* renamed from: c */
        public final boolean f35772c;

        /* renamed from: f */
        public Subscription f35775f;

        /* renamed from: e */
        public final CompositeDisposable f35774e = new CompositeDisposable();

        /* renamed from: d */
        public final AtomicThrowable f35773d = new AtomicThrowable();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class MergeInnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            public MergeInnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                CompletableMergeSubscriber.this.m5540a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                CompletableMergeSubscriber.this.m5539a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public CompletableMergeSubscriber(CompletableObserver completableObserver, int i, boolean z) {
            this.f35770a = completableObserver;
            this.f35771b = i;
            this.f35772c = z;
            lazySet(1);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (decrementAndGet() != 0) {
                return;
            }
            if (this.f35773d.get() != null) {
                this.f35770a.mo4506a(this.f35773d.m4695b());
            } else {
                this.f35770a.mo4503c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35774e.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35775f.cancel();
            this.f35774e.mo124a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35775f, subscription)) {
                this.f35775f = subscription;
                this.f35770a.mo4508a(this);
                int i = this.f35771b;
                if (i == Integer.MAX_VALUE) {
                    subscription.mo287c(Long.MAX_VALUE);
                } else {
                    subscription.mo287c(i);
                }
            }
        }

        /* renamed from: a */
        public void mo291a(CompletableSource completableSource) {
            getAndIncrement();
            MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
            this.f35774e.mo5602b(mergeInnerObserver);
            completableSource.mo5750a(mergeInnerObserver);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f35772c) {
                this.f35774e.mo124a();
                if (!this.f35773d.m4696a(th)) {
                    RxJavaPlugins.m4582b(th);
                } else if (getAndSet(0) > 0) {
                    this.f35770a.mo4506a(this.f35773d.m4695b());
                }
            } else if (!this.f35773d.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (decrementAndGet() == 0) {
                this.f35770a.mo4506a(this.f35773d.m4695b());
            }
        }

        /* renamed from: a */
        public void m5539a(MergeInnerObserver mergeInnerObserver, Throwable th) {
            this.f35774e.mo5601c(mergeInnerObserver);
            if (!this.f35772c) {
                this.f35775f.cancel();
                this.f35774e.mo124a();
                if (!this.f35773d.m4696a(th)) {
                    RxJavaPlugins.m4582b(th);
                } else if (getAndSet(0) > 0) {
                    this.f35770a.mo4506a(this.f35773d.m4695b());
                }
            } else if (!this.f35773d.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (decrementAndGet() == 0) {
                this.f35770a.mo4506a(this.f35773d.m4695b());
            } else if (this.f35771b != Integer.MAX_VALUE) {
                this.f35775f.mo287c(1L);
            }
        }

        /* renamed from: a */
        public void m5540a(MergeInnerObserver mergeInnerObserver) {
            this.f35774e.mo5601c(mergeInnerObserver);
            if (decrementAndGet() == 0) {
                Throwable th = this.f35773d.get();
                if (th != null) {
                    this.f35770a.mo4506a(th);
                } else {
                    this.f35770a.mo4503c();
                }
            } else if (this.f35771b != Integer.MAX_VALUE) {
                this.f35775f.mo287c(1L);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35767a.mo292a(new CompletableMergeSubscriber(completableObserver, this.f35768b, this.f35769c));
    }
}
