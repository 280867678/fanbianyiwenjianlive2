package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.p199u.C2957a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.e.e */
/* loaded from: classes.dex */
public final class C3026e extends AbstractC3030i {

    /* renamed from: c */
    private final String f12696c;

    /* renamed from: d */
    private final String f12697d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3026e(C2957a c2957a, String str, String str2) {
        super(c2957a);
        this.f12696c = str2;
        this.f12697d = str;
    }

    /* renamed from: k */
    private void m15413k(StringBuilder sb, int i) {
        int m15374f = m15405b().m15374f(i, 16);
        if (m15374f == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.f12696c);
        sb.append(')');
        int i2 = m15374f % 32;
        int i3 = m15374f / 32;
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

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3031j
    /* renamed from: d */
    public String mo15403d() {
        if (m15404c().m15687k() == 84) {
            StringBuilder sb = new StringBuilder();
            m15411f(sb, 8);
            m15407j(sb, 48, 20);
            m15413k(sb, 68);
            return sb.toString();
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3030i
    /* renamed from: h */
    protected void mo15409h(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.f12697d);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3030i
    /* renamed from: i */
    protected int mo15408i(int i) {
        return i % 100000;
    }
}
