package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.p */
/* loaded from: classes3.dex */
public final class C18092p<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final Callable<? extends AbstractC20359b<? extends T>> f57398b;

    public C18092p(Callable<? extends AbstractC20359b<? extends T>> callable) {
        this.f57398b = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        try {
            ((AbstractC20359b) C17871a.m16931a(this.f57398b.call(), "The publisher supplied is null")).subscribe(cVar);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }
}
