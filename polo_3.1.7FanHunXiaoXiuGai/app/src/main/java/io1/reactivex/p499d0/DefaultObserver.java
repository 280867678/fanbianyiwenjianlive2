package io1.reactivex.p499d0;

import io1.reactivex.Observer;
import io1.reactivex.p484b0.p497i.EndConsumerHelper;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.d0.a */
/* loaded from: classes2.dex */
public abstract class DefaultObserver<T> implements Observer<T> {

    /* renamed from: b */
    public Disposable f20770b;

    /* renamed from: a */
    public void m606a() {
    }

    @Override // p481f.p482a.Observer
    public final void onSubscribe(Disposable bVar) {
        if (EndConsumerHelper.m625a(this.f20770b, bVar, getClass())) {
            this.f20770b = bVar;
            m606a();
        }
    }
}
