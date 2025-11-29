package io.reactivex.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18525f;

/* renamed from: io.reactivex.observers.a */
/* loaded from: classes.dex */
public abstract class AbstractC18549a<T> implements AbstractC17742ag<T> {

    /* renamed from: s */
    private AbstractC17789b f59028s;

    protected void onStart() {
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (C18525f.m16568a(this.f59028s, bVar, getClass())) {
            this.f59028s = bVar;
            onStart();
        }
    }

    protected final void cancel() {
        AbstractC17789b bVar = this.f59028s;
        this.f59028s = DisposableHelper.DISPOSED;
        bVar.dispose();
    }
}
