package io.reactivex.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18525f;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.subscribers.a */
/* loaded from: classes.dex */
public abstract class AbstractC18579a<T> implements AbstractC18541o<T> {

    /* renamed from: a */
    private AbstractC20361d f59195a;

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public final void onSubscribe(AbstractC20361d dVar) {
        if (C18525f.m16563a(this.f59195a, dVar, getClass())) {
            this.f59195a = dVar;
            m15550c();
        }
    }

    /* renamed from: a */
    protected final void m15552a(long j) {
        AbstractC20361d dVar = this.f59195a;
        if (dVar != null) {
            dVar.request(j);
        }
    }

    /* renamed from: b */
    protected final void m15551b() {
        AbstractC20361d dVar = this.f59195a;
        this.f59195a = SubscriptionHelper.CANCELLED;
        dVar.cancel();
    }

    /* renamed from: c */
    protected void m15550c() {
        m15552a(Long.MAX_VALUE);
    }
}
