package p063c.p118i.p195d.p202v.p203b;

import p063c.p118i.p195d.C2934d;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.p201n.C2971a;
import p063c.p118i.p195d.p199u.p201n.C2973c;
import p063c.p118i.p195d.p199u.p201n.C2975e;

/* renamed from: c.i.d.v.b.d */
/* loaded from: classes.dex */
public final class C2982d {

    /* renamed from: a */
    private final C2973c f12584a = new C2973c(C2971a.f12556f);

    /* renamed from: a */
    private void m15566a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f12584a.m15596a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (C2975e unused) {
            throw C2934d.m15759a();
        }
    }

    /* renamed from: b */
    public C2961e m15565b(C2958b c2958b) {
        C2977a c2977a = new C2977a(c2958b);
        C2978b[] m15577b = C2978b.m15577b(c2977a.m15586c(), c2977a.m15587b());
        int i = 0;
        for (C2978b c2978b : m15577b) {
            i += c2978b.m15576c();
        }
        byte[] bArr = new byte[i];
        int length = m15577b.length;
        for (int i2 = 0; i2 < length; i2++) {
            C2978b c2978b2 = m15577b[i2];
            byte[] m15578a = c2978b2.m15578a();
            int m15576c = c2978b2.m15576c();
            m15566a(m15578a, m15576c);
            for (int i3 = 0; i3 < m15576c; i3++) {
                bArr[(i3 * length) + i2] = m15578a[i3];
            }
        }
        return C2979c.m15575a(bArr);
    }
}
