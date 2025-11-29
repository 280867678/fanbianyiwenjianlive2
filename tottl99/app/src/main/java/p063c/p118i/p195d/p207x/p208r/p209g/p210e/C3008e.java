package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.p199u.C2939a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.e.e */
/* loaded from: classes.dex */
public final class C3008e extends AbstractC3012i {

    /* renamed from: c */
    private final String f12690c;

    /* renamed from: d */
    private final String f12691d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3008e(C2939a c2939a, String str, String str2) {
        super(c2939a);
        this.f12690c = str2;
        this.f12691d = str;
    }

    /* renamed from: k */
    private void m14339k(StringBuilder sb, int i) {
        int mo10354f = mo10330b().mo10354f(i, 16);
        if (mo10354f == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.f12690c);
        sb.append(')');
        int i2 = mo10354f % 32;
        int i3 = mo10354f / 32;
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

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3013j
    /* renamed from: d */
    public String mo10326d() {
        if (mo10331c().mo10177k() == 84) {
            StringBuilder sb = new StringBuilder();
            mo10327f(sb, 8);
            mo10329j(sb, 48, 20);
            m14339k(sb, 68);
            return sb.toString();
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3012i
    /* renamed from: h */
    protected void mo10324h(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f12691d);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3012i
    /* renamed from: i */
    protected int mo10325i(int i) {
        return i % 100000;
    }
}
