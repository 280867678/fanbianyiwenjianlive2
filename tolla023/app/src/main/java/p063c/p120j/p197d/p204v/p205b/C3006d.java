package p063c.p120j.p197d.p204v.p205b;

import p063c.p120j.p197d.C2958d;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.p203n.C2995a;
import p063c.p120j.p197d.p201u.p203n.C2997c;
import p063c.p120j.p197d.p201u.p203n.C2999e;

/* renamed from: c.j.d.v.b.d */
/* loaded from: classes.dex */
public final class C3006d {

    /* renamed from: a */
    private final C2997c f12612a = new C2997c(C2995a.f12584f);

    /* renamed from: a */
    private void m16573a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f12612a.m16603a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (C2999e unused) {
            throw C2958d.m16766a();
        }
    }

    /* renamed from: b */
    public C2985e m16572b(C2982b c2982b) {
        C3001a c3001a = new C3001a(c2982b);
        C3002b[] m16584b = C3002b.m16584b(c3001a.m16593c(), c3001a.m16594b());
        int i = 0;
        for (C3002b c3002b : m16584b) {
            i += c3002b.m16583c();
        }
        byte[] bArr = new byte[i];
        int length = m16584b.length;
        for (int i2 = 0; i2 < length; i2++) {
            C3002b c3002b2 = m16584b[i2];
            byte[] m16585a = c3002b2.m16585a();
            int m16583c = c3002b2.m16583c();
            m16573a(m16585a, m16583c);
            for (int i3 = 0; i3 < m16583c; i3++) {
                bArr[(i3 * length) + i2] = m16585a[i3];
            }
        }
        return C3003c.m16582a(bArr);
    }
}
