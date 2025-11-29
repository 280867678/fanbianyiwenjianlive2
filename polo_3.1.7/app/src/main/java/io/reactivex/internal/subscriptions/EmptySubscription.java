package io.reactivex.internal.subscriptions;

import f.a.b0.c.h;
import h.b.b;

/* loaded from: classes2.dex */
public enum EmptySubscription implements h<Object> {
    INSTANCE;

    public static void complete(b<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, b<?> bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onError(th);
    }

    @Override // h.b.c
    public void cancel() {
    }

    @Override // f.a.b0.c.k
    public void clear() {
    }

    @Override // f.a.b0.c.k
    public boolean isEmpty() {
        return true;
    }

    @Override // f.a.b0.c.k
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // f.a.b0.c.k
    public Object poll() {
        return null;
    }

    @Override // h.b.c
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // f.a.b0.c.g
    public int requestFusion(int i2) {
        return i2 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
