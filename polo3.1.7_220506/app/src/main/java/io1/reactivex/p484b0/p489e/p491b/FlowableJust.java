package io1.reactivex.p484b0.p489e.p491b;

import io.reactivex.internal.subscriptions.ScalarSubscription;
import io1.reactivex.Flowable;
import io1.reactivex.p484b0.p487c.ScalarCallable;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.h */
/* loaded from: classes2.dex */
public final class FlowableJust<T> extends Flowable<T> implements ScalarCallable<T> {

    /* renamed from: c */
    public final T f20591c;

    public FlowableJust(T t) {
        this.f20591c = t;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        bVar.onSubscribe(new ScalarSubscription(bVar, this.f20591c));
    }

    @Override // p481f.p482a.p484b0.p487c.ScalarCallable, java.util.concurrent.Callable
    public T call() {
        return this.f20591c;
    }
}
