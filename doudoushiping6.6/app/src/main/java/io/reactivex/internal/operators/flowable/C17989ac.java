package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ac */
/* loaded from: classes3.dex */
public final class C17989ac<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final Callable<? extends Throwable> f57099b;

    public C17989ac(Callable<? extends Throwable> callable) {
        this.f57099b = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        Throwable th;
        try {
            th = (Throwable) C17871a.m16931a(this.f57099b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            C17797a.m17024b(th);
        }
        EmptySubscription.error(th, cVar);
    }
}
