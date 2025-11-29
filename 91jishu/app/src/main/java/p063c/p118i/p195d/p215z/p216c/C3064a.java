package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.z.c.a */
/* loaded from: classes.dex */
final class C3064a {

    /* renamed from: a */
    private final C2958b f12783a;

    /* renamed from: b */
    private C3082j f12784b;

    /* renamed from: c */
    private C3079g f12785c;

    /* renamed from: d */
    private boolean f12786d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3064a(C2958b c2958b) {
        int m15672g = c2958b.m15672g();
        if (m15672g < 21 || (m15672g & 3) != 1) {
            throw C2937g.m15758a();
        }
        this.f12783a = c2958b;
    }

    /* renamed from: a */
    private int m15213a(int i, int i2, int i3) {
        return this.f12786d ? this.f12783a.m15675d(i2, i) : this.f12783a.m15675d(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15212b() {
        int i = 0;
        while (i < this.f12783a.m15669j()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f12783a.m15672g(); i3++) {
                if (this.f12783a.m15675d(i, i3) != this.f12783a.m15675d(i3, i)) {
                    this.f12783a.m15676c(i3, i);
                    this.f12783a.m15676c(i, i3);
                }
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m15211c() {
        C3079g m15210d = m15210d();
        C3082j m15209e = m15209e();
        EnumC3066c enumC3066c = EnumC3066c.values()[m15210d.m15190c()];
        int m15672g = this.f12783a.m15672g();
        enumC3066c.unmaskBitMatrix(this.f12783a, m15672g);
        C2958b m15186a = m15209e.m15186a();
        byte[] bArr = new byte[m15209e.m15179h()];
        int i = m15672g - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < m15672g; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!m15186a.m15675d(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.f12783a.m15675d(i9, i7)) {
                            i5 |= 1;
                        }
                        if (i4 == 8) {
                            bArr[i3] = (byte) i5;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == m15209e.m15179h()) {
            return bArr;
        }
        throw C2937g.m15758a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C3079g m15210d() {
        C3079g c3079g = this.f12785c;
        if (c3079g != null) {
            return c3079g;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m15213a(i3, 8, i2);
        }
        int m15213a = m15213a(8, 7, m15213a(8, 8, m15213a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            m15213a = m15213a(8, i4, m15213a);
        }
        int m15672g = this.f12783a.m15672g();
        int i5 = m15672g - 7;
        for (int i6 = m15672g - 1; i6 >= i5; i6--) {
            i = m15213a(8, i6, i);
        }
        for (int i7 = m15672g - 8; i7 < m15672g; i7++) {
            i = m15213a(i7, 8, i);
        }
        C3079g m15192a = C3079g.m15192a(m15213a, i);
        this.f12785c = m15192a;
        if (m15192a == null) {
            throw C2937g.m15758a();
        }
        return m15192a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C3082j m15209e() {
        C3082j c3082j = this.f12784b;
        if (c3082j != null) {
            return c3082j;
        }
        int m15672g = this.f12783a.m15672g();
        int i = (m15672g - 17) / 4;
        if (i <= 6) {
            return C3082j.m15178i(i);
        }
        int i2 = m15672g - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = m15672g - 9; i6 >= i2; i6--) {
                i4 = m15213a(i6, i5, i4);
            }
        }
        C3082j m15184c = C3082j.m15184c(i4);
        if (m15184c != null && m15184c.m15182e() == m15672g) {
            this.f12784b = m15184c;
            return m15184c;
        }
        for (int i7 = 5; i7 >= 0; i7--) {
            for (int i8 = m15672g - 9; i8 >= i2; i8--) {
                i3 = m15213a(i7, i8, i3);
            }
        }
        C3082j m15184c2 = C3082j.m15184c(i3);
        if (m15184c2 == null || m15184c2.m15182e() != m15672g) {
            throw C2937g.m15758a();
        }
        this.f12784b = m15184c2;
        return m15184c2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m15208f() {
        if (this.f12785c == null) {
            return;
        }
        EnumC3066c.values()[this.f12785c.m15190c()].unmaskBitMatrix(this.f12783a, this.f12783a.m15672g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m15207g(boolean z) {
        this.f12784b = null;
        this.f12785c = null;
        this.f12786d = z;
    }
}
