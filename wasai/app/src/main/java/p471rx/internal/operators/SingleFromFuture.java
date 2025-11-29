package p471rx.internal.operators;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p471rx.Single;
import p471rx.SingleSubscriber;
import p471rx.exceptions.Exceptions;
import p471rx.subscriptions.Subscriptions;

/* renamed from: rx.internal.operators.SingleFromFuture */
/* loaded from: classes2.dex */
public final class SingleFromFuture<T> implements Single.OnSubscribe<T> {
    final Future<? extends T> future;
    final long timeout;
    final TimeUnit unit;

    @Override // p471rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((SingleSubscriber) ((SingleSubscriber) obj));
    }

    public SingleFromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.future = future;
        this.timeout = j;
        this.unit = timeUnit;
    }

    public void call(SingleSubscriber<? super T> singleSubscriber) {
        Object obj;
        Future<? extends T> future = this.future;
        singleSubscriber.add(Subscriptions.from(future));
        try {
            if (this.timeout == 0) {
                obj = (Object) future.get();
            } else {
                obj = (Object) future.get(this.timeout, this.unit);
            }
            singleSubscriber.onSuccess(obj);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            singleSubscriber.onError(th);
        }
    }
}
