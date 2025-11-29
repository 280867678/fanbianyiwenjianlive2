package p063c.p118i.p195d.p215z.p216c;

import java.util.Map;
import p063c.p118i.p195d.C2934d;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.p201n.C2971a;
import p063c.p118i.p195d.p199u.p201n.C2973c;
import p063c.p118i.p195d.p199u.p201n.C2975e;

/* renamed from: c.i.d.z.c.e */
/* loaded from: classes.dex */
public final class C3077e {

    /* renamed from: a */
    private final C2973c f12791a = new C2973c(C2971a.f12555e);

    /* renamed from: a */
    private void m15195a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f12791a.m15596a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (C2975e unused) {
            throw C2934d.m15759a();
        }
    }

    /* renamed from: c */
    private C2961e m15193c(C3064a c3064a, Map<EnumC2935e, ?> map) {
        C3082j m15209e = c3064a.m15209e();
        EnumC3078f m15189d = c3064a.m15210d().m15189d();
        C3065b[] m15205b = C3065b.m15205b(c3064a.m15211c(), m15209e, m15189d);
        int i = 0;
        for (C3065b c3065b : m15205b) {
            i += c3065b.m15204c();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (C3065b c3065b2 : m15205b) {
            byte[] m15206a = c3065b2.m15206a();
            int m15204c = c3065b2.m15204c();
            m15195a(m15206a, m15204c);
            int i3 = 0;
            while (i3 < m15204c) {
                bArr[i2] = m15206a[i3];
                i3++;
                i2++;
            }
        }
        return C3075d.m15203a(bArr, m15209e, m15189d, map);
    }

    /* renamed from: b */
    public C2961e m15194b(C2958b c2958b, Map<EnumC2935e, ?> map) {
        C2934d e;
        C3064a c3064a = new C3064a(c2958b);
        C2937g c2937g = null;
        try {
            return m15193c(c3064a, map);
        } catch (C2934d e2) {
            e = e2;
            try {
                c3064a.m15208f();
                c3064a.m15207g(true);
                c3064a.m15209e();
                c3064a.m15210d();
                c3064a.m15212b();
                C2961e m15193c = m15193c(c3064a, map);
                m15193c.m15647m(new C3081i(true));
                return m15193c;
            } catch (C2934d | C2937g unused) {
                if (c2937g == null) {
                    throw e;
                }
                throw c2937g;
            }
        } catch (C2937g e3) {
            e = null;
            c2937g = e3;
            c3064a.m15208f();
            c3064a.m15207g(true);
            c3064a.m15209e();
            c3064a.m15210d();
            c3064a.m15212b();
            C2961e m15193c2 = m15193c(c3064a, map);
            m15193c2.m15647m(new C3081i(true));
            return m15193c2;
        }
    }
}
