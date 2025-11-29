package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.internal.operators.single.k */
/* loaded from: classes.dex */
public final class C18452k<T> extends AbstractC17748ai<Boolean> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58748a;

    /* renamed from: b */
    final AbstractC17761ao<? extends T> f58749b;

    public C18452k(AbstractC17761ao<? extends T> aoVar, AbstractC17761ao<? extends T> aoVar2) {
        this.f58748a = aoVar;
        this.f58749b = aoVar2;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        C17788a aVar = new C17788a();
        alVar.onSubscribe(aVar);
        this.f58748a.mo17163a(new C18453a(0, aVar, objArr, alVar, atomicInteger));
        this.f58749b.mo17163a(new C18453a(1, aVar, objArr, alVar, atomicInteger));
    }

    /* renamed from: io.reactivex.internal.operators.single.k$a */
    /* loaded from: classes.dex */
    static class C18453a<T> implements AbstractC17751al<T> {

        /* renamed from: a */
        final int f58750a;

        /* renamed from: b */
        final C17788a f58751b;

        /* renamed from: c */
        final Object[] f58752c;

        /* renamed from: d */
        final AbstractC17751al<? super Boolean> f58753d;

        /* renamed from: e */
        final AtomicInteger f58754e;

        C18453a(int i, C17788a aVar, Object[] objArr, AbstractC17751al<? super Boolean> alVar, AtomicInteger atomicInteger) {
            this.f58750a = i;
            this.f58751b = aVar;
            this.f58752c = objArr;
            this.f58753d = alVar;
            this.f58754e = atomicInteger;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58751b.mo16997a(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58752c[this.f58750a] = t;
            if (this.f58754e.incrementAndGet() == 2) {
                AbstractC17751al<? super Boolean> alVar = this.f58753d;
                Object[] objArr = this.f58752c;
                alVar.onSuccess(Boolean.valueOf(C17871a.m16932a(objArr[0], objArr[1])));
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            int i;
            do {
                i = this.f58754e.get();
                if (i >= 2) {
                    C17793a.m17090a(th);
                    return;
                }
            } while (!this.f58754e.compareAndSet(i, 2));
            this.f58751b.dispose();
            this.f58753d.onError(th);
        }
    }
}
