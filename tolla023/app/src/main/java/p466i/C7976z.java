package p466i;

import java.security.MessageDigest;
import p426f.p430s.C7505g;
import p426f.p440x.p442c.C7603l;
import p466i.p467e0.C7948c;

/* renamed from: i.z */
/* loaded from: classes2.dex */
public final class C7976z extends C7955i {

    /* renamed from: f */
    private final transient byte[][] f31169f;

    /* renamed from: g */
    private final transient int[] f31170g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7976z(byte[][] bArr, int[] iArr) {
        super(C7955i.f31121a.m643e());
        C7603l.m1980e(bArr, "segments");
        C7603l.m1980e(iArr, "directory");
        this.f31169f = bArr;
        this.f31170g = iArr;
    }

    /* renamed from: A */
    private final C7955i m529A() {
        return new C7955i(m516z());
    }

    @Override // p466i.C7955i
    /* renamed from: a */
    public String mo528a() {
        return m529A().mo528a();
    }

    @Override // p466i.C7955i
    /* renamed from: c */
    public C7955i mo527c(String str) {
        C7603l.m1980e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = m517y().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = m518x()[length + i];
            int i4 = m518x()[i];
            messageDigest.update(m517y()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = messageDigest.digest();
        C7603l.m1981d(digest, "digest.digest()");
        return new C7955i(digest);
    }

    @Override // p466i.C7955i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7955i) {
            C7955i c7955i = (C7955i) obj;
            if (c7955i.m635s() == m635s() && mo522m(0, c7955i, 0, m635s())) {
                return true;
            }
        }
        return false;
    }

    @Override // p466i.C7955i
    /* renamed from: g */
    public int mo526g() {
        return m518x()[m517y().length - 1];
    }

    @Override // p466i.C7955i
    public int hashCode() {
        int m642f = m642f();
        if (m642f != 0) {
            return m642f;
        }
        int length = m517y().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = m518x()[length + i];
            int i5 = m518x()[i];
            byte[] bArr = m517y()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        m639o(i2);
        return i2;
    }

    @Override // p466i.C7955i
    /* renamed from: i */
    public String mo525i() {
        return m529A().mo525i();
    }

    @Override // p466i.C7955i
    /* renamed from: j */
    public byte[] mo524j() {
        return m516z();
    }

    @Override // p466i.C7955i
    /* renamed from: k */
    public byte mo523k(int i) {
        C7935c.m729b(m518x()[m517y().length - 1], i, 1L);
        int m690b = C7948c.m690b(this, i);
        return m517y()[m690b][(i - (m690b == 0 ? 0 : m518x()[m690b - 1])) + m518x()[m517y().length + m690b]];
    }

    @Override // p466i.C7955i
    /* renamed from: m */
    public boolean mo522m(int i, C7955i c7955i, int i2, int i3) {
        C7603l.m1980e(c7955i, "other");
        if (i < 0 || i > m635s() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int m690b = C7948c.m690b(this, i);
        while (i < i4) {
            int i5 = m690b == 0 ? 0 : m518x()[m690b - 1];
            int i6 = m518x()[m517y().length + m690b];
            int min = Math.min(i4, (m518x()[m690b] - i5) + i5) - i;
            if (!c7955i.mo521n(i2, m517y()[m690b], i6 + (i - i5), min)) {
                return false;
            }
            i2 += min;
            i += min;
            m690b++;
        }
        return true;
    }

    @Override // p466i.C7955i
    /* renamed from: n */
    public boolean mo521n(int i, byte[] bArr, int i2, int i3) {
        C7603l.m1980e(bArr, "other");
        if (i < 0 || i > m635s() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int m690b = C7948c.m690b(this, i);
        while (i < i4) {
            int i5 = m690b == 0 ? 0 : m518x()[m690b - 1];
            int i6 = m518x()[m517y().length + m690b];
            int min = Math.min(i4, (m518x()[m690b] - i5) + i5) - i;
            if (!C7935c.m730a(m517y()[m690b], i6 + (i - i5), bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            m690b++;
        }
        return true;
    }

    @Override // p466i.C7955i
    public String toString() {
        return m529A().toString();
    }

    @Override // p466i.C7955i
    /* renamed from: u */
    public C7955i mo520u() {
        return m529A().mo520u();
    }

    @Override // p466i.C7955i
    /* renamed from: w */
    public void mo519w(C7949f c7949f, int i, int i2) {
        C7603l.m1980e(c7949f, "buffer");
        int i3 = i2 + i;
        int m690b = C7948c.m690b(this, i);
        while (i < i3) {
            int i4 = m690b == 0 ? 0 : m518x()[m690b - 1];
            int i5 = m518x()[m517y().length + m690b];
            int min = Math.min(i3, (m518x()[m690b] - i4) + i4) - i;
            int i6 = i5 + (i - i4);
            C7973x c7973x = new C7973x(m517y()[m690b], i6, i6 + min, true, false);
            C7973x c7973x2 = c7949f.f31110a;
            if (c7973x2 == null) {
                c7973x.f31163h = c7973x;
                c7973x.f31162g = c7973x;
                c7949f.f31110a = c7973x;
            } else {
                C7603l.m1982c(c7973x2);
                C7973x c7973x3 = c7973x2.f31163h;
                C7603l.m1982c(c7973x3);
                c7973x3.m537c(c7973x);
            }
            i += min;
            m690b++;
        }
        c7949f.m668c0(c7949f.m666d0() + m635s());
    }

    /* renamed from: x */
    public final int[] m518x() {
        return this.f31170g;
    }

    /* renamed from: y */
    public final byte[][] m517y() {
        return this.f31169f;
    }

    /* renamed from: z */
    public byte[] m516z() {
        byte[] bArr = new byte[m635s()];
        int length = m517y().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = m518x()[length + i];
            int i5 = m518x()[i];
            int i6 = i5 - i2;
            C7505g.m2157c(m517y()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }
}
