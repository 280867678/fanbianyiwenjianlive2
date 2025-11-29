package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC1805g0 implements AbstractC2225m1 {

    /* renamed from: a */
    protected final AbstractC2563y1.C2566c f7803a = new AbstractC2563y1.C2566c();

    /* renamed from: c0 */
    private int m20796c0() {
        int mo17954Q = mo17954Q();
        if (mo17954Q == 1) {
            return 0;
        }
        return mo17954Q;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: E */
    public final int mo19488E() {
        AbstractC2563y1 mo17952R = mo17952R();
        if (mo17952R.m17829q()) {
            return -1;
        }
        return mo17952R.mo17831l(mo17889y(), m20796c0(), mo17948T());
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: L */
    public final int mo19487L() {
        AbstractC2563y1 mo17952R = mo17952R();
        if (mo17952R.m17829q()) {
            return -1;
        }
        return mo17952R.mo17836e(mo17889y(), m20796c0(), mo17948T());
    }

    /* renamed from: a0 */
    public final int m20798a0() {
        long mo17975F = mo17975F();
        long duration = getDuration();
        if (mo17975F == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration != 0) {
            return C2500p0.m18378q((int) ((mo17975F * 100) / duration), 0, 100);
        }
        return 100;
    }

    /* renamed from: b0 */
    public final long m20797b0() {
        AbstractC2563y1 mo17952R = mo17952R();
        if (mo17952R.m17829q()) {
            return -9223372036854775807L;
        }
        return mo17952R.m17830n(mo17889y(), this.f7803a).m17808d();
    }

    /* renamed from: d0 */
    public final void m20795d0(long j) {
        mo17922h(mo17889y(), j);
    }

    /* renamed from: e0 */
    public final void m20794e0() {
        mo17912m(false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public final boolean hasNext() {
        return mo19487L() != -1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public final boolean hasPrevious() {
        return mo19488E() != -1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public final boolean isPlaying() {
        return mo17973G() == 3 && mo17918j() && mo17958O() == 0;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: r */
    public final boolean mo19486r() {
        AbstractC2563y1 mo17952R = mo17952R();
        return !mo17952R.m17829q() && mo17952R.m17830n(mo17889y(), this.f7803a).f10847j;
    }
}
