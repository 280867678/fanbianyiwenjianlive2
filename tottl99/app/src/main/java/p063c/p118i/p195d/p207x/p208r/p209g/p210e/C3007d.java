package p063c.p118i.p195d.p207x.p208r.p209g.p210e;

import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.p199u.C2939a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.e.d */
/* loaded from: classes.dex */
public final class C3007d extends AbstractC3011h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3007d(C2939a c2939a) {
        super(c2939a);
    }

    @Override // p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3013j
    /* renamed from: d */
    public String mo10326d() {
        if (mo10331c().mo10177k() >= 48) {
            StringBuilder sb = new StringBuilder();
            mo10327f(sb, 8);
            int mo10354f = mo10330b().mo10354f(48, 2);
            sb.append("(393");
            sb.append(mo10354f);
            sb.append(')');
            int mo10354f2 = mo10330b().mo10354f(50, 10);
            if (mo10354f2 / 100 == 0) {
                sb.append('0');
            }
            if (mo10354f2 / 10 == 0) {
                sb.append('0');
            }
            sb.append(mo10354f2);
            sb.append(mo10330b().mo10353c(60, null).mo10344b());
            return sb.toString();
        }
        throw C2922j.m13963a();
    }
}
