package io.reactivex.internal.operators.flowable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFlatMapCompletableCompletable<T> extends Completable implements FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36340a;

    /* renamed from: b */
    public final Function<? super T, ? extends CompletableSource> f36341b;

    /* renamed from: c */
    public final int f36342c;

    /* renamed from: d */
    public final boolean f36343d;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f36340a.m5745a((FlowableSubscriber) new FlatMapCompletableMainSubscriber(completableObserver, this.f36341b, this.f36343d, this.f36342c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapCompletableMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f36344a;

        /* renamed from: c */
        public final Function<? super T, ? extends CompletableSource> f36346c;

        /* renamed from: d */
        public final boolean f36347d;

        /* renamed from: f */
        public final int f36349f;

        /* renamed from: g */
        public Subscription f36350g;

        /* renamed from: h */
        public volatile boolean f36351h;

        /* renamed from: b */
        public final AtomicThrowable f36345b = new AtomicThrowable();

        /* renamed from: e */
        public final CompositeDisposable f36348e = new CompositeDisposable();

        /* loaded from: classes2.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            public InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                FlatMapCompletableMainSubscriber.this.m5450a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                FlatMapCompletableMainSubscriber.this.m5449a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapCompletableMainSubscriber(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
            this.f36344a = completableObserver;
            this.f36346c = function;
            this.f36347d = z;
            this.f36349f = i;
            lazySet(1);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36350g, subscription)) {
                this.f36350g = subscription;
                this.f36344a.mo4508a(this);
                int i = this.f36349f;
                if (i == Integer.MAX_VALUE) {
                    subscription.mo287c(Long.MAX_VALUE);
                } else {
                    subscription.mo287c(i);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (decrementAndGet() == 0) {
                Throwable b = this.f36345b.m4695b();
                if (b != null) {
                    this.f36344a.mo4506a(b);
                } else {
                    this.f36344a.mo4503c();
                }
            } else if (this.f36349f != Integer.MAX_VALUE) {
                this.f36350g.mo287c(1L);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36348e.mo123d();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            try {
                CompletableSource apply = this.f36346c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = apply;
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.f36351h && this.f36348e.mo5602b(innerObserver)) {
                    completableSource.mo5750a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f36350g.cancel();
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f36345b.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f36347d) {
                mo124a();
                if (getAndSet(0) > 0) {
                    this.f36344a.mo4506a(this.f36345b.m4695b());
                }
            } else if (decrementAndGet() == 0) {
                this.f36344a.mo4506a(this.f36345b.m4695b());
            } else if (this.f36349f != Integer.MAX_VALUE) {
                this.f36350g.mo287c(1L);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36351h = true;
            this.f36350g.cancel();
            this.f36348e.mo124a();
        }

        /* renamed from: a */
        public void m5450a(FlatMapCompletableMainSubscriber<T>.InnerObserver innerObserver) {
            this.f36348e.mo5601c(innerObserver);
            mo288c();
        }

        /* renamed from: a */
        public void m5449a(FlatMapCompletableMainSubscriber<T>.InnerObserver innerObserver, Throwable th) {
            this.f36348e.mo5601c(innerObserver);
            mo290a(th);
        }
    }
}
