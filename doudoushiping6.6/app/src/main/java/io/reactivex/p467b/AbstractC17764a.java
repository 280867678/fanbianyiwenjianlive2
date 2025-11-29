package io.reactivex.p467b;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17754a;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17760g;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.C18073g;
import io.reactivex.internal.operators.flowable.FlowableRefCount;
import io.reactivex.internal.util.C18524e;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.b.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17764a<T> extends AbstractC18536j<T> {
    /* renamed from: l */
    public abstract void mo16848l(@AbstractC17758e AbstractC17773g<? super AbstractC17789b> gVar);

    /* renamed from: T */
    public final AbstractC17789b m17161T() {
        C18524e eVar = new C18524e();
        mo16848l((AbstractC17773g<? super AbstractC17789b>) eVar);
        return eVar.f58996a;
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17758e
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: U */
    public AbstractC18536j<T> m17160U() {
        return C17793a.m17098a(new FlowableRefCount(this));
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56392a)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: m */
    public final AbstractC18536j<T> m17155m(int i) {
        return m17156b(i, 0L, TimeUnit.NANOSECONDS, C17800b.m17019c());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: s */
    public final AbstractC18536j<T> m17153s(long j, TimeUnit timeUnit) {
        return m17156b(1, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: s */
    public final AbstractC18536j<T> m17152s(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m17156b(1, j, timeUnit, ahVar);
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56394c)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<T> m17157b(int i, long j, TimeUnit timeUnit) {
        return m17156b(i, j, timeUnit, C17800b.m17022a());
    }

    @AbstractC17760g(m17164a = AbstractC17760g.f56393b)
    @AbstractC17757d
    @AbstractC17756c
    @AbstractC17754a(m17165a = BackpressureKind.PASS_THROUGH)
    /* renamed from: b */
    public final AbstractC18536j<T> m17156b(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        C17871a.m16936a(i, "subscriberCount");
        C17871a.m16931a(timeUnit, "unit is null");
        C17871a.m16931a(ahVar, "scheduler is null");
        return C17793a.m17098a(new FlowableRefCount(this, i, j, timeUnit, ahVar));
    }

    @AbstractC17758e
    /* renamed from: V */
    public AbstractC18536j<T> m17159V() {
        return m17154n(1);
    }

    @AbstractC17758e
    /* renamed from: n */
    public AbstractC18536j<T> m17154n(int i) {
        return m17158a(i, Functions.m16971b());
    }

    @AbstractC17758e
    /* renamed from: a */
    public AbstractC18536j<T> m17158a(int i, @AbstractC17758e AbstractC17773g<? super AbstractC17789b> gVar) {
        if (i > 0) {
            return C17793a.m17098a(new C18073g(this, i, gVar));
        }
        mo16848l(gVar);
        return C17793a.m17107a((AbstractC17764a) this);
    }
}
