package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.EndConsumerHelper;

/* loaded from: classes2.dex */
public abstract class DefaultObserver<T> implements Observer<T> {

    /* renamed from: a */
    public Disposable f39855a;

    /* renamed from: a */
    public void m4621a() {
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public final void mo119a(@NonNull Disposable disposable) {
        if (EndConsumerHelper.m4683a(this.f39855a, disposable, getClass())) {
            this.f39855a = disposable;
            m4621a();
        }
    }
}
