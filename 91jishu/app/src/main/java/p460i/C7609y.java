package p460i;

import java.security.MessageDigest;
import p421f.p425s.C7163g;
import p421f.p435x.p437c.C7261l;
import p460i.p461d0.C7582c;

/* renamed from: i.y */
/* loaded from: classes2.dex */
public final class C7609y extends C7589i {

    /* renamed from: f */
    private final transient byte[][] f30297f;

    /* renamed from: g */
    private final transient int[] f30298g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7609y(byte[][] bArr, int[] iArr) {
        super(C7589i.f30252a.m605e());
        C7261l.m1863e(bArr, "segments");
        C7261l.m1863e(iArr, "directory");
        this.f30297f = bArr;
        this.f30298g = iArr;
    }

    /* renamed from: A */
    private final C7589i m499A() {
        return new C7589i(m486z());
    }

    @Override // p460i.C7589i
    /* renamed from: a */
    public String mo498a() {
        return m499A().mo498a();
    }

    @Override // p460i.C7589i
    /* renamed from: c */
    public C7589i mo497c(String str) {
        C7261l.m1863e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = m487y().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = m488x()[length + i];
            int i4 = m488x()[i];
            messageDigest.update(m487y()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = messageDigest.digest();
        C7261l.m1864d(digest, "digest.digest()");
        return new C7589i(digest);
    }

    @Override // p460i.C7589i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7589i) {
            C7589i c7589i = (C7589i) obj;
            if (c7589i.m597s() == m597s() && mo492m(0, c7589i, 0, m597s())) {
                return true;
            }
        }
        return false;
    }

    @Override // p460i.C7589i
    /* renamed from: g */
    public int mo496g() {
        return m488x()[m487y().length - 1];
    }

    @Override // p460i.C7589i
    public int hashCode() {
        int m604f = m604f();
        if (m604f != 0) {
            return m604f;
        }
        int length = m487y().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = m488x()[length + i];
            int i5 = m488x()[i];
            byte[] bArr = m487y()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        m601o(i2);
        return i2;
    }

    @Override // p460i.C7589i
    /* renamed from: i */
    public String mo495i() {
        return m499A().mo495i();
    }

    @Override // p460i.C7589i
    /* renamed from: j */
    public byte[] mo494j() {
        return m486z();
    }

    @Override // p460i.C7589i
    /* renamed from: k */
    public byte mo493k(int i) {
        C7571c.m684b(m488x()[m487y().length - 1], i, 1L);
        int m644b = C7582c.m644b(this, i);
        return m487y()[m644b][(i - (m644b == 0 ? 0 : m488x()[m644b - 1])) + m488x()[m487y().length + m644b]];
    }

    @Override // p460i.C7589i
    /* renamed from: m */
    public boolean mo492m(int i, C7589i c7589i, int i2, int i3) {
        C7261l.m1863e(c7589i, "other");
        if (i < 0 || i > m597s() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int m644b = C7582c.m644b(this, i);
        while (i < i4) {
            int i5 = m644b == 0 ? 0 : m488x()[m644b - 1];
            int i6 = m488x()[m487y().length + m644b];
            int min = Math.min(i4, (m488x()[m644b] - i5) + i5) - i;
            if (!c7589i.mo491n(i2, m487y()[m644b], i6 + (i - i5), min)) {
                return false;
            }
            i2 += min;
            i += min;
            m644b++;
        }
        return true;
    }

    @Override // p460i.C7589i
    /* renamed from: n */
    public boolean mo491n(int i, byte[] bArr, int i2, int i3) {
        C7261l.m1863e(bArr, "other");
        if (i < 0 || i > m597s() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int m644b = C7582c.m644b(this, i);
        while (i < i4) {
            int i5 = m644b == 0 ? 0 : m488x()[m644b - 1];
            int i6 = m488x()[m487y().length + m644b];
            int min = Math.min(i4, (m488x()[m644b] - i5) + i5) - i;
            if (!C7571c.m685a(m487y()[m644b], i6 + (i - i5), bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            m644b++;
        }
        return true;
    }

    @Override // p460i.C7589i
    public String toString() {
        return m499A().toString();
    }

    @Override // p460i.C7589i
    /* renamed from: u */
    public C7589i mo490u() {
        return m499A().mo490u();
    }

    @Override // p460i.C7589i
    /* renamed from: w */
    public void mo489w(C7584f c7584f, int i, int i2) {
        C7261l.m1863e(c7584f, "buffer");
        int i3 = i2 + i;
        int m644b = C7582c.m644b(this, i);
        while (i < i3) {
            int i4 = m644b == 0 ? 0 : m488x()[m644b - 1];
            int i5 = m488x()[m487y().length + m644b];
            int min = Math.min(i3, (m488x()[m644b] - i4) + i4) - i;
            int i6 = i5 + (i - i4);
            C7606w c7606w = new C7606w(m487y()[m644b], i6, i6 + min, true, false);
            C7606w c7606w2 = c7584f.f30248a;
            if (c7606w2 == null) {
                c7606w.f30291h = c7606w;
                c7606w.f30290g = c7606w;
                c7584f.f30248a = c7606w;
            } else {
                C7261l.m1865c(c7606w2);
                C7606w c7606w3 = c7606w2.f30291h;
                C7261l.m1865c(c7606w3);
                c7606w3.m506c(c7606w);
            }
            i += min;
            m644b++;
        }
        c7584f.m627R(c7584f.m626X() + m597s());
    }

    /* renamed from: x */
    public final int[] m488x() {
        return this.f30298g;
    }

    /* renamed from: y */
    public final byte[][] m487y() {
        return this.f30297f;
    }

    /* renamed from: z */
    public byte[] m486z() {
        byte[] bArr = new byte[m597s()];
        int length = m487y().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = m488x()[length + i];
            int i5 = m488x()[i];
            int i6 = i5 - i2;
            C7163g.m2033c(m487y()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }
}
