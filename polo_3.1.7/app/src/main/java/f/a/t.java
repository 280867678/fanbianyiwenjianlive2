package f.a;

import f.a.b0.b.b;
import f.a.e0.a;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleToFlowable;

/* compiled from: Single.java */
/* loaded from: classes2.dex */
public abstract class t<T> implements v<T> {
    @Override // f.a.v
    public final void a(u<? super T> uVar) {
        b.a(uVar, "observer is null");
        u<? super T> a2 = a.a(this, uVar);
        b.a(a2, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            b(a2);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            f.a.z.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(u<? super T> uVar);

    public final <E> t<T> a(h.b.a<E> aVar) {
        b.a(aVar, "other is null");
        return a.a(new SingleTakeUntil(this, aVar));
    }

    public final <E> t<T> a(v<? extends E> vVar) {
        b.a(vVar, "other is null");
        return a(new SingleToFlowable(vVar));
    }
}
