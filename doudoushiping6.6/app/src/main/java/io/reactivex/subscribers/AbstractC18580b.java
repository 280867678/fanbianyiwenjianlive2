package io.reactivex.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18525f;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.subscribers.b */
/* loaded from: classes.dex */
public abstract class AbstractC18580b<T> implements AbstractC17789b, AbstractC18541o<T> {

    /* renamed from: f */
    final AtomicReference<AbstractC20361d> f59196f = new AtomicReference<>();

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public final void onSubscribe(AbstractC20361d dVar) {
        if (C18525f.m16564a(this.f59196f, dVar, getClass())) {
            m15548c();
        }
    }

    /* renamed from: c */
    protected void m15548c() {
        this.f59196f.get().request(Long.MAX_VALUE);
    }

    /* renamed from: a */
    protected final void m15549a(long j) {
        this.f59196f.get().request(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final void m15547d() {
        dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.f59196f.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        SubscriptionHelper.cancel(this.f59196f);
    }
}
