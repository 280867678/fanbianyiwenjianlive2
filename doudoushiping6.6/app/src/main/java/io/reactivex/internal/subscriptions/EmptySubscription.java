package io.reactivex.internal.subscriptions;

import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17828l;
import org.p551b.AbstractC20360c;

/* loaded from: classes.dex */
public enum EmptySubscription implements AbstractC17828l<Object> {
    INSTANCE;

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    @AbstractC17759f
    public Object poll() {
        return null;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17827k
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    public static void error(Throwable th, AbstractC20360c<?> cVar) {
        cVar.onSubscribe(INSTANCE);
        cVar.onError(th);
    }

    public static void complete(AbstractC20360c<?> cVar) {
        cVar.onSubscribe(INSTANCE);
        cVar.onComplete();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
