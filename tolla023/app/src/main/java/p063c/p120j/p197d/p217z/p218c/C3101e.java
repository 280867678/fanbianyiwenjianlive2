package p063c.p120j.p197d.p217z.p218c;

import java.util.Map;
import p063c.p120j.p197d.C2958d;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.p203n.C2995a;
import p063c.p120j.p197d.p201u.p203n.C2997c;
import p063c.p120j.p197d.p201u.p203n.C2999e;

/* renamed from: c.j.d.z.c.e */
/* loaded from: classes.dex */
public final class C3101e {

    /* renamed from: a */
    private final C2997c f12819a = new C2997c(C2995a.f12583e);

    /* renamed from: a */
    private void m16202a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f12819a.m16603a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (C2999e unused) {
            throw C2958d.m16766a();
        }
    }

    /* renamed from: c */
    private C2985e m16200c(C3088a c3088a, Map<EnumC2959e, ?> map) {
        C3106j m16216e = c3088a.m16216e();
        EnumC3102f m16196d = c3088a.m16217d().m16196d();
        C3089b[] m16212b = C3089b.m16212b(c3088a.m16218c(), m16216e, m16196d);
        int i = 0;
        for (C3089b c3089b : m16212b) {
            i += c3089b.m16211c();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (C3089b c3089b2 : m16212b) {
            byte[] m16213a = c3089b2.m16213a();
            int m16211c = c3089b2.m16211c();
            m16202a(m16213a, m16211c);
            int i3 = 0;
            while (i3 < m16211c) {
                bArr[i2] = m16213a[i3];
                i3++;
                i2++;
            }
        }
        return C3099d.m16210a(bArr, m16216e, m16196d, map);
    }

    /* renamed from: b */
    public C2985e m16201b(C2982b c2982b, Map<EnumC2959e, ?> map) {
        C2958d e;
        C3088a c3088a = new C3088a(c2982b);
        C2961g c2961g = null;
        try {
            return m16200c(c3088a, map);
        } catch (C2958d e2) {
            e = e2;
            try {
                c3088a.m16215f();
                c3088a.m16214g(true);
                c3088a.m16216e();
                c3088a.m16217d();
                c3088a.m16219b();
                C2985e m16200c = m16200c(c3088a, map);
                m16200c.m16654m(new C3105i(true));
                return m16200c;
            } catch (C2958d | C2961g unused) {
                if (c2961g == null) {
                    throw e;
                }
                throw c2961g;
            }
        } catch (C2961g e3) {
            e = null;
            c2961g = e3;
            c3088a.m16215f();
            c3088a.m16214g(true);
            c3088a.m16216e();
            c3088a.m16217d();
            c3088a.m16219b();
            C2985e m16200c2 = m16200c(c3088a, map);
            m16200c2.m16654m(new C3105i(true));
            return m16200c2;
        }
    }
}
