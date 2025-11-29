package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFlatMapCompletable<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super T, ? extends CompletableSource> f36329c;

    /* renamed from: d */
    public final int f36330d;

    /* renamed from: e */
    public final boolean f36331e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new FlatMapCompletableMainSubscriber(subscriber, this.f36329c, this.f36331e, this.f36330d));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapCompletableMainSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36332a;

        /* renamed from: c */
        public final Function<? super T, ? extends CompletableSource> f36334c;

        /* renamed from: d */
        public final boolean f36335d;

        /* renamed from: f */
        public final int f36337f;

        /* renamed from: g */
        public Subscription f36338g;

        /* renamed from: h */
        public volatile boolean f36339h;

        /* renamed from: b */
        public final AtomicThrowable f36333b = new AtomicThrowable();

        /* renamed from: e */
        public final CompositeDisposable f36336e = new CompositeDisposable();

        /* loaded from: classes2.dex */
        final class InnerConsumer extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            public InnerConsumer() {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                FlatMapCompletableMainSubscriber.this.m5452a(this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                FlatMapCompletableMainSubscriber.this.m5451a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapCompletableMainSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
            this.f36332a = subscriber;
            this.f36334c = function;
            this.f36335d = z;
            this.f36337f = i;
            lazySet(1);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return i & 2;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36338g, subscription)) {
                this.f36338g = subscription;
                this.f36332a.mo289a((Subscription) this);
                int i = this.f36337f;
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
                Throwable b = this.f36333b.m4695b();
                if (b != null) {
                    this.f36332a.mo290a(b);
                } else {
                    this.f36332a.mo288c();
                }
            } else if (this.f36337f != Integer.MAX_VALUE) {
                this.f36338g.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36339h = true;
            this.f36338g.cancel();
            this.f36336e.mo124a();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            try {
                CompletableSource apply = this.f36334c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = apply;
                getAndIncrement();
                InnerConsumer innerConsumer = new InnerConsumer();
                if (!this.f36339h && this.f36336e.mo5602b(innerConsumer)) {
                    completableSource.mo5750a(innerConsumer);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f36338g.cancel();
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f36333b.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
            } else if (!this.f36335d) {
                cancel();
                if (getAndSet(0) > 0) {
                    this.f36332a.mo290a(this.f36333b.m4695b());
                }
            } else if (decrementAndGet() == 0) {
                this.f36332a.mo290a(this.f36333b.m4695b());
            } else if (this.f36337f != Integer.MAX_VALUE) {
                this.f36338g.mo287c(1L);
            }
        }

        /* renamed from: a */
        public void m5452a(FlatMapCompletableMainSubscriber<T>.InnerConsumer innerConsumer) {
            this.f36336e.mo5601c(innerConsumer);
            mo288c();
        }

        /* renamed from: a */
        public void m5451a(FlatMapCompletableMainSubscriber<T>.InnerConsumer innerConsumer, Throwable th) {
            this.f36336e.mo5601c(innerConsumer);
            mo290a(th);
        }
    }
}
