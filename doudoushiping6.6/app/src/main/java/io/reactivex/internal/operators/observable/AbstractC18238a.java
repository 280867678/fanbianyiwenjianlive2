package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.internal.p472a.AbstractC17823g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.operators.observable.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18238a<T, U> extends AbstractC18590z<U> implements AbstractC17823g<T> {

    /* renamed from: a */
    protected final AbstractC17740ae<T> f58049a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC18238a(AbstractC17740ae<T> aeVar) {
        this.f58049a = aeVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17823g
    /* renamed from: a */
    public final AbstractC17740ae<T> mo16723a() {
        return this.f58049a;
    }
}
