package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDebounce<T, U> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<U>> f36167c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new DebounceSubscriber(new SerializedSubscriber(subscriber), this.f36167c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DebounceSubscriber<T, U> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36168a;

        /* renamed from: b */
        public final Function<? super T, ? extends Publisher<U>> f36169b;

        /* renamed from: c */
        public Subscription f36170c;

        /* renamed from: d */
        public final AtomicReference<Disposable> f36171d = new AtomicReference<>();

        /* renamed from: e */
        public volatile long f36172e;

        /* renamed from: f */
        public boolean f36173f;

        public DebounceSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends Publisher<U>> function) {
            this.f36168a = subscriber;
            this.f36169b = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36170c, subscription)) {
                this.f36170c = subscription;
                this.f36168a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36173f) {
                this.f36173f = true;
                Disposable disposable = this.f36171d.get();
                if (!DisposableHelper.m5619a(disposable)) {
                    ((DebounceInnerSubscriber) disposable).m5473h();
                    DisposableHelper.m5617a(this.f36171d);
                    this.f36168a.mo288c();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36170c.cancel();
            DisposableHelper.m5617a(this.f36171d);
        }

        /* loaded from: classes2.dex */
        static final class DebounceInnerSubscriber<T, U> extends DisposableSubscriber<U> {

            /* renamed from: b */
            public final DebounceSubscriber<T, U> f36174b;

            /* renamed from: c */
            public final long f36175c;

            /* renamed from: d */
            public final T f36176d;

            /* renamed from: e */
            public boolean f36177e;

            /* renamed from: f */
            public final AtomicBoolean f36178f = new AtomicBoolean();

            public DebounceInnerSubscriber(DebounceSubscriber<T, U> debounceSubscriber, long j, T t) {
                this.f36174b = debounceSubscriber;
                this.f36175c = j;
                this.f36176d = t;
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo291a(U u) {
                if (!this.f36177e) {
                    this.f36177e = true;
                    m4458f();
                    m5473h();
                }
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: c */
            public void mo288c() {
                if (!this.f36177e) {
                    this.f36177e = true;
                    m5473h();
                }
            }

            /* renamed from: h */
            public void m5473h() {
                if (this.f36178f.compareAndSet(false, true)) {
                    this.f36174b.m5474a(this.f36175c, this.f36176d);
                }
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo290a(Throwable th) {
                if (this.f36177e) {
                    RxJavaPlugins.m4582b(th);
                    return;
                }
                this.f36177e = true;
                this.f36174b.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36173f) {
                long j = this.f36172e + 1;
                this.f36172e = j;
                Disposable disposable = this.f36171d.get();
                if (disposable != null) {
                    disposable.mo124a();
                }
                try {
                    Publisher<U> apply = this.f36169b.apply(t);
                    ObjectHelper.m5573a(apply, "The publisher supplied is null");
                    Publisher<U> publisher = apply;
                    DebounceInnerSubscriber debounceInnerSubscriber = new DebounceInnerSubscriber(this, j, t);
                    if (this.f36171d.compareAndSet(disposable, debounceInnerSubscriber)) {
                        publisher.mo292a(debounceInnerSubscriber);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    this.f36168a.mo290a(th);
                }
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
            DisposableHelper.m5617a(this.f36171d);
            this.f36168a.mo290a(th);
        }

        /* renamed from: a */
        public void m5474a(long j, T t) {
            if (j != this.f36172e) {
                return;
            }
            if (get() != 0) {
                this.f36168a.mo291a((Subscriber<? super T>) t);
                BackpressureHelper.m4690c(this, 1L);
                return;
            }
            cancel();
            this.f36168a.mo290a((Throwable) new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }
    }
}
