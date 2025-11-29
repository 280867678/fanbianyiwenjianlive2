package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p467b.AbstractC17764a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.g */
/* loaded from: classes.dex */
public final class C18073g<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC17764a<? extends T> f57322b;

    /* renamed from: c */
    final int f57323c;

    /* renamed from: d */
    final AbstractC17773g<? super AbstractC17789b> f57324d;

    /* renamed from: e */
    final AtomicInteger f57325e = new AtomicInteger();

    public C18073g(AbstractC17764a<? extends T> aVar, int i, AbstractC17773g<? super AbstractC17789b> gVar) {
        this.f57322b = aVar;
        this.f57323c = i;
        this.f57324d = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57322b.subscribe(cVar);
        if (this.f57325e.incrementAndGet() == this.f57323c) {
            this.f57322b.mo16848l(this.f57324d);
        }
    }
}
