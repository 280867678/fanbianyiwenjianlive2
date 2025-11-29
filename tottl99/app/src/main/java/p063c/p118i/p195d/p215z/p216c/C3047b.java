package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.p215z.p216c.C3064j;

/* renamed from: c.i.d.z.c.b */
/* loaded from: classes.dex */
final class C3047b {

    /* renamed from: a */
    private final int f12781a;

    /* renamed from: b */
    private final byte[] f12782b;

    private C3047b(int i, byte[] bArr) {
        this.f12781a = i;
        this.f12782b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3047b[] m14553b(byte[] bArr, C3064j c3064j, EnumC3060f enumC3060f) {
        if (bArr.length == c3064j.mo10462h()) {
            C3064j.C3066b mo10461f = c3064j.mo10461f(enumC3060f);
            C3064j.C3065a[] mo10467a = mo10461f.mo10467a();
            int i = 0;
            for (C3064j.C3065a c3065a : mo10467a) {
                i += c3065a.mo10465a();
            }
            C3047b[] c3047bArr = new C3047b[i];
            int i2 = 0;
            for (C3064j.C3065a c3065a2 : mo10467a) {
                int i3 = 0;
                while (i3 < c3065a2.mo10465a()) {
                    int mo10466b = c3065a2.mo10466b();
                    c3047bArr[i2] = new C3047b(mo10466b, new byte[mo10461f.mo10468b() + mo10466b]);
                    i3++;
                    i2++;
                }
            }
            int length = c3047bArr[0].f12782b.length;
            int i4 = i - 1;
            while (i4 >= 0 && c3047bArr[i4].f12782b.length != length) {
                i4--;
            }
            int i5 = i4 + 1;
            int mo10468b = length - mo10461f.mo10468b();
            int i6 = 0;
            for (int i7 = 0; i7 < mo10468b; i7++) {
                int i8 = 0;
                while (i8 < i2) {
                    c3047bArr[i8].f12782b[i7] = bArr[i6];
                    i8++;
                    i6++;
                }
            }
            int i9 = i5;
            while (i9 < i2) {
                c3047bArr[i9].f12782b[mo10468b] = bArr[i6];
                i9++;
                i6++;
            }
            int length2 = c3047bArr[0].f12782b.length;
            while (mo10468b < length2) {
                int i10 = 0;
                while (i10 < i2) {
                    c3047bArr[i10].f12782b[i10 < i5 ? mo10468b : mo10468b + 1] = bArr[i6];
                    i10++;
                    i6++;
                }
                mo10468b++;
            }
            return c3047bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] mo10445a() {
        return this.f12782b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10446c() {
        return this.f12781a;
    }
}
