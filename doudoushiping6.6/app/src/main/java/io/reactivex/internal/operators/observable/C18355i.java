package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p469d.AbstractC17786a;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.internal.operators.observable.i */
/* loaded from: classes.dex */
public final class C18355i<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17786a<? extends T> f58382a;

    /* renamed from: b */
    final int f58383b;

    /* renamed from: c */
    final AbstractC17773g<? super AbstractC17789b> f58384c;

    /* renamed from: d */
    final AtomicInteger f58385d = new AtomicInteger();

    public C18355i(AbstractC17786a<? extends T> aVar, int i, AbstractC17773g<? super AbstractC17789b> gVar) {
        this.f58382a = aVar;
        this.f58383b = i;
        this.f58384c = gVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58382a.subscribe(agVar);
        if (this.f58385d.incrementAndGet() == this.f58383b) {
            this.f58382a.mo16728k(this.f58384c);
        }
    }
}
