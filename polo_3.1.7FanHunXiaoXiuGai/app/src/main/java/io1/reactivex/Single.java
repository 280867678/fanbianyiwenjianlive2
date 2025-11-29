package io1.reactivex;

import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.Publisher;

/* renamed from: f.a.t */
/* loaded from: classes2.dex */
public abstract class Single<T> implements SingleSource<T> {
    @Override // p481f.p482a.SingleSource
    /* renamed from: a */
    public final void mo459a(SingleObserver<? super T> uVar) {
        ObjectHelper.m694a(uVar, "observer is null");
        SingleObserver<? super T> a = RxJavaPlugins.m591a(this, uVar);
        ObjectHelper.m694a(a, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo107b(a);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            Exceptions.m440b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: b */
    public abstract void mo107b(SingleObserver<? super T> uVar);

    /* renamed from: a */
    public final <E> Single<T> m460a(Publisher<E> aVar) {
        ObjectHelper.m694a(aVar, "other is null");
        return RxJavaPlugins.m592a(new SingleTakeUntil(this, aVar));
    }

    /* renamed from: a */
    public final <E> Single<T> m461a(SingleSource<? extends E> vVar) {
        ObjectHelper.m694a(vVar, "other is null");
        return m460a(new SingleToFlowable(vVar));
    }
}
