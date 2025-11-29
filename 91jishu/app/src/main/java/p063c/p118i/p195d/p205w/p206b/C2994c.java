package p063c.p118i.p195d.p205w.p206b;

import com.umeng.analytics.pro.C6537cb;
import java.util.Map;
import p063c.p118i.p195d.C2934d;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.p201n.C2971a;
import p063c.p118i.p195d.p199u.p201n.C2973c;
import p063c.p118i.p195d.p199u.p201n.C2975e;

/* renamed from: c.i.d.w.b.c */
/* loaded from: classes.dex */
public final class C2994c {

    /* renamed from: a */
    private final C2973c f12607a = new C2973c(C2971a.f12558h);

    /* renamed from: a */
    private void m15528a(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f12607a.m15596a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (C2975e unused) {
            throw C2934d.m15759a();
        }
    }

    /* renamed from: b */
    public C2961e m15527b(C2958b c2958b, Map<EnumC2935e, ?> map) {
        int i;
        byte[] m15538a = new C2992a(c2958b).m15538a();
        m15528a(m15538a, 0, 10, 10, 0);
        int i2 = m15538a[0] & C6537cb.f26430m;
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            m15528a(m15538a, 20, 84, 40, 1);
            m15528a(m15538a, 20, 84, 40, 2);
            i = 94;
        } else if (i2 != 5) {
            throw C2937g.m15758a();
        } else {
            m15528a(m15538a, 20, 68, 56, 1);
            m15528a(m15538a, 20, 68, 56, 2);
            i = 78;
        }
        byte[] bArr = new byte[i];
        System.arraycopy(m15538a, 0, bArr, 0, 10);
        System.arraycopy(m15538a, 20, bArr, 10, bArr.length - 10);
        return C2993b.m15537a(bArr, i2);
    }
}
