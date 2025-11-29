package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements FlowableSubscriber<T>, Subscription, Disposable {

    /* renamed from: i */
    public final Subscriber<? super T> f40135i;

    /* renamed from: j */
    public volatile boolean f40136j;

    /* renamed from: k */
    public final AtomicReference<Subscription> f40137k;

    /* renamed from: l */
    public final AtomicLong f40138l;

    /* renamed from: m */
    public QueueSubscription<T> f40139m;

    /* loaded from: classes2.dex */
    enum EmptySubscriber implements FlowableSubscriber<Object> {
        INSTANCE;

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
        }
    }

    public TestSubscriber() {
        this(EmptySubscriber.INSTANCE, Long.MAX_VALUE);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        this.f39844e = Thread.currentThread();
        if (subscription == null) {
            this.f39842c.add(new NullPointerException("onSubscribe received a null Subscription"));
        } else if (!this.f40137k.compareAndSet(null, subscription)) {
            subscription.cancel();
            if (this.f40137k.get() != SubscriptionHelper.CANCELLED) {
                this.f39842c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + subscription));
            }
        } else {
            int i = this.f39846g;
            if (i != 0 && (subscription instanceof QueueSubscription)) {
                this.f40139m = (QueueSubscription) subscription;
                int a = this.f40139m.mo4461a(i);
                this.f39847h = a;
                if (a == 1) {
                    this.f39845f = true;
                    this.f39844e = Thread.currentThread();
                    while (true) {
                        try {
                            T poll = this.f40139m.poll();
                            if (poll != null) {
                                this.f39841b.add(poll);
                            } else {
                                this.f39843d++;
                                return;
                            }
                        } catch (Throwable th) {
                            this.f39842c.add(th);
                            return;
                        }
                    }
                }
            }
            this.f40135i.mo289a(subscription);
            long andSet = this.f40138l.getAndSet(0L);
            if (andSet != 0) {
                subscription.mo287c(andSet);
            }
            m4451b();
        }
    }

    /* renamed from: b */
    public void m4451b() {
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39845f) {
            this.f39845f = true;
            if (this.f40137k.get() == null) {
                this.f39842c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f39844e = Thread.currentThread();
            this.f39843d++;
            this.f40135i.mo288c();
        } finally {
            this.f39840a.countDown();
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (!this.f40136j) {
            this.f40136j = true;
            SubscriptionHelper.m4709a(this.f40137k);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f40136j;
    }

    public TestSubscriber(Subscriber<? super T> subscriber, long j) {
        if (j >= 0) {
            this.f40135i = subscriber;
            this.f40137k = new AtomicReference<>();
            this.f40138l = new AtomicLong(j);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public final void mo287c(long j) {
        SubscriptionHelper.m4708a(this.f40137k, this.f40138l, j);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!this.f39845f) {
            this.f39845f = true;
            if (this.f40137k.get() == null) {
                this.f39842c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f39844e = Thread.currentThread();
        if (this.f39847h == 2) {
            while (true) {
                try {
                    T poll = this.f40139m.poll();
                    if (poll != null) {
                        this.f39841b.add(poll);
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    this.f39842c.add(th);
                    this.f40139m.cancel();
                    return;
                }
            }
        } else {
            this.f39841b.add(t);
            if (t == null) {
                this.f39842c.add(new NullPointerException("onNext received a null value"));
            }
            this.f40135i.mo291a((Subscriber<? super T>) t);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (!this.f39845f) {
            this.f39845f = true;
            if (this.f40137k.get() == null) {
                this.f39842c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f39844e = Thread.currentThread();
            this.f39842c.add(th);
            if (th == null) {
                this.f39842c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.f40135i.mo290a(th);
        } finally {
            this.f39840a.countDown();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        cancel();
    }
}
