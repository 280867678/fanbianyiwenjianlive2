package io.reactivex.internal.subscriptions;

import io1.reactivex.p484b0.p487c.QueueSubscription;
import org1.p534b.Subscriber;

/* loaded from: classes2.dex */
public enum EmptySubscription implements QueueSubscription<Object> {
    INSTANCE;

    public static void complete(Subscriber<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, Subscriber<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onError(th);
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public Object poll() {
        return null;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // p481f.p482a.p484b0.p487c.QueueFuseable
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
