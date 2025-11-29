package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public class StrictSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
    private static final long serialVersionUID = -4945028590049415624L;
    final AbstractC20360c<? super T> actual;
    volatile boolean done;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();

    /* renamed from: s */
    final AtomicReference<AbstractC20361d> f58909s = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(AbstractC20360c<? super T> cVar) {
        this.actual = cVar;
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
            return;
        }
        SubscriptionHelper.deferredRequest(this.f58909s, this.requested, j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.f58909s);
        }
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (this.once.compareAndSet(false, true)) {
            this.actual.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.f58909s, this.requested, dVar);
            return;
        }
        dVar.cancel();
        cancel();
        onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        C18526g.m16559a(this.actual, t, this, this.error);
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        this.done = true;
        C18526g.m16558a((AbstractC20360c<?>) this.actual, th, (AtomicInteger) this, this.error);
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        this.done = true;
        C18526g.m16557a(this.actual, this, this.error);
    }
}
