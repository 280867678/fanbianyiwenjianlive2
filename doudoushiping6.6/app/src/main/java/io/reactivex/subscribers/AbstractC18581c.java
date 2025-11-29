package io.reactivex.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.C17833b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18525f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.subscribers.c */
/* loaded from: classes.dex */
public abstract class AbstractC18581c<T> implements AbstractC17789b, AbstractC18541o<T> {

    /* renamed from: a */
    private final AtomicReference<AbstractC20361d> f59197a = new AtomicReference<>();

    /* renamed from: b */
    private final C17833b f59198b = new C17833b();

    /* renamed from: c */
    private final AtomicLong f59199c = new AtomicLong();

    /* renamed from: a */
    public final void m15544a(AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "resource is null");
        this.f59198b.mo16997a(bVar);
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public final void onSubscribe(AbstractC20361d dVar) {
        if (C18525f.m16564a(this.f59197a, dVar, getClass())) {
            long andSet = this.f59199c.getAndSet(0L);
            if (andSet != 0) {
                dVar.request(andSet);
            }
            m15546a();
        }
    }

    /* renamed from: a */
    protected void m15546a() {
        m15545a(Long.MAX_VALUE);
    }

    /* renamed from: a */
    protected final void m15545a(long j) {
        SubscriptionHelper.deferredRequest(this.f59197a, this.f59199c, j);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        if (SubscriptionHelper.cancel(this.f59197a)) {
            this.f59198b.dispose();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return SubscriptionHelper.isCancelled(this.f59197a.get());
    }
}
