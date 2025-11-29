package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.z.c.a */
/* loaded from: classes.dex */
final class C3046a {

    /* renamed from: a */
    private final C2940b f12777a;

    /* renamed from: b */
    private C3064j f12778b;

    /* renamed from: c */
    private C3061g f12779c;

    /* renamed from: d */
    private boolean f12780d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3046a(C2940b c2940b) {
        int mo10193g = c2940b.mo10193g();
        if (mo10193g < 21 || (mo10193g & 3) != 1) {
            throw C2919g.m13951a();
        }
        this.f12777a = c2940b;
    }

    /* renamed from: a */
    private int m14546a(int i, int i2, int i3) {
        return this.f12780d ? this.f12777a.mo10189d(i2, i) : this.f12777a.mo10189d(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo10439b() {
        int i = 0;
        while (i < this.f12777a.mo10197j()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f12777a.mo10193g(); i3++) {
                if (this.f12777a.mo10189d(i, i3) != this.f12777a.mo10189d(i3, i)) {
                    this.f12777a.mo10187c(i3, i);
                    this.f12777a.mo10187c(i, i3);
                }
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] mo10440c() {
        C3061g mo10441d = mo10441d();
        C3064j mo10442e = mo10442e();
        EnumC3048c enumC3048c = EnumC3048c.values()[mo10441d.mo10451c()];
        int mo10193g = this.f12777a.mo10193g();
        enumC3048c.unmaskBitMatrix(this.f12777a, mo10193g);
        C2940b mo10458a = mo10442e.mo10458a();
        byte[] bArr = new byte[mo10442e.mo10462h()];
        int i = mo10193g - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < mo10193g; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!mo10458a.mo10189d(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.f12777a.mo10189d(i9, i7)) {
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
        if (i3 == mo10442e.mo10462h()) {
            return bArr;
        }
        throw C2919g.m13951a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C3061g mo10441d() {
        C3061g c3061g = this.f12779c;
        if (c3061g != null) {
            return c3061g;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = m14546a(i3, 8, i2);
        }
        int m14546a = m14546a(8, 7, m14546a(8, 8, m14546a(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            m14546a = m14546a(8, i4, m14546a);
        }
        int mo10193g = this.f12777a.mo10193g();
        int i5 = mo10193g - 7;
        for (int i6 = mo10193g - 1; i6 >= i5; i6--) {
            i = m14546a(8, i6, i);
        }
        for (int i7 = mo10193g - 8; i7 < mo10193g; i7++) {
            i = m14546a(i7, 8, i);
        }
        C3061g m14567a = C3061g.m14567a(m14546a, i);
        this.f12779c = m14567a;
        if (m14567a == null) {
            throw C2919g.m13951a();
        }
        return m14567a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C3064j mo10442e() {
        C3064j c3064j = this.f12778b;
        if (c3064j != null) {
            return c3064j;
        }
        int mo10193g = this.f12777a.mo10193g();
        int i = (mo10193g - 17) / 4;
        if (i <= 6) {
            return C3064j.m14576i(i);
        }
        int i2 = mo10193g - 11;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = mo10193g - 9; i6 >= i2; i6--) {
                i4 = m14546a(i6, i5, i4);
            }
        }
        C3064j m14574c = C3064j.m14574c(i4);
        if (m14574c != null && m14574c.mo10460e() == mo10193g) {
            this.f12778b = m14574c;
            return m14574c;
        }
        for (int i7 = 5; i7 >= 0; i7--) {
            for (int i8 = mo10193g - 9; i8 >= i2; i8--) {
                i3 = m14546a(i7, i8, i3);
            }
        }
        C3064j m14574c2 = C3064j.m14574c(i3);
        if (m14574c2 == null || m14574c2.mo10460e() != mo10193g) {
            throw C2919g.m13951a();
        }
        this.f12778b = m14574c2;
        return m14574c2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo10443f() {
        if (this.f12779c == null) {
            return;
        }
        EnumC3048c.values()[this.f12779c.mo10451c()].unmaskBitMatrix(this.f12777a, this.f12777a.mo10193g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo10444g(boolean z) {
        this.f12778b = null;
        this.f12779c = null;
        this.f12780d = z;
    }
}
