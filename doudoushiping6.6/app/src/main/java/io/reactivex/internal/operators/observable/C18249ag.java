package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.ag */
/* loaded from: classes3.dex */
public final class C18249ag<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final Callable<? extends Throwable> f58090a;

    public C18249ag(Callable<? extends Throwable> callable) {
        this.f58090a = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        Throwable th;
        try {
            th = (Throwable) C17871a.m16931a(this.f58090a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            C17797a.m17024b(th);
        }
        EmptyDisposable.error(th, agVar);
    }
}
