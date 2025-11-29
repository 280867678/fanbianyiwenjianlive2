package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFromFuture<T> extends Flowable<T> {

    /* renamed from: b */
    public final Future<? extends T> f36407b;

    /* renamed from: c */
    public final long f36408c;

    /* renamed from: d */
    public final TimeUnit f36409d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.mo289a((Subscription) deferredScalarSubscription);
        try {
            T t = this.f36409d != null ? this.f36407b.get(this.f36408c, this.f36409d) : this.f36407b.get();
            if (t == null) {
                subscriber.mo290a((Throwable) new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.m4720d(t);
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            if (!deferredScalarSubscription.m4721d()) {
                subscriber.mo290a(th);
            }
        }
    }
}
