package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFromCallable<T> extends Flowable<T> implements Callable<T> {

    /* renamed from: b */
    public final Callable<? extends T> f36406b;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.mo289a((Subscription) deferredScalarSubscription);
        try {
            T call = this.f36406b.call();
            ObjectHelper.m5573a((Object) call, "The callable returned a null value");
            deferredScalarSubscription.m4720d(call);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            if (deferredScalarSubscription.m4721d()) {
                RxJavaPlugins.m4582b(th);
            } else {
                subscriber.mo290a(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        T call = this.f36406b.call();
        ObjectHelper.m5573a((Object) call, "The callable returned a null value");
        return call;
    }
}
