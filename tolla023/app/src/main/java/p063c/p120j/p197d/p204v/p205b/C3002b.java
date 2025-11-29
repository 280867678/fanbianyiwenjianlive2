package p063c.p120j.p197d.p204v.p205b;

import p063c.p120j.p197d.p204v.p205b.C3007e;

/* renamed from: c.j.d.v.b.b */
/* loaded from: classes.dex */
final class C3002b {

    /* renamed from: a */
    private final int f12604a;

    /* renamed from: b */
    private final byte[] f12605b;

    private C3002b(int i, byte[] bArr) {
        this.f12604a = i;
        this.f12605b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3002b[] m16584b(byte[] bArr, C3007e c3007e) {
        C3007e.C3010c m16568d = c3007e.m16568d();
        C3007e.C3009b[] m16560a = m16568d.m16560a();
        int i = 0;
        for (C3007e.C3009b c3009b : m16560a) {
            i += c3009b.m16562a();
        }
        C3002b[] c3002bArr = new C3002b[i];
        int i2 = 0;
        for (C3007e.C3009b c3009b2 : m16560a) {
            int i3 = 0;
            while (i3 < c3009b2.m16562a()) {
                int m16561b = c3009b2.m16561b();
                c3002bArr[i2] = new C3002b(m16561b, new byte[m16568d.m16559b() + m16561b]);
                i3++;
                i2++;
            }
        }
        int length = c3002bArr[0].f12605b.length - m16568d.m16559b();
        int i4 = length - 1;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = 0;
            while (i7 < i2) {
                c3002bArr[i7].f12605b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        boolean z = c3007e.m16563i() == 24;
        int i8 = z ? 8 : i2;
        int i9 = 0;
        while (i9 < i8) {
            c3002bArr[i9].f12605b[i4] = bArr[i5];
            i9++;
            i5++;
        }
        int length2 = c3002bArr[0].f12605b.length;
        while (length < length2) {
            int i10 = 0;
            while (i10 < i2) {
                int i11 = z ? (i10 + 8) % i2 : i10;
                c3002bArr[i11].f12605b[(!z || i11 <= 7) ? length : length - 1] = bArr[i5];
                i10++;
                i5++;
            }
            length++;
        }
        if (i5 == bArr.length) {
            return c3002bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m16585a() {
        return this.f12605b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16583c() {
        return this.f12604a;
    }
}
