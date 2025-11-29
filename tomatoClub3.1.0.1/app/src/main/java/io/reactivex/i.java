package io.reactivex;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.observers.f;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilMaybe;

/* compiled from: Maybe.java */
/* loaded from: classes2.dex */
public abstract class i<T> implements k<T> {
    @Override // io.reactivex.k
    public final void a(j<? super T> jVar) {
        a.a(jVar, "observer is null");
        j<? super T> a = ht.a(this, jVar);
        a.a(a, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            b(a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final T b() {
        f fVar = new f();
        a(fVar);
        return (T) fVar.a();
    }

    protected abstract void b(j<? super T> jVar);

    public final <U> i<T> a(k<U> kVar) {
        a.a(kVar, "other is null");
        return ht.a(new MaybeTakeUntilMaybe(this, kVar));
    }
}
