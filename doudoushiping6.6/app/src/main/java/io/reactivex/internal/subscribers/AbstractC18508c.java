package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.subscribers.c */
/* loaded from: classes3.dex */
public abstract class AbstractC18508c<T> extends CountDownLatch implements AbstractC18541o<T> {

    /* renamed from: a */
    T f58920a;

    /* renamed from: b */
    Throwable f58921b;

    /* renamed from: c */
    AbstractC20361d f58922c;

    /* renamed from: d */
    volatile boolean f58923d;

    public AbstractC18508c() {
        super(1);
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public final void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f58922c, dVar)) {
            this.f58922c = dVar;
            if (!this.f58923d) {
                dVar.request(Long.MAX_VALUE);
                if (this.f58923d) {
                    this.f58922c = SubscriptionHelper.CANCELLED;
                    dVar.cancel();
                }
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public final void onComplete() {
        countDown();
    }

    /* renamed from: a */
    public final T m16594a() {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                await();
            } catch (InterruptedException e) {
                AbstractC20361d dVar = this.f58922c;
                this.f58922c = SubscriptionHelper.CANCELLED;
                if (dVar != null) {
                    dVar.cancel();
                }
                throw ExceptionHelper.m16589a(e);
            }
        }
        Throwable th = this.f58921b;
        if (th == null) {
            return this.f58920a;
        }
        throw ExceptionHelper.m16589a(th);
    }
}
