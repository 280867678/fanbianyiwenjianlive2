package p063c.p118i.p195d.p207x;

import java.util.Map;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.l */
/* loaded from: classes.dex */
public final class C3006l extends AbstractC3010p {

    /* renamed from: i */
    private final AbstractC3010p f12637i = new C2999e();

    /* renamed from: r */
    private static C2945o m15493r(C2945o c2945o) {
        String m15740f = c2945o.m15740f();
        if (m15740f.charAt(0) == '0') {
            C2945o c2945o2 = new C2945o(m15740f.substring(1), null, c2945o.m15741e(), EnumC2931a.UPC_A);
            if (c2945o.m15742d() != null) {
                c2945o2.m15739g(c2945o.m15742d());
            }
            return c2945o2;
        }
        throw C2937g.m15758a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k, p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        return m15493r(this.f12637i.mo15218a(c2933c, map));
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p, p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        return m15493r(this.f12637i.mo15424b(i, c2957a, map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: k */
    public int mo15473k(C2957a c2957a, int[] iArr, StringBuilder sb) {
        return this.f12637i.mo15473k(c2957a, iArr, sb);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: l */
    public C2945o mo15480l(int i, C2957a c2957a, int[] iArr, Map<EnumC2935e, ?> map) {
        return m15493r(this.f12637i.mo15480l(i, c2957a, iArr, map));
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3010p
    /* renamed from: p */
    EnumC2931a mo15472p() {
        return EnumC2931a.UPC_A;
    }
}
