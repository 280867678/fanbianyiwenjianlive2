package p063c.p118i.p119a.p120a.p164o2;

import com.google.android.exoplayer2.upstream.AbstractC4525h;
import p063c.p118i.p119a.p120a.AbstractC2513s1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.o2.n */
/* loaded from: classes.dex */
public abstract class AbstractC2428n {

    /* renamed from: a */
    private AbstractC2429a f10378a;

    /* renamed from: b */
    private AbstractC4525h f10379b;

    /* renamed from: c.i.a.a.o2.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC2429a {
        /* renamed from: a */
        void mo17131a();
    }

    /* renamed from: a */
    public final AbstractC4525h m17658a() {
        return (AbstractC4525h) C2445f.m17560e(this.f10379b);
    }

    /* renamed from: b */
    public final void m17657b(AbstractC2429a abstractC2429a, AbstractC4525h abstractC4525h) {
        this.f10378a = abstractC2429a;
        this.f10379b = abstractC4525h;
    }

    /* renamed from: c */
    public final void m17656c() {
        AbstractC2429a abstractC2429a = this.f10378a;
        if (abstractC2429a != null) {
            abstractC2429a.mo17131a();
        }
    }

    /* renamed from: d */
    public abstract void mo17655d(Object obj);

    /* renamed from: e */
    public abstract C2430o mo17654e(AbstractC2513s1[] abstractC2513s1Arr, C2265s0 c2265s0, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y1);
}
