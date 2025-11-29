package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.m */
/* loaded from: classes3.dex */
public final class C18088m<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC20359b<T> f57385b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f57386c;

    /* renamed from: d */
    final int f57387d;

    /* renamed from: e */
    final int f57388e;

    /* renamed from: f */
    final ErrorMode f57389f;

    public C18088m(AbstractC20359b<T> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, int i2, ErrorMode errorMode) {
        this.f57385b = bVar;
        this.f57386c = hVar;
        this.f57387d = i;
        this.f57388e = i2;
        this.f57389f = errorMode;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57385b.subscribe(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(cVar, this.f57386c, this.f57387d, this.f57388e, this.f57389f));
    }
}
