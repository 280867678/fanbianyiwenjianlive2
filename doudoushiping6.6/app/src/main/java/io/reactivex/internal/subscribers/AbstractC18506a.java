package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.subscribers.a */
/* loaded from: classes.dex */
public abstract class AbstractC18506a<T, R> implements AbstractC17817a<T>, AbstractC17828l<R> {

    /* renamed from: j */
    protected final AbstractC17817a<? super R> f58910j;

    /* renamed from: k */
    protected AbstractC20361d f58911k;

    /* renamed from: l */
    protected AbstractC17828l<T> f58912l;

    /* renamed from: m */
    protected boolean f58913m;

    /* renamed from: n */
    protected int f58914n;

    /* renamed from: a */
    protected boolean m16602a() {
        return true;
    }

    /* renamed from: b */
    protected void m16599b() {
    }

    public AbstractC18506a(AbstractC17817a<? super R> aVar) {
        this.f58910j = aVar;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public final void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f58911k, dVar)) {
            this.f58911k = dVar;
            if (dVar instanceof AbstractC17828l) {
                this.f58912l = (AbstractC17828l) dVar;
            }
            if (m16602a()) {
                this.f58910j.onSubscribe(this);
                m16599b();
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (this.f58913m) {
            C17793a.m17090a(th);
            return;
        }
        this.f58913m = true;
        this.f58910j.onError(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16600a(Throwable th) {
        C17797a.m17024b(th);
        this.f58911k.cancel();
        onError(th);
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f58913m) {
            this.f58913m = true;
            this.f58910j.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m16601a(int i) {
        AbstractC17828l<T> lVar = this.f58912l;
        if (lVar == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = lVar.requestFusion(i);
        if (requestFusion != 0) {
            this.f58914n = requestFusion;
        }
        return requestFusion;
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        this.f58911k.request(j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        this.f58911k.cancel();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return this.f58912l.isEmpty();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
        this.f58912l.clear();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean offer(R r, R r2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
