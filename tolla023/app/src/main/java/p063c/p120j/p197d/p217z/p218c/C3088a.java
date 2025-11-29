package p063c.p120j.p197d.p217z.p218c;

import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.z.c.a */
/* loaded from: classes.dex */
final class C3088a {

    /* renamed from: a */
    private final C2982b f12811a;

    /* renamed from: b */
    private C3106j f12812b;

    /* renamed from: c */
    private C3103g f12813c;

    /* renamed from: d */
    private boolean f12814d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3088a(C2982b c2982b) {
        int m16679g = c2982b.m16679g();
        if (m16679g < 21 || (m16679g & 3) != 1) {
            throw C2961g.m16765a();
        }
        this.f12811a = c2982b;
    }

    /* renamed from: a */
    private int m16220a(int i, int i2, int i3) {
        return this.f12814d ? this.f12811a.m16682d(i2, i) : this.f12811a.m16682d(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m16219b() {
        int i = 0;
        while (i < this.f12811a.m16676j()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f12811a.m16679g(); i3++) {
                if (this.f12811a.m16682d(i, i3) != this.f12811a.m16682d(i3, i)) {
                    this.f12811a.m16683c(i3, i);
                    this.f12811a.m16683c(i, i3);
                }
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m16218c() {
        C3103g m16217d = m16217d();
        C3106j m16216e = m16216e();
        EnumC3090c enumC3090c = EnumC3090c.values()[m16217d.m16197c()];
        int m16679g = this.f12811a.m16679g();
        enumC3090c.unmaskBitMatrix(this.f12811a, m16679g);
        C2982b m16193a = m16216e.m16193a();
        byte[] bArr = new byte[m16216e.m16186h()];
        int i = m16679g - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < m16679g; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!m16193a.m16682d(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.f12811a.m16682d(i9, i7)) {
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
        if (i3 == m16216e.m16186h()) {
            return bArr;
        }
        throw C2961g.m16765a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C3103g m16217d() {
        C3103g c3103g = this.f12813c;
        if (c3103g != null) {
            return c3103g;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m16220a(i3, 8, i2);
        }
        int m16220a = m16220a(8, 7, m16220a(8, 8, m16220a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            m16220a = m16220a(8, i4, m16220a);
        }
        int m16679g = this.f12811a.m16679g();
        int i5 = m16679g - 7;
        for (int i6 = m16679g - 1; i6 >= i5; i6--) {
            i = m16220a(8, i6, i);
        }
        for (int i7 = m16679g - 8; i7 < m16679g; i7++) {
            i = m16220a(i7, 8, i);
        }
        C3103g m16199a = C3103g.m16199a(m16220a, i);
        this.f12813c = m16199a;
        if (m16199a == null) {
            throw C2961g.m16765a();
        }
        return m16199a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C3106j m16216e() {
        C3106j c3106j = this.f12812b;
        if (c3106j != null) {
            return c3106j;
        }
        int m16679g = this.f12811a.m16679g();
        int i = (m16679g - 17) / 4;
        if (i <= 6) {
            return C3106j.m16185i(i);
        }
        int i2 = m16679g - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = m16679g - 9; i6 >= i2; i6--) {
                i4 = m16220a(i6, i5, i4);
            }
        }
        C3106j m16191c = C3106j.m16191c(i4);
        if (m16191c != null && m16191c.m16189e() == m16679g) {
            this.f12812b = m16191c;
            return m16191c;
        }
        for (int i7 = 5; i7 >= 0; i7--) {
            for (int i8 = m16679g - 9; i8 >= i2; i8--) {
                i3 = m16220a(i7, i8, i3);
            }
        }
        C3106j m16191c2 = C3106j.m16191c(i3);
        if (m16191c2 == null || m16191c2.m16189e() != m16679g) {
            throw C2961g.m16765a();
        }
        this.f12812b = m16191c2;
        return m16191c2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m16215f() {
        if (this.f12813c == null) {
            return;
        }
        EnumC3090c.values()[this.f12813c.m16197c()].unmaskBitMatrix(this.f12811a, this.f12811a.m16679g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m16214g(boolean z) {
        this.f12812b = null;
        this.f12813c = null;
        this.f12814d = z;
    }
}
