package p063c.p120j.p121a.p122a.p166o2;

import com.google.android.exoplayer2.upstream.AbstractC4598h;
import p063c.p120j.p121a.p122a.AbstractC2537s1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.o2.n */
/* loaded from: classes.dex */
public abstract class AbstractC2452n {

    /* renamed from: a */
    private AbstractC2453a f10406a;

    /* renamed from: b */
    private AbstractC4598h f10407b;

    /* renamed from: c.j.a.a.o2.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC2453a {
        /* renamed from: a */
        void mo18138a();
    }

    /* renamed from: a */
    public final AbstractC4598h m18665a() {
        return (AbstractC4598h) C2469f.m18567e(this.f10407b);
    }

    /* renamed from: b */
    public final void m18664b(AbstractC2453a abstractC2453a, AbstractC4598h abstractC4598h) {
        this.f10406a = abstractC2453a;
        this.f10407b = abstractC4598h;
    }

    /* renamed from: c */
    public final void m18663c() {
        AbstractC2453a abstractC2453a = this.f10406a;
        if (abstractC2453a != null) {
            abstractC2453a.mo18138a();
        }
    }

    /* renamed from: d */
    public abstract void mo18662d(Object obj);

    /* renamed from: e */
    public abstract C2454o mo18661e(AbstractC2537s1[] abstractC2537s1Arr, C2289s0 c2289s0, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y1);
}
