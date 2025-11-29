package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.p201u.C2981a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.x.r.g.e.i */
/* loaded from: classes.dex */
public abstract class AbstractC3054i extends AbstractC3053h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC3054i(C2981a c2981a) {
        super(c2981a);
    }

    /* renamed from: h */
    protected abstract void mo16416h(StringBuilder sb, int i);

    /* renamed from: i */
    protected abstract int mo16415i(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final void m16414j(StringBuilder sb, int i, int i2) {
        int m16381f = m16412b().m16381f(i, i2);
        mo16416h(sb, m16381f);
        int mo16415i = mo16415i(m16381f);
        int i3 = 100000;
        for (int i4 = 0; i4 < 5; i4++) {
            if (mo16415i / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
        }
        sb.append(mo16415i);
    }
}
