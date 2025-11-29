package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

    /* renamed from: a */
    public final InnerQueuedSubscriberSupport<T> f39756a;

    /* renamed from: b */
    public final int f39757b;

    /* renamed from: c */
    public final int f39758c;

    /* renamed from: d */
    public volatile SimpleQueue<T> f39759d;

    /* renamed from: e */
    public volatile boolean f39760e;

    /* renamed from: f */
    public long f39761f;

    /* renamed from: g */
    public int f39762g;

    public InnerQueuedSubscriber(InnerQueuedSubscriberSupport<T> innerQueuedSubscriberSupport, int i) {
        this.f39756a = innerQueuedSubscriberSupport;
        this.f39757b = i;
        this.f39758c = i - (i >> 2);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4706a((AtomicReference<Subscription>) this, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int a = queueSubscription.mo4461a(3);
                if (a == 1) {
                    this.f39762g = a;
                    this.f39759d = queueSubscription;
                    this.f39760e = true;
                    this.f39756a.mo4733a(this);
                    return;
                } else if (a == 2) {
                    this.f39762g = a;
                    this.f39759d = queueSubscription;
                    QueueDrainHelper.m4628a(subscription, this.f39757b);
                    return;
                }
            }
            this.f39759d = QueueDrainHelper.m4634a(this.f39757b);
            QueueDrainHelper.m4628a(subscription, this.f39757b);
        }
    }

    /* renamed from: b */
    public boolean m4737b() {
        return this.f39760e;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        this.f39756a.mo4733a(this);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        SubscriptionHelper.m4709a(this);
    }

    /* renamed from: d */
    public SimpleQueue<T> m4736d() {
        return this.f39759d;
    }

    /* renamed from: e */
    public void m4735e() {
        if (this.f39762g != 1) {
            long j = this.f39761f + 1;
            if (j == this.f39758c) {
                this.f39761f = 0L;
                get().mo287c(j);
                return;
            }
            this.f39761f = j;
        }
    }

    /* renamed from: f */
    public void m4734f() {
        this.f39760e = true;
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        if (this.f39762g != 1) {
            long j2 = this.f39761f + j;
            if (j2 >= this.f39758c) {
                this.f39761f = 0L;
                get().mo287c(j2);
                return;
            }
            this.f39761f = j2;
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (this.f39762g == 0) {
            this.f39756a.mo4732a((InnerQueuedSubscriber<InnerQueuedSubscriber<T>>) this, (InnerQueuedSubscriber<T>) t);
        } else {
            this.f39756a.mo4730b();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        this.f39756a.mo4731a((InnerQueuedSubscriber) this, th);
    }
}
