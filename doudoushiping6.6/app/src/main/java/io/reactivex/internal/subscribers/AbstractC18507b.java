package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.subscribers.b */
/* loaded from: classes.dex */
public abstract class AbstractC18507b<T, R> implements AbstractC17828l<R>, AbstractC18541o<T> {

    /* renamed from: j */
    protected final AbstractC20360c<? super R> f58915j;

    /* renamed from: k */
    protected AbstractC20361d f58916k;

    /* renamed from: l */
    protected AbstractC17828l<T> f58917l;

    /* renamed from: m */
    protected boolean f58918m;

    /* renamed from: n */
    protected int f58919n;

    /* renamed from: a */
    protected boolean m16598a() {
        return true;
    }

    /* renamed from: b */
    protected void m16595b() {
    }

    public AbstractC18507b(AbstractC20360c<? super R> cVar) {
        this.f58915j = cVar;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public final void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f58916k, dVar)) {
            this.f58916k = dVar;
            if (dVar instanceof AbstractC17828l) {
                this.f58917l = (AbstractC17828l) dVar;
            }
            if (m16598a()) {
                this.f58915j.onSubscribe(this);
                m16595b();
            }
        }
    }

    public void onError(Throwable th) {
        if (this.f58918m) {
            C17793a.m17090a(th);
            return;
        }
        this.f58918m = true;
        this.f58915j.onError(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16596a(Throwable th) {
        C17797a.m17024b(th);
        this.f58916k.cancel();
        onError(th);
    }

    public void onComplete() {
        if (!this.f58918m) {
            this.f58918m = true;
            this.f58915j.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m16597a(int i) {
        AbstractC17828l<T> lVar = this.f58917l;
        if (lVar == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = lVar.requestFusion(i);
        if (requestFusion != 0) {
            this.f58919n = requestFusion;
        }
        return requestFusion;
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        this.f58916k.request(j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        this.f58916k.cancel();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return this.f58917l.isEmpty();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
        this.f58917l.clear();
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
