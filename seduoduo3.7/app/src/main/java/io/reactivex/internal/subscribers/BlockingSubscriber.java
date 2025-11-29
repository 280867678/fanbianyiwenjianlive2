package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class BlockingSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

    /* renamed from: a */
    public static final Object f39739a = new Object();

    /* renamed from: b */
    public final Queue<Object> f39740b;

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4706a((AtomicReference<Subscription>) this, subscription)) {
            this.f39740b.offer(NotificationLite.m4658a((Subscription) this));
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        this.f39740b.offer(NotificationLite.m4654c());
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (SubscriptionHelper.m4709a(this)) {
            this.f39740b.offer(f39739a);
        }
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        get().mo287c(j);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        Queue<Object> queue = this.f39740b;
        NotificationLite.m4651e(t);
        queue.offer(t);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        this.f39740b.offer(NotificationLite.m4659a(th));
    }
}
