package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDebounceTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36179c;

    /* renamed from: d */
    public final TimeUnit f36180d;

    /* renamed from: e */
    public final Scheduler f36181e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {

        /* renamed from: a */
        public final T f36182a;

        /* renamed from: b */
        public final long f36183b;

        /* renamed from: c */
        public final DebounceTimedSubscriber<T> f36184c;

        /* renamed from: d */
        public final AtomicBoolean f36185d = new AtomicBoolean();

        public DebounceEmitter(T t, long j, DebounceTimedSubscriber<T> debounceTimedSubscriber) {
            this.f36182a = t;
            this.f36183b = j;
            this.f36184c = debounceTimedSubscriber;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        /* renamed from: b */
        public void m5471b() {
            if (this.f36185d.compareAndSet(false, true)) {
                this.f36184c.m5470a(this.f36183b, this.f36182a, this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            m5471b();
        }

        /* renamed from: a */
        public void m5472a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new DebounceTimedSubscriber(new SerializedSubscriber(subscriber), this.f36179c, this.f36180d, this.f36181e.mo4526b()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36186a;

        /* renamed from: b */
        public final long f36187b;

        /* renamed from: c */
        public final TimeUnit f36188c;

        /* renamed from: d */
        public final Scheduler.Worker f36189d;

        /* renamed from: e */
        public Subscription f36190e;

        /* renamed from: f */
        public Disposable f36191f;

        /* renamed from: g */
        public volatile long f36192g;

        /* renamed from: h */
        public boolean f36193h;

        public DebounceTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f36186a = subscriber;
            this.f36187b = j;
            this.f36188c = timeUnit;
            this.f36189d = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36190e, subscription)) {
                this.f36190e = subscription;
                this.f36186a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36193h) {
                this.f36193h = true;
                Disposable disposable = this.f36191f;
                if (disposable != null) {
                    disposable.mo124a();
                }
                DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
                if (debounceEmitter != null) {
                    debounceEmitter.m5471b();
                }
                this.f36186a.mo288c();
                this.f36189d.mo124a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36190e.cancel();
            this.f36189d.mo124a();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36193h) {
                long j = this.f36192g + 1;
                this.f36192g = j;
                Disposable disposable = this.f36191f;
                if (disposable != null) {
                    disposable.mo124a();
                }
                DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
                this.f36191f = debounceEmitter;
                debounceEmitter.m5472a(this.f36189d.mo4524a(debounceEmitter, this.f36187b, this.f36188c));
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this, j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36193h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36193h = true;
            Disposable disposable = this.f36191f;
            if (disposable != null) {
                disposable.mo124a();
            }
            this.f36186a.mo290a(th);
            this.f36189d.mo124a();
        }

        /* renamed from: a */
        public void m5470a(long j, T t, DebounceEmitter<T> debounceEmitter) {
            if (j != this.f36192g) {
                return;
            }
            if (get() != 0) {
                this.f36186a.mo291a((Subscriber<? super T>) t);
                BackpressureHelper.m4690c(this, 1L);
                debounceEmitter.mo124a();
                return;
            }
            cancel();
            this.f36186a.mo290a((Throwable) new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }
    }
}
