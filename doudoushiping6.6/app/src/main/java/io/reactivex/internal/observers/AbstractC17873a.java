package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.observers.a */
/* loaded from: classes.dex */
public abstract class AbstractC17873a<T, R> implements AbstractC17742ag<T>, AbstractC17826j<R> {

    /* renamed from: d */
    protected final AbstractC17742ag<? super R> f56509d;

    /* renamed from: g */
    protected AbstractC17789b f56510g;

    /* renamed from: h */
    protected AbstractC17826j<T> f56511h;

    /* renamed from: i */
    protected boolean f56512i;

    /* renamed from: j */
    protected int f56513j;

    /* renamed from: a */
    protected boolean m16928a() {
        return true;
    }

    /* renamed from: b */
    protected void m16925b() {
    }

    public AbstractC17873a(AbstractC17742ag<? super R> agVar) {
        this.f56509d = agVar;
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onSubscribe(AbstractC17789b bVar) {
        if (DisposableHelper.validate(this.f56510g, bVar)) {
            this.f56510g = bVar;
            if (bVar instanceof AbstractC17826j) {
                this.f56511h = (AbstractC17826j) bVar;
            }
            if (m16928a()) {
                this.f56509d.onSubscribe(this);
                m16925b();
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        if (this.f56512i) {
            C17793a.m17090a(th);
            return;
        }
        this.f56512i = true;
        this.f56509d.onError(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16926a(Throwable th) {
        C17797a.m17024b(th);
        this.f56510g.dispose();
        onError(th);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f56512i) {
            this.f56512i = true;
            this.f56509d.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m16927a(int i) {
        AbstractC17826j<T> jVar = this.f56511h;
        if (jVar == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = jVar.requestFusion(i);
        if (requestFusion != 0) {
            this.f56513j = requestFusion;
        }
        return requestFusion;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        this.f56510g.dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f56510g.isDisposed();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return this.f56511h.isEmpty();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
        this.f56511h.clear();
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
