package p063c.p118i.p195d.p202v.p203b;

import p063c.p118i.p195d.p202v.p203b.C2965e;

/* renamed from: c.i.d.v.b.b */
/* loaded from: classes.dex */
final class C2960b {

    /* renamed from: a */
    private final int f12570a;

    /* renamed from: b */
    private final byte[] f12571b;

    private C2960b(int i, byte[] bArr) {
        this.f12570a = i;
        this.f12571b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2960b[] m14143b(byte[] bArr, C2965e c2965e) {
        C2965e.C2968c mo10260d = c2965e.mo10260d();
        C2965e.C2967b[] mo10268a = mo10260d.mo10268a();
        int i = 0;
        for (C2965e.C2967b c2967b : mo10268a) {
            i += c2967b.mo10266a();
        }
        C2960b[] c2960bArr = new C2960b[i];
        int i2 = 0;
        for (C2965e.C2967b c2967b2 : mo10268a) {
            int i3 = 0;
            while (i3 < c2967b2.mo10266a()) {
                int mo10267b = c2967b2.mo10267b();
                c2960bArr[i2] = new C2960b(mo10267b, new byte[mo10260d.mo10269b() + mo10267b]);
                i3++;
                i2++;
            }
        }
        int length = c2960bArr[0].f12571b.length - mo10260d.mo10269b();
        int i4 = length - 1;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = 0;
            while (i7 < i2) {
                c2960bArr[i7].f12571b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        boolean z = c2965e.mo10264i() == 24;
        int i8 = z ? 8 : i2;
        int i9 = 0;
        while (i9 < i8) {
            c2960bArr[i9].f12571b[i4] = bArr[i5];
            i9++;
            i5++;
        }
        int length2 = c2960bArr[0].f12571b.length;
        while (length < length2) {
            int i10 = 0;
            while (i10 < i2) {
                int i11 = z ? (i10 + 8) % i2 : i10;
                c2960bArr[i11].f12571b[(!z || i11 <= 7) ? length : length - 1] = bArr[i5];
                i10++;
                i5++;
            }
            length++;
        }
        if (i5 == bArr.length) {
            return c2960bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] mo10255a() {
        return this.f12571b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10256c() {
        return this.f12570a;
    }
}
