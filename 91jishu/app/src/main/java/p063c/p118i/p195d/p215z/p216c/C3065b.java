package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.p215z.p216c.C3082j;

/* renamed from: c.i.d.z.c.b */
/* loaded from: classes.dex */
final class C3065b {

    /* renamed from: a */
    private final int f12787a;

    /* renamed from: b */
    private final byte[] f12788b;

    private C3065b(int i, byte[] bArr) {
        this.f12787a = i;
        this.f12788b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3065b[] m15205b(byte[] bArr, C3082j c3082j, EnumC3078f enumC3078f) {
        if (bArr.length == c3082j.m15179h()) {
            C3082j.C3084b m15181f = c3082j.m15181f(enumC3078f);
            C3082j.C3083a[] m15174a = m15181f.m15174a();
            int i = 0;
            for (C3082j.C3083a c3083a : m15174a) {
                i += c3083a.m15176a();
            }
            C3065b[] c3065bArr = new C3065b[i];
            int i2 = 0;
            for (C3082j.C3083a c3083a2 : m15174a) {
                int i3 = 0;
                while (i3 < c3083a2.m15176a()) {
                    int m15175b = c3083a2.m15175b();
                    c3065bArr[i2] = new C3065b(m15175b, new byte[m15181f.m15173b() + m15175b]);
                    i3++;
                    i2++;
                }
            }
            int length = c3065bArr[0].f12788b.length;
            int i4 = i - 1;
            while (i4 >= 0 && c3065bArr[i4].f12788b.length != length) {
                i4--;
            }
            int i5 = i4 + 1;
            int m15173b = length - m15181f.m15173b();
            int i6 = 0;
            for (int i7 = 0; i7 < m15173b; i7++) {
                int i8 = 0;
                while (i8 < i2) {
                    c3065bArr[i8].f12788b[i7] = bArr[i6];
                    i8++;
                    i6++;
                }
            }
            int i9 = i5;
            while (i9 < i2) {
                c3065bArr[i9].f12788b[m15173b] = bArr[i6];
                i9++;
                i6++;
            }
            int length2 = c3065bArr[0].f12788b.length;
            while (m15173b < length2) {
                int i10 = 0;
                while (i10 < i2) {
                    c3065bArr[i10].f12788b[i10 < i5 ? m15173b : m15173b + 1] = bArr[i6];
                    i10++;
                    i6++;
                }
                m15173b++;
            }
            return c3065bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m15206a() {
        return this.f12788b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15204c() {
        return this.f12787a;
    }
}
