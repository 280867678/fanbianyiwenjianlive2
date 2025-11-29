package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableError<T> extends Flowable<T> {

    /* renamed from: b */
    public final Callable<? extends Throwable> f36294b;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        Throwable th;
        try {
            Throwable call = this.f36294b.call();
            ObjectHelper.m5573a(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            Exceptions.m5628b(th);
        }
        EmptySubscription.m4718a(th, subscriber);
    }
}
