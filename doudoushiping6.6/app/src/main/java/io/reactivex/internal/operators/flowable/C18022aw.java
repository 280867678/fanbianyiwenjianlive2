package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.flowable.C18020av;
import io.reactivex.p468c.AbstractC17769c;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.internal.operators.flowable.aw */
/* loaded from: classes3.dex */
public final class C18022aw<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC20359b<T> f57163a;

    /* renamed from: b */
    final Callable<R> f57164b;

    /* renamed from: c */
    final AbstractC17769c<R, ? super T, R> f57165c;

    public C18022aw(AbstractC20359b<T> bVar, Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        this.f57163a = bVar;
        this.f57164b = callable;
        this.f57165c = cVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        try {
            this.f57163a.subscribe(new C18020av.C18021a(alVar, this.f57165c, C17871a.m16931a(this.f57164b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }
}
