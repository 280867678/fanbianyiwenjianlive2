package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.subscriptions.EmptySubscription;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.as */
/* loaded from: classes3.dex */
public final class C18015as extends AbstractC18536j<Object> {

    /* renamed from: b */
    public static final AbstractC18536j<Object> f57140b = new C18015as();

    private C18015as() {
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Object> cVar) {
        cVar.onSubscribe(EmptySubscription.INSTANCE);
    }
}
