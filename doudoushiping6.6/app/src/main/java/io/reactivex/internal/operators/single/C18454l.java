package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.single.l */
/* loaded from: classes.dex */
public final class C18454l<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final Callable<? extends Throwable> f58755a;

    public C18454l(Callable<? extends Throwable> callable) {
        this.f58755a = callable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        Throwable th;
        try {
            th = (Throwable) C17871a.m16931a(this.f58755a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            C17797a.m17024b(th);
        }
        EmptyDisposable.error(th, alVar);
    }
}
