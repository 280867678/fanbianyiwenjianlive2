package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.util.AbstractC18529j;
import io.reactivex.internal.util.C18533n;

/* renamed from: io.reactivex.internal.observers.k */
/* loaded from: classes.dex */
public abstract class AbstractC17883k<T, U, V> extends C17885m implements AbstractC17742ag<T>, AbstractC18529j<U, V> {

    /* renamed from: a */
    protected final AbstractC17742ag<? super V> f56532a;

    /* renamed from: b */
    protected final AbstractC17830n<U> f56533b;

    /* renamed from: c */
    protected volatile boolean f56534c;

    /* renamed from: d */
    protected volatile boolean f56535d;

    /* renamed from: e */
    protected Throwable f56536e;

    @Override // io.reactivex.internal.util.AbstractC18529j
    /* renamed from: a */
    public void mo16550a(AbstractC17742ag<? super V> agVar, U u) {
    }

    public AbstractC17883k(AbstractC17742ag<? super V> agVar, AbstractC17830n<U> nVar) {
        this.f56532a = agVar;
        this.f56533b = nVar;
    }

    @Override // io.reactivex.internal.util.AbstractC18529j
    /* renamed from: a */
    public final boolean mo16552a() {
        return this.f56534c;
    }

    @Override // io.reactivex.internal.util.AbstractC18529j
    /* renamed from: b */
    public final boolean mo16549b() {
        return this.f56535d;
    }

    @Override // io.reactivex.internal.util.AbstractC18529j
    /* renamed from: c */
    public final boolean mo16548c() {
        return this.f56567J.getAndIncrement() == 0;
    }

    /* renamed from: d */
    public final boolean m16915d() {
        return this.f56567J.get() == 0 && this.f56567J.compareAndSet(0, 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m16917a(U u, boolean z, AbstractC17789b bVar) {
        AbstractC17742ag<? super V> agVar = this.f56532a;
        AbstractC17830n<U> nVar = this.f56533b;
        if (this.f56567J.get() != 0 || !this.f56567J.compareAndSet(0, 1)) {
            nVar.offer(u);
            if (!mo16548c()) {
                return;
            }
        } else {
            mo16550a(agVar, u);
            if (mo16551a(-1) == 0) {
                return;
            }
        }
        C18533n.m16526a(nVar, agVar, z, bVar, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m16916b(U u, boolean z, AbstractC17789b bVar) {
        AbstractC17742ag<? super V> agVar = this.f56532a;
        AbstractC17830n<U> nVar = this.f56533b;
        if (this.f56567J.get() != 0 || !this.f56567J.compareAndSet(0, 1)) {
            nVar.offer(u);
            if (!mo16548c()) {
                return;
            }
        } else if (nVar.isEmpty()) {
            mo16550a(agVar, u);
            if (mo16551a(-1) == 0) {
                return;
            }
        } else {
            nVar.offer(u);
        }
        C18533n.m16526a(nVar, agVar, z, bVar, this);
    }

    @Override // io.reactivex.internal.util.AbstractC18529j
    /* renamed from: e */
    public final Throwable mo16547e() {
        return this.f56536e;
    }

    @Override // io.reactivex.internal.util.AbstractC18529j
    /* renamed from: a */
    public final int mo16551a(int i) {
        return this.f56567J.addAndGet(i);
    }
}
