package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC1781g0 implements AbstractC2201m1 {

    /* renamed from: a */
    protected final AbstractC2539y1.C2542c f7775a = new AbstractC2539y1.C2542c();

    /* renamed from: c0 */
    private int m19789c0() {
        int mo16947Q = mo16947Q();
        if (mo16947Q == 1) {
            return 0;
        }
        return mo16947Q;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: E */
    public final int mo18481E() {
        AbstractC2539y1 mo16945R = mo16945R();
        if (mo16945R.m16822q()) {
            return -1;
        }
        return mo16945R.mo16824l(mo16882y(), m19789c0(), mo16941T());
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: L */
    public final int mo18480L() {
        AbstractC2539y1 mo16945R = mo16945R();
        if (mo16945R.m16822q()) {
            return -1;
        }
        return mo16945R.mo16829e(mo16882y(), m19789c0(), mo16941T());
    }

    /* renamed from: a0 */
    public final int m19791a0() {
        long mo16968F = mo16968F();
        long duration = getDuration();
        if (mo16968F == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration != 0) {
            return C2476p0.m17371q((int) ((mo16968F * 100) / duration), 0, 100);
        }
        return 100;
    }

    /* renamed from: b0 */
    public final long m19790b0() {
        AbstractC2539y1 mo16945R = mo16945R();
        if (mo16945R.m16822q()) {
            return -9223372036854775807L;
        }
        return mo16945R.m16823n(mo16882y(), this.f7775a).m16801d();
    }

    /* renamed from: d0 */
    public final void m19788d0(long j) {
        mo16915h(mo16882y(), j);
    }

    /* renamed from: e0 */
    public final void m19787e0() {
        mo16905m(false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public final boolean hasNext() {
        return mo18480L() != -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public final boolean hasPrevious() {
        return mo18481E() != -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public final boolean isPlaying() {
        return mo16966G() == 3 && mo16911j() && mo16951O() == 0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: r */
    public final boolean mo18479r() {
        AbstractC2539y1 mo16945R = mo16945R();
        return !mo16945R.m16822q() && mo16945R.m16823n(mo16882y(), this.f7775a).f10819j;
    }
}
