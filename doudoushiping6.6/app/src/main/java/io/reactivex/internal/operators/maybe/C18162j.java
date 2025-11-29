package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.maybe.j */
/* loaded from: classes.dex */
public final class C18162j<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final Callable<? extends Throwable> f57622a;

    public C18162j(Callable<? extends Throwable> callable) {
        this.f57622a = callable;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        Throwable th;
        tVar.onSubscribe(C17790c.m17122b());
        try {
            th = (Throwable) C17871a.m16931a(this.f57622a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            C17797a.m17024b(th);
        }
        tVar.onError(th);
    }
}
