package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18587w;
import io.reactivex.internal.p472a.AbstractC17822f;

/* renamed from: io.reactivex.internal.operators.maybe.a */
/* loaded from: classes.dex */
abstract class AbstractC18134a<T, R> extends AbstractC18571q<R> implements AbstractC17822f<T> {

    /* renamed from: a */
    protected final AbstractC18587w<T> f57570a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC18134a(AbstractC18587w<T> wVar) {
        this.f57570a = wVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public final AbstractC18587w<T> mo16795N_() {
        return this.f57570a;
    }
}
