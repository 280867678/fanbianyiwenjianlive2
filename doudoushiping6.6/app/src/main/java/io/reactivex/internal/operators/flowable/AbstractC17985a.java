package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17824h;
import org.p551b.AbstractC20359b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.operators.flowable.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17985a<T, R> extends AbstractC18536j<R> implements AbstractC17824h<T> {

    /* renamed from: b */
    protected final AbstractC18536j<T> f57088b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC17985a(AbstractC18536j<T> jVar) {
        this.f57088b = (AbstractC18536j) C17871a.m16931a(jVar, "source is null");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17824h
    /* renamed from: K_ */
    public final AbstractC20359b<T> mo16844K_() {
        return this.f57088b;
    }
}
