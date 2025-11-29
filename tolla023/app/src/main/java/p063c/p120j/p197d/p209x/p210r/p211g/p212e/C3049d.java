package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.p201u.C2981a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.x.r.g.e.d */
/* loaded from: classes.dex */
public final class C3049d extends AbstractC3053h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3049d(C2981a c2981a) {
        super(c2981a);
    }

    @Override // p063c.p120j.p197d.p209x.p210r.p211g.p212e.AbstractC3055j
    /* renamed from: d */
    public String mo16410d() {
        if (m16411c().m16694k() >= 48) {
            StringBuilder sb = new StringBuilder();
            m16418f(sb, 8);
            int m16381f = m16412b().m16381f(48, 2);
            sb.append("(393");
            sb.append(m16381f);
            sb.append(')');
            int m16381f2 = m16412b().m16381f(50, 10);
            if (m16381f2 / 100 == 0) {
                sb.append('0');
            }
            if (m16381f2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(m16381f2);
            sb.append(m16412b().m16384c(60, null).m16397b());
            return sb.toString();
        }
        throw C2964j.m16756a();
    }
}
