package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.p484b0.p497i.HalfSerializer;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public class StrictSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, AbstractC6273c {
    public static final long serialVersionUID = -4945028590049415624L;
    public volatile boolean done;
    public final Subscriber<? super T> downstream;
    public final AtomicThrowable error = new AtomicThrowable();
    public final AtomicLong requested = new AtomicLong();
    public final AtomicReference<AbstractC6273c> upstream = new AtomicReference<>();
    public final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(Subscriber<? super T> bVar) {
        this.downstream = bVar;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onComplete() {
        this.done = true;
        HalfSerializer.m616a(this.downstream, this, this.error);
    }

    @Override // p522h.p534b.Subscriber
    public void onError(Throwable th) {
        this.done = true;
        HalfSerializer.m617a((Subscriber<?>) this.downstream, th, (AtomicInteger) this, this.error);
    }

    @Override // p522h.p534b.Subscriber
    public void onNext(T t) {
        HalfSerializer.m618a(this.downstream, t, this, this.error);
    }

    @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
    public void onSubscribe(AbstractC6273c cVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, cVar);
            return;
        }
        cVar.cancel();
        cancel();
        onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
            return;
        }
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }
}
