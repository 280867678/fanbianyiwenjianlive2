package p063c.p118i.p195d.p205w.p206b;

import com.umeng.analytics.pro.C6510cb;
import java.util.Map;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.p201n.C2953a;
import p063c.p118i.p195d.p199u.p201n.C2955c;
import p063c.p118i.p195d.p199u.p201n.C2957e;

/* renamed from: c.i.d.w.b.c */
/* loaded from: classes.dex */
public final class C2976c {

    /* renamed from: a */
    private final C2955c f12601a = new C2955c(C2953a.f12552h);

    /* renamed from: a */
    private void m14194a(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f12601a.mo10251a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (C2957e unused) {
            throw C2916d.m13950a();
        }
    }

    /* renamed from: b */
    public C2943e mo10278b(C2940b c2940b, Map<EnumC2917e, ?> map) {
        int i;
        byte[] mo10277a = new C2974a(c2940b).mo10277a();
        m14194a(mo10277a, 0, 10, 10, 0);
        int i2 = mo10277a[0] & C6510cb.f24269m;
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            m14194a(mo10277a, 20, 84, 40, 1);
            m14194a(mo10277a, 20, 84, 40, 2);
            i = 94;
        } else if (i2 != 5) {
            throw C2919g.m13951a();
        } else {
            m14194a(mo10277a, 20, 68, 56, 1);
            m14194a(mo10277a, 20, 68, 56, 2);
            i = 78;
        }
        byte[] bArr = new byte[i];
        System.arraycopy(mo10277a, 0, bArr, 0, 10);
        System.arraycopy(mo10277a, 20, bArr, 10, bArr.length - 10);
        return C2975b.m14185a(bArr, i2);
    }
}
