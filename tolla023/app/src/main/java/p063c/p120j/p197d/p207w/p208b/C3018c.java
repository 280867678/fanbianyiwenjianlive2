package p063c.p120j.p197d.p207w.p208b;

import com.umeng.analytics.pro.C6879cb;
import java.util.Map;
import p063c.p120j.p197d.C2958d;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.p203n.C2995a;
import p063c.p120j.p197d.p201u.p203n.C2997c;
import p063c.p120j.p197d.p201u.p203n.C2999e;

/* renamed from: c.j.d.w.b.c */
/* loaded from: classes.dex */
public final class C3018c {

    /* renamed from: a */
    private final C2997c f12635a = new C2997c(C2995a.f12586h);

    /* renamed from: a */
    private void m16535a(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f12635a.m16603a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (C2999e unused) {
            throw C2958d.m16766a();
        }
    }

    /* renamed from: b */
    public C2985e m16534b(C2982b c2982b, Map<EnumC2959e, ?> map) {
        int i;
        byte[] m16545a = new C3016a(c2982b).m16545a();
        m16535a(m16545a, 0, 10, 10, 0);
        int i2 = m16545a[0] & C6879cb.f27188m;
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            m16535a(m16545a, 20, 84, 40, 1);
            m16535a(m16545a, 20, 84, 40, 2);
            i = 94;
        } else if (i2 != 5) {
            throw C2961g.m16765a();
        } else {
            m16535a(m16545a, 20, 68, 56, 1);
            m16535a(m16545a, 20, 68, 56, 2);
            i = 78;
        }
        byte[] bArr = new byte[i];
        System.arraycopy(m16545a, 0, bArr, 0, 10);
        System.arraycopy(m16545a, 20, bArr, 10, bArr.length - 10);
        return C3017b.m16544a(bArr, i2);
    }
}
