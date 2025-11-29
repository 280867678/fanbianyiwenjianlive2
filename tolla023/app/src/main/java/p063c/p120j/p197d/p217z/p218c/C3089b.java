package p063c.p120j.p197d.p217z.p218c;

import p063c.p120j.p197d.p217z.p218c.C3106j;

/* renamed from: c.j.d.z.c.b */
/* loaded from: classes.dex */
final class C3089b {

    /* renamed from: a */
    private final int f12815a;

    /* renamed from: b */
    private final byte[] f12816b;

    private C3089b(int i, byte[] bArr) {
        this.f12815a = i;
        this.f12816b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3089b[] m16212b(byte[] bArr, C3106j c3106j, EnumC3102f enumC3102f) {
        if (bArr.length == c3106j.m16186h()) {
            C3106j.C3108b m16188f = c3106j.m16188f(enumC3102f);
            C3106j.C3107a[] m16181a = m16188f.m16181a();
            int i = 0;
            for (C3106j.C3107a c3107a : m16181a) {
                i += c3107a.m16183a();
            }
            C3089b[] c3089bArr = new C3089b[i];
            int i2 = 0;
            for (C3106j.C3107a c3107a2 : m16181a) {
                int i3 = 0;
                while (i3 < c3107a2.m16183a()) {
                    int m16182b = c3107a2.m16182b();
                    c3089bArr[i2] = new C3089b(m16182b, new byte[m16188f.m16180b() + m16182b]);
                    i3++;
                    i2++;
                }
            }
            int length = c3089bArr[0].f12816b.length;
            int i4 = i - 1;
            while (i4 >= 0 && c3089bArr[i4].f12816b.length != length) {
                i4--;
            }
            int i5 = i4 + 1;
            int m16180b = length - m16188f.m16180b();
            int i6 = 0;
            for (int i7 = 0; i7 < m16180b; i7++) {
                int i8 = 0;
                while (i8 < i2) {
                    c3089bArr[i8].f12816b[i7] = bArr[i6];
                    i8++;
                    i6++;
                }
            }
            int i9 = i5;
            while (i9 < i2) {
                c3089bArr[i9].f12816b[m16180b] = bArr[i6];
                i9++;
                i6++;
            }
            int length2 = c3089bArr[0].f12816b.length;
            while (m16180b < length2) {
                int i10 = 0;
                while (i10 < i2) {
                    c3089bArr[i10].f12816b[i10 < i5 ? m16180b : m16180b + 1] = bArr[i6];
                    i10++;
                    i6++;
                }
                m16180b++;
            }
            return c3089bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m16213a() {
        return this.f12816b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16211c() {
        return this.f12815a;
    }
}
