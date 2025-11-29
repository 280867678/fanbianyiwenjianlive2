package p063c.p120j.p197d.p209x.p210r.p211g.p212e;

import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.p201u.C2981a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.x.r.g.e.e */
/* loaded from: classes.dex */
public final class C3050e extends AbstractC3054i {

    /* renamed from: c */
    private final String f12724c;

    /* renamed from: d */
    private final String f12725d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3050e(C2981a c2981a, String str, String str2) {
        super(c2981a);
        this.f12724c = str2;
        this.f12725d = str;
    }

    /* renamed from: k */
    private void m16420k(StringBuilder sb, int i) {
        int m16381f = m16412b().m16381f(i, 16);
        if (m16381f == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.f12724c);
        sb.append(')');
        int i2 = m16381f % 32;
        int i3 = m16381f / 32;
        int i4 = (i3 % 12) + 1;
        int i5 = i3 / 12;
        if (i5 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i5);
        if (i4 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i4);
        if (i2 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i2);
    }

    @Override // p063c.p120j.p197d.p209x.p210r.p211g.p212e.AbstractC3055j
    /* renamed from: d */
    public String mo16410d() {
        if (m16411c().m16694k() == 84) {
            StringBuilder sb = new StringBuilder();
            m16418f(sb, 8);
            m16414j(sb, 48, 20);
            m16420k(sb, 68);
            return sb.toString();
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.p209x.p210r.p211g.p212e.AbstractC3054i
    /* renamed from: h */
    protected void mo16416h(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f12725d);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // p063c.p120j.p197d.p209x.p210r.p211g.p212e.AbstractC3054i
    /* renamed from: i */
    protected int mo16415i(int i) {
        return i % 100000;
    }
}
