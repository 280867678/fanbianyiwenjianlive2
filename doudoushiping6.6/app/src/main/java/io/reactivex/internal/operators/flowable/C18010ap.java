package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18540n;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ap */
/* loaded from: classes3.dex */
public final class C18010ap<R, T> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC18540n<? extends R, ? super T> f57134c;

    public C18010ap(AbstractC18536j<T> jVar, AbstractC18540n<? extends R, ? super T> nVar) {
        super(jVar);
        this.f57134c = nVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super R> cVar) {
        try {
            AbstractC20360c<? super Object> a = this.f57134c.m16019a(cVar);
            if (a != null) {
                this.f57088b.subscribe(a);
                return;
            }
            throw new NullPointerException("Operator " + this.f57134c + " returned a null Subscriber");
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
