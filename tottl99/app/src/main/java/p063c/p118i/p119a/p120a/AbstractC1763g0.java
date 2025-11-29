package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC1763g0 implements AbstractC2183m1 {

    /* renamed from: a */
    protected final AbstractC2521y1.C2524c f7769a = new AbstractC2521y1.C2524c();

    /* renamed from: c0 */
    private int m8522c0() {
        int mo8237Q = mo8237Q();
        if (mo8237Q == 1) {
            return 0;
        }
        return mo8237Q;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: E */
    public final int mo7428E() {
        AbstractC2521y1 mo8238R = mo8238R();
        if (mo8238R.mo9122q()) {
            return -1;
        }
        return mo8238R.mo7340l(mo8261y(), m8522c0(), mo8240T());
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: L */
    public final int mo7429L() {
        AbstractC2521y1 mo8238R = mo8238R();
        if (mo8238R.mo9122q()) {
            return -1;
        }
        return mo8238R.mo7337e(mo8261y(), m8522c0(), mo8240T());
    }

    /* renamed from: a0 */
    public final int mo7430a0() {
        long mo8231F = mo8231F();
        long duration = getDuration();
        if (mo8231F == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration != 0) {
            return C2458p0.m11978q((int) ((mo8231F * 100) / duration), 0, 100);
        }
        return 100;
    }

    /* renamed from: b0 */
    public final long mo7431b0() {
        AbstractC2521y1 mo8238R = mo8238R();
        if (mo8238R.mo9122q()) {
            return -9223372036854775807L;
        }
        return mo8238R.mo9121n(mo8261y(), this.f7769a).mo9145d();
    }

    /* renamed from: d0 */
    public final void mo7432d0(long j) {
        mo8252h(mo8261y(), j);
    }

    /* renamed from: e0 */
    public final void mo7433e0() {
        mo8255m(false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public final boolean hasNext() {
        return mo7429L() != -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public final boolean hasPrevious() {
        return mo7428E() != -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public final boolean isPlaying() {
        return mo8232G() == 3 && mo8253j() && mo8235O() == 0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: r */
    public final boolean mo7437r() {
        AbstractC2521y1 mo8238R = mo8238R();
        return !mo8238R.mo9122q() && mo8238R.mo9121n(mo8261y(), this.f7769a).f10813j;
    }
}
