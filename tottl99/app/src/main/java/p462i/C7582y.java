package p462i;

import java.security.MessageDigest;
import p423f.p427s.C7136g;
import p423f.p437x.p439c.C7234l;
import p462i.p463d0.C7555c;

/* renamed from: i.y */
/* loaded from: classes2.dex */
public final class C7582y extends C7562i {

    /* renamed from: f */
    private final transient byte[][] f27448f;

    /* renamed from: g */
    private final transient int[] f27449g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7582y(byte[][] bArr, int[] iArr) {
        super(C7562i.f27403a.mo26057e());
        C7234l.m30617e(bArr, "segments");
        C7234l.m30617e(iArr, "directory");
        this.f27448f = bArr;
        this.f27449g = iArr;
    }

    /* renamed from: A */
    private final C7562i m32269A() {
        return new C7562i(mo26124z());
    }

    @Override // p462i.C7562i
    /* renamed from: a */
    public String mo26052a() {
        return m32269A().mo26052a();
    }

    @Override // p462i.C7562i
    /* renamed from: c */
    public C7562i mo26054c(String str) {
        C7234l.m30617e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = mo26123y().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = mo26122x()[length + i];
            int i4 = mo26122x()[i];
            messageDigest.update(mo26123y()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = messageDigest.digest();
        C7234l.m30616d(digest, "digest.digest()");
        return new C7562i(digest);
    }

    @Override // p462i.C7562i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7562i) {
            C7562i c7562i = (C7562i) obj;
            if (c7562i.mo26073s() == mo26073s() && mo26067m(0, c7562i, 0, mo26073s())) {
                return true;
            }
        }
        return false;
    }

    @Override // p462i.C7562i
    /* renamed from: g */
    public int mo26060g() {
        return mo26122x()[mo26123y().length - 1];
    }

    @Override // p462i.C7562i
    public int hashCode() {
        int mo26059f = mo26059f();
        if (mo26059f != 0) {
            return mo26059f;
        }
        int length = mo26123y().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = mo26122x()[length + i];
            int i5 = mo26122x()[i];
            byte[] bArr = mo26123y()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        mo26069o(i2);
        return i2;
    }

    @Override // p462i.C7562i
    /* renamed from: i */
    public String mo26063i() {
        return m32269A().mo26063i();
    }

    @Override // p462i.C7562i
    /* renamed from: j */
    public byte[] mo26064j() {
        return mo26124z();
    }

    @Override // p462i.C7562i
    /* renamed from: k */
    public byte mo26065k(int i) {
        C7544c.m31996b(mo26122x()[mo26123y().length - 1], i, 1L);
        int m32050b = C7555c.m32050b(this, i);
        return mo26123y()[m32050b][(i - (m32050b == 0 ? 0 : mo26122x()[m32050b - 1])) + mo26122x()[mo26123y().length + m32050b]];
    }

    @Override // p462i.C7562i
    /* renamed from: m */
    public boolean mo26067m(int i, C7562i c7562i, int i2, int i3) {
        C7234l.m30617e(c7562i, "other");
        if (i < 0 || i > mo26073s() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int m32050b = C7555c.m32050b(this, i);
        while (i < i4) {
            int i5 = m32050b == 0 ? 0 : mo26122x()[m32050b - 1];
            int i6 = mo26122x()[mo26123y().length + m32050b];
            int min = Math.min(i4, (mo26122x()[m32050b] - i5) + i5) - i;
            if (!c7562i.mo26068n(i2, mo26123y()[m32050b], i6 + (i - i5), min)) {
                return false;
            }
            i2 += min;
            i += min;
            m32050b++;
        }
        return true;
    }

    @Override // p462i.C7562i
    /* renamed from: n */
    public boolean mo26068n(int i, byte[] bArr, int i2, int i3) {
        C7234l.m30617e(bArr, "other");
        if (i < 0 || i > mo26073s() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int m32050b = C7555c.m32050b(this, i);
        while (i < i4) {
            int i5 = m32050b == 0 ? 0 : mo26122x()[m32050b - 1];
            int i6 = mo26122x()[mo26123y().length + m32050b];
            int min = Math.min(i4, (mo26122x()[m32050b] - i5) + i5) - i;
            if (!C7544c.m31995a(mo26123y()[m32050b], i6 + (i - i5), bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            m32050b++;
        }
        return true;
    }

    @Override // p462i.C7562i
    public String toString() {
        return m32269A().toString();
    }

    @Override // p462i.C7562i
    /* renamed from: u */
    public C7562i mo26076u() {
        return m32269A().mo26076u();
    }

    @Override // p462i.C7562i
    /* renamed from: w */
    public void mo26078w(C7557f c7557f, int i, int i2) {
        C7234l.m30617e(c7557f, "buffer");
        int i3 = i2 + i;
        int m32050b = C7555c.m32050b(this, i);
        while (i < i3) {
            int i4 = m32050b == 0 ? 0 : mo26122x()[m32050b - 1];
            int i5 = mo26122x()[mo26123y().length + m32050b];
            int min = Math.min(i3, (mo26122x()[m32050b] - i4) + i4) - i;
            int i6 = i5 + (i - i4);
            C7579w c7579w = new C7579w(mo26123y()[m32050b], i6, i6 + min, true, false);
            C7579w c7579w2 = c7557f.f27399a;
            if (c7579w2 == null) {
                c7579w.f27442h = c7579w;
                c7579w.f27441g = c7579w;
                c7557f.f27399a = c7579w;
            } else {
                C7234l.m30615c(c7579w2);
                C7579w c7579w3 = c7579w2.f27442h;
                C7234l.m30615c(c7579w3);
                c7579w3.mo26118c(c7579w);
            }
            i += min;
            m32050b++;
        }
        c7557f.mo25986R(c7557f.mo25987X() + mo26073s());
    }

    /* renamed from: x */
    public final int[] mo26122x() {
        return this.f27449g;
    }

    /* renamed from: y */
    public final byte[][] mo26123y() {
        return this.f27448f;
    }

    /* renamed from: z */
    public byte[] mo26124z() {
        byte[] bArr = new byte[mo26073s()];
        int length = mo26123y().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = mo26122x()[length + i];
            int i5 = mo26122x()[i];
            int i6 = i5 - i2;
            C7136g.m30433c(mo26123y()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }
}
