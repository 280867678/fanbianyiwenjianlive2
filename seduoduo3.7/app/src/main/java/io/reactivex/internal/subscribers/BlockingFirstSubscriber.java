package io.reactivex.internal.subscribers;

import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class BlockingFirstSubscriber<T> extends BlockingBaseSubscriber<T> {
    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (this.f39735a == null) {
            this.f39735a = t;
            this.f39737c.cancel();
            countDown();
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f39735a == null) {
            this.f39736b = th;
        } else {
            RxJavaPlugins.m4582b(th);
        }
        countDown();
    }
}
