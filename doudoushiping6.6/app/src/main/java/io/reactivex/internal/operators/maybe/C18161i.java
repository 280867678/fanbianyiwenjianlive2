package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.C17790c;

/* renamed from: io.reactivex.internal.operators.maybe.i */
/* loaded from: classes.dex */
public final class C18161i<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final Throwable f57621a;

    public C18161i(Throwable th) {
        this.f57621a = th;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        tVar.onSubscribe(C17790c.m17122b());
        tVar.onError(this.f57621a);
    }
}
