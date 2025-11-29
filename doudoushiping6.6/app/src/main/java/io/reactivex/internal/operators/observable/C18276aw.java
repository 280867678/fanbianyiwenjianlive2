package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17739ad;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.aw */
/* loaded from: classes3.dex */
public final class C18276aw<R, T> extends AbstractC18238a<T, R> {

    /* renamed from: b */
    final AbstractC17739ad<? extends R, ? super T> f58146b;

    public C18276aw(AbstractC17740ae<T> aeVar, AbstractC17739ad<? extends R, ? super T> adVar) {
        super(aeVar);
        this.f58146b = adVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super R> agVar) {
        try {
            AbstractC17742ag<? super Object> a = this.f58146b.m17306a(agVar);
            this.f58049a.subscribe((AbstractC17742ag) C17871a.m16931a(a, "Operator " + this.f58146b + " returned a null Observer"));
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
