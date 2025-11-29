package io.reactivex.internal.subscribers;

import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.subscribers.d */
/* loaded from: classes3.dex */
public final class C18509d<T> extends AbstractC18508c<T> {
    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (this.f58920a == null) {
            this.f58920a = t;
            this.f58922c.cancel();
            countDown();
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (this.f58920a == null) {
            this.f58921b = th;
        } else {
            C17793a.m17090a(th);
        }
        countDown();
    }
}
