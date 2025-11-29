package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AbstractC18532m;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.C18533n;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.subscribers.h */
/* loaded from: classes.dex */
public abstract class AbstractC18513h<T, U, V> extends C18517l implements AbstractC18532m<U, V>, AbstractC18541o<T> {

    /* renamed from: n */
    protected final AbstractC20360c<? super V> f58927n;

    /* renamed from: o */
    protected final AbstractC17830n<U> f58928o;

    /* renamed from: p */
    protected volatile boolean f58929p;

    /* renamed from: q */
    protected volatile boolean f58930q;

    /* renamed from: r */
    protected Throwable f58931r;

    /* renamed from: a */
    public boolean mo16535a(AbstractC20360c<? super V> cVar, U u) {
        return false;
    }

    public AbstractC18513h(AbstractC20360c<? super V> cVar, AbstractC17830n<U> nVar) {
        this.f58927n = cVar;
        this.f58928o = nVar;
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: c */
    public final boolean mo16534c() {
        return this.f58929p;
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: d */
    public final boolean mo16533d() {
        return this.f58930q;
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: e */
    public final boolean mo16532e() {
        return this.f58978am.getAndIncrement() == 0;
    }

    /* renamed from: f */
    public final boolean m16590f() {
        return this.f58978am.get() == 0 && this.f58978am.compareAndSet(0, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16593a(U u, boolean z, AbstractC17789b bVar) {
        AbstractC20360c<? super V> cVar = this.f58927n;
        AbstractC17830n<U> nVar = this.f58928o;
        if (m16590f()) {
            long j = this.f58962W.get();
            if (j != 0) {
                if (mo16535a(cVar, u) && j != Long.MAX_VALUE) {
                    mo16536a(1L);
                }
                if (mo16537a(-1) == 0) {
                    return;
                }
            } else {
                bVar.dispose();
                cVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            nVar.offer(u);
            if (!mo16532e()) {
                return;
            }
        }
        C18533n.m16525a(nVar, cVar, z, bVar, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m16591b(U u, boolean z, AbstractC17789b bVar) {
        AbstractC20360c<? super V> cVar = this.f58927n;
        AbstractC17830n<U> nVar = this.f58928o;
        if (m16590f()) {
            long j = this.f58962W.get();
            if (j == 0) {
                this.f58929p = true;
                bVar.dispose();
                cVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (nVar.isEmpty()) {
                if (mo16535a(cVar, u) && j != Long.MAX_VALUE) {
                    mo16536a(1L);
                }
                if (mo16537a(-1) == 0) {
                    return;
                }
            } else {
                nVar.offer(u);
            }
        } else {
            nVar.offer(u);
            if (!mo16532e()) {
                return;
            }
        }
        C18533n.m16525a(nVar, cVar, z, bVar, this);
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: g */
    public final Throwable mo16531g() {
        return this.f58931r;
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: a */
    public final int mo16537a(int i) {
        return this.f58978am.addAndGet(i);
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: h */
    public final long mo16530h() {
        return this.f58962W.get();
    }

    @Override // io.reactivex.internal.util.AbstractC18532m
    /* renamed from: a */
    public final long mo16536a(long j) {
        return this.f58962W.addAndGet(-j);
    }

    /* renamed from: b */
    public final void m16592b(long j) {
        if (SubscriptionHelper.validate(j)) {
            C18521b.m16577a(this.f58962W, j);
        }
    }
}
