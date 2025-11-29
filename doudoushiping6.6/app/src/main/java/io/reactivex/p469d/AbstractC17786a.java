package io.reactivex.p469d;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17760g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.C18355i;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import io.reactivex.internal.util.C18524e;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.d.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17786a<T> extends AbstractC18590z<T> {
    /* renamed from: k */
    public abstract void mo16728k(@AbstractC17758e AbstractC17773g<? super AbstractC17789b> gVar);

    /* renamed from: b */
    public final AbstractC17789b m17141b() {
        C18524e eVar = new C18524e();
        mo16728k((AbstractC17773g<? super AbstractC17789b>) eVar);
        return eVar.f58996a;
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17758e
    /* renamed from: c */
    public AbstractC18590z<T> m17138c() {
        return C17793a.m17093a(new ObservableRefCount(this));
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    /* renamed from: i */
    public final AbstractC18590z<T> m17137i(int i) {
        return m17139b(i, 0L, TimeUnit.NANOSECONDS, C17800b.m17019c());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    /* renamed from: s */
    public final AbstractC18590z<T> m17135s(long j, TimeUnit timeUnit) {
        return m17139b(1, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    /* renamed from: s */
    public final AbstractC18590z<T> m17134s(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17139b(1, j, timeUnit, ahVar);
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC18590z<T> m17140b(int i, long j, TimeUnit timeUnit) {
        return m17139b(i, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17756c
    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    /* renamed from: b */
    public final AbstractC18590z<T> m17139b(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16936a(i, "subscriberCount");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17093a(new ObservableRefCount(this, i, j, timeUnit, ahVar));
    }

    @AbstractC17758e
    /* renamed from: R */
    public AbstractC18590z<T> m17143R() {
        return m17136j(1);
    }

    @AbstractC17758e
    /* renamed from: j */
    public AbstractC18590z<T> m17136j(int i) {
        return m17142a(i, Functions.m16971b());
    }

    @AbstractC17758e
    /* renamed from: a */
    public AbstractC18590z<T> m17142a(int i, @AbstractC17758e AbstractC17773g<? super AbstractC17789b> gVar) {
        if (i > 0) {
            return C17793a.m17093a(new C18355i(this, i, gVar));
        }
        mo16728k(gVar);
        return C17793a.m17099a((AbstractC17786a) this);
    }
}
