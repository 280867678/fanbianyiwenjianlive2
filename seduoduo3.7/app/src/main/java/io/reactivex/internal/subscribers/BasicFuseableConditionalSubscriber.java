package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class BasicFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, QueueSubscription<R> {

    /* renamed from: a */
    public final ConditionalSubscriber<? super R> f39725a;

    /* renamed from: b */
    public Subscription f39726b;

    /* renamed from: c */
    public QueueSubscription<T> f39727c;

    /* renamed from: d */
    public boolean f39728d;

    /* renamed from: e */
    public int f39729e;

    public BasicFuseableConditionalSubscriber(ConditionalSubscriber<? super R> conditionalSubscriber) {
        this.f39725a = conditionalSubscriber;
    }

    /* renamed from: a */
    public void m4746a() {
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public final void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f39726b, subscription)) {
            this.f39726b = subscription;
            if (subscription instanceof QueueSubscription) {
                this.f39727c = (QueueSubscription) subscription;
            }
            if (m4745b()) {
                this.f39725a.mo289a((Subscription) this);
                m4746a();
            }
        }
    }

    /* renamed from: b */
    public final void m4743b(Throwable th) {
        Exceptions.m5628b(th);
        this.f39726b.cancel();
        mo290a(th);
    }

    /* renamed from: b */
    public boolean m4745b() {
        return true;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39728d) {
            this.f39728d = true;
            this.f39725a.mo288c();
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f39726b.cancel();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.f39727c.clear();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f39727c.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    /* renamed from: b */
    public final int m4744b(int i) {
        QueueSubscription<T> queueSubscription = this.f39727c;
        if (queueSubscription == null || (i & 4) != 0) {
            return 0;
        }
        int a = queueSubscription.mo4461a(i);
        if (a != 0) {
            this.f39729e = a;
        }
        return a;
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        this.f39726b.mo287c(j);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f39728d) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39728d = true;
        this.f39725a.mo290a(th);
    }
}
