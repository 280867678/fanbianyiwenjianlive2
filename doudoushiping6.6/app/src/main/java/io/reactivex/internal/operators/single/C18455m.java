package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.single.m */
/* loaded from: classes.dex */
public final class C18455m<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final Callable<? extends T> f58756a;

    public C18455m(Callable<? extends T> callable) {
        this.f58756a = callable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        AbstractC17789b a = C17790c.m17128a();
        alVar.onSubscribe(a);
        if (!a.isDisposed()) {
            try {
                Object obj = (Object) C17871a.m16931a((Object) this.f58756a.call(), "The callable returned a null value");
                if (!a.isDisposed()) {
                    alVar.onSuccess(obj);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                if (!a.isDisposed()) {
                    alVar.onError(th);
                } else {
                    C17793a.m17090a(th);
                }
            }
        }
    }
}
