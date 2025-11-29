package io1.reactivex.p484b0.p489e.p491b;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io1.reactivex.Flowable;
import io1.reactivex.p484b0.p487c.ScalarCallable;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.e */
/* loaded from: classes2.dex */
public final class FlowableEmpty extends Flowable<Object> implements ScalarCallable<Object> {

    /* renamed from: c */
    public static final Flowable<Object> f20584c = new FlowableEmpty();

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super Object> bVar) {
        EmptySubscription.complete(bVar);
    }

    @Override // p481f.p482a.p484b0.p487c.ScalarCallable, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
