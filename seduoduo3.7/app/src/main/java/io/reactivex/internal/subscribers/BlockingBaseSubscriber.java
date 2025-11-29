package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class BlockingBaseSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T> {

    /* renamed from: a */
    public T f39735a;

    /* renamed from: b */
    public Throwable f39736b;

    /* renamed from: c */
    public Subscription f39737c;

    /* renamed from: d */
    public volatile boolean f39738d;

    public BlockingBaseSubscriber() {
        super(1);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public final void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f39737c, subscription)) {
            this.f39737c = subscription;
            if (!this.f39738d) {
                subscription.mo287c(Long.MAX_VALUE);
                if (this.f39738d) {
                    this.f39737c = SubscriptionHelper.CANCELLED;
                    subscription.cancel();
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public final void mo288c() {
        countDown();
    }

    /* renamed from: a */
    public final T m4738a() {
        if (getCount() != 0) {
            try {
                BlockingHelper.m4688a();
                await();
            } catch (InterruptedException e) {
                Subscription subscription = this.f39737c;
                this.f39737c = SubscriptionHelper.CANCELLED;
                if (subscription != null) {
                    subscription.cancel();
                }
                throw ExceptionHelper.m4673b(e);
            }
        }
        Throwable th = this.f39736b;
        if (th == null) {
            return this.f39735a;
        }
        throw ExceptionHelper.m4673b(th);
    }
}
