package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class BasicFuseableSubscriber<T, R> implements FlowableSubscriber<T>, QueueSubscription<R> {

    /* renamed from: a */
    public final Subscriber<? super R> f39730a;

    /* renamed from: b */
    public Subscription f39731b;

    /* renamed from: c */
    public QueueSubscription<T> f39732c;

    /* renamed from: d */
    public boolean f39733d;

    /* renamed from: e */
    public int f39734e;

    public BasicFuseableSubscriber(Subscriber<? super R> subscriber) {
        this.f39730a = subscriber;
    }

    /* renamed from: a */
    public void m4742a() {
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public final void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f39731b, subscription)) {
            this.f39731b = subscription;
            if (subscription instanceof QueueSubscription) {
                this.f39732c = (QueueSubscription) subscription;
            }
            if (m4741b()) {
                this.f39730a.mo289a((Subscription) this);
                m4742a();
            }
        }
    }

    /* renamed from: b */
    public final void m4739b(Throwable th) {
        Exceptions.m5628b(th);
        this.f39731b.cancel();
        mo290a(th);
    }

    /* renamed from: b */
    public boolean m4741b() {
        return true;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39733d) {
            this.f39733d = true;
            this.f39730a.mo288c();
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f39731b.cancel();
    }

    public void clear() {
        this.f39732c.clear();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f39732c.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    /* renamed from: b */
    public final int m4740b(int i) {
        QueueSubscription<T> queueSubscription = this.f39732c;
        if (queueSubscription == null || (i & 4) != 0) {
            return 0;
        }
        int a = queueSubscription.mo4461a(i);
        if (a != 0) {
            this.f39734e = a;
        }
        return a;
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        this.f39731b.mo287c(j);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f39733d) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39733d = true;
        this.f39730a.mo290a(th);
    }
}
