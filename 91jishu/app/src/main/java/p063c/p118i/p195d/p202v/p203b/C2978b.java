package p063c.p118i.p195d.p202v.p203b;

import p063c.p118i.p195d.p202v.p203b.C2983e;

/* renamed from: c.i.d.v.b.b */
/* loaded from: classes.dex */
final class C2978b {

    /* renamed from: a */
    private final int f12576a;

    /* renamed from: b */
    private final byte[] f12577b;

    private C2978b(int i, byte[] bArr) {
        this.f12576a = i;
        this.f12577b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2978b[] m15577b(byte[] bArr, C2983e c2983e) {
        C2983e.C2986c m15561d = c2983e.m15561d();
        C2983e.C2985b[] m15553a = m15561d.m15553a();
        int i = 0;
        for (C2983e.C2985b c2985b : m15553a) {
            i += c2985b.m15555a();
        }
        C2978b[] c2978bArr = new C2978b[i];
        int i2 = 0;
        for (C2983e.C2985b c2985b2 : m15553a) {
            int i3 = 0;
            while (i3 < c2985b2.m15555a()) {
                int m15554b = c2985b2.m15554b();
                c2978bArr[i2] = new C2978b(m15554b, new byte[m15561d.m15552b() + m15554b]);
                i3++;
                i2++;
            }
        }
        int length = c2978bArr[0].f12577b.length - m15561d.m15552b();
        int i4 = length - 1;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = 0;
            while (i7 < i2) {
                c2978bArr[i7].f12577b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        boolean z = c2983e.m15556i() == 24;
        int i8 = z ? 8 : i2;
        int i9 = 0;
        while (i9 < i8) {
            c2978bArr[i9].f12577b[i4] = bArr[i5];
            i9++;
            i5++;
        }
        int length2 = c2978bArr[0].f12577b.length;
        while (length < length2) {
            int i10 = 0;
            while (i10 < i2) {
                int i11 = z ? (i10 + 8) % i2 : i10;
                c2978bArr[i11].f12577b[(!z || i11 <= 7) ? length : length - 1] = bArr[i5];
                i10++;
                i5++;
            }
            length++;
        }
        if (i5 == bArr.length) {
            return c2978bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m15578a() {
        return this.f12577b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15576c() {
        return this.f12576a;
    }
}
