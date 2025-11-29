package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17798f;
import io.reactivex.AbstractC17814g;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.completable.q */
/* loaded from: classes.dex */
public final class C17915q extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56655a;

    /* renamed from: b */
    final AbstractC17798f f56656b;

    public C17915q(AbstractC17814g gVar, AbstractC17798f fVar) {
        this.f56655a = gVar;
        this.f56656b = fVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        try {
            this.f56655a.mo16999a(this.f56656b.m17023a(dVar));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
        }
    }
}
