package cn.jiguang.p102bh;

import com.tencent.imsdk.TIMImageElem;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.bh.g */
/* loaded from: classes.dex */
public class C1088g implements Serializable, Comparable {

    /* renamed from: a */
    public static final C1088g f5767a;

    /* renamed from: b */
    public static final C1088g f5768b;

    /* renamed from: f */
    private static final byte[] f5769f = {0};

    /* renamed from: g */
    private static final byte[] f5770g = {1, 42};

    /* renamed from: h */
    private static final DecimalFormat f5771h = new DecimalFormat();

    /* renamed from: i */
    private static final byte[] f5772i = new byte[256];

    /* renamed from: j */
    private static final C1088g f5773j;

    /* renamed from: c */
    private byte[] f5774c;

    /* renamed from: d */
    private long f5775d;

    /* renamed from: e */
    private int f5776e;

    static {
        f5771h.setMinimumIntegerDigits(3);
        int i = 0;
        while (true) {
            byte[] bArr = f5772i;
            if (i < bArr.length) {
                if (i < 65 || i > 90) {
                    f5772i[i] = (byte) i;
                } else {
                    bArr[i] = (byte) ((i - 65) + 97);
                }
                i++;
            } else {
                f5767a = new C1088g();
                f5767a.m20062b(f5769f, 0, 1);
                f5768b = new C1088g();
                f5768b.f5774c = new byte[0];
                f5773j = new C1088g();
                f5773j.m20062b(f5770g, 0, 1);
                return;
            }
        }
    }

    private C1088g() {
    }

    public C1088g(C1083b bVar) {
        byte[] bArr = new byte[64];
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            int f = bVar.m20119f();
            int i = f & 192;
            if (i != 0) {
                if (i == 192) {
                    int f2 = bVar.m20119f() + ((f & (-193)) << 8);
                    if (f2 < bVar.m20128a() - 2) {
                        if (!z2) {
                            bVar.m20121d();
                            z2 = true;
                        }
                        bVar.m20124b(f2);
                    } else {
                        throw new IOException("bad compression");
                    }
                } else {
                    throw new IOException("bad label type");
                }
            } else if (m20060d() >= 128) {
                throw new IOException("too many labels");
            } else if (f == 0) {
                m20067a(f5769f, 0, 1);
                z = true;
            } else {
                bArr[0] = (byte) f;
                bVar.m20126a(bArr, 1, f);
                m20067a(bArr, 0, 1);
            }
        }
        if (z2) {
            bVar.m20120e();
        }
    }

    public C1088g(C1088g gVar, int i) {
        int b = gVar.m20066b();
        if (i <= b) {
            this.f5774c = gVar.f5774c;
            int i2 = b - i;
            m20065b(i2);
            for (int i3 = 0; i3 < 7 && i3 < i2; i3++) {
                m20078a(i3, gVar.m20079a(i3 + i));
            }
            return;
        }
        throw new IllegalArgumentException("attempted to remove too many labels");
    }

    public C1088g(String str, C1088g gVar) {
        boolean z;
        if (str.equals("")) {
            throw m20071a(str, "empty name");
        } else if (str.equals("@")) {
            if (gVar == null) {
                m20064b(f5768b, this);
            } else {
                m20064b(gVar, this);
            }
        } else if (str.equals(".")) {
            m20064b(f5767a, this);
        } else {
            byte[] bArr = new byte[64];
            int i = 0;
            boolean z2 = false;
            int i2 = -1;
            int i3 = 1;
            int i4 = 0;
            for (int i5 = 0; i5 < str.length(); i5++) {
                byte charAt = (byte) str.charAt(i5);
                if (z2) {
                    if (charAt >= 48 && charAt <= 57 && i < 3) {
                        i++;
                        i4 = (i4 * 10) + (charAt - 48);
                        if (i4 > 255) {
                            throw m20071a(str, "bad escape");
                        } else if (i < 3) {
                            continue;
                        } else {
                            charAt = (byte) i4;
                        }
                    } else if (i > 0 && i < 3) {
                        throw m20071a(str, "bad escape");
                    }
                    if (i3 <= 63) {
                        i3++;
                        bArr[i3] = charAt;
                        i2 = i3;
                        z2 = false;
                    } else {
                        throw m20071a(str, "label too long");
                    }
                } else {
                    if (charAt == 92) {
                        i = 0;
                        z2 = true;
                        i4 = 0;
                    } else if (charAt != 46) {
                        i2 = i2 == -1 ? i5 : i2;
                        if (i3 <= 63) {
                            i3++;
                            bArr[i3] = charAt;
                        } else {
                            throw m20071a(str, "label too long");
                        }
                    } else if (i2 != -1) {
                        bArr[0] = (byte) (i3 - 1);
                        m20070a(str, bArr, 0, 1);
                        i2 = -1;
                        i3 = 1;
                    } else {
                        throw m20071a(str, "invalid empty label");
                    }
                }
            }
            if (i > 0 && i < 3) {
                throw m20071a(str, "bad escape");
            } else if (!z2) {
                if (i2 == -1) {
                    z = true;
                    m20070a(str, f5769f, 0, 1);
                } else {
                    bArr[0] = (byte) (i3 - 1);
                    m20070a(str, bArr, 0, 1);
                    z = false;
                }
                if (!(gVar == null || z)) {
                    m20070a(str, gVar.f5774c, gVar.m20079a(0), gVar.m20060d());
                }
            } else {
                throw m20071a(str, "bad escape");
            }
        }
    }

    /* renamed from: a */
    private final int m20079a(int i) {
        if (i == 0 && m20060d() == 0) {
            return 0;
        }
        if (i < 0 || i >= m20060d()) {
            throw new IllegalArgumentException("label out of range");
        } else if (i < 7) {
            return ((int) (this.f5775d >>> ((7 - i) * 8))) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        } else {
            int a = m20079a(6);
            for (int i2 = 6; i2 < i; i2++) {
                a += this.f5774c[a] + 1;
            }
            return a;
        }
    }

    /* renamed from: a */
    public static C1088g m20074a(C1088g gVar, C1088g gVar2) {
        if (gVar.m20080a()) {
            return gVar;
        }
        C1088g gVar3 = new C1088g();
        m20064b(gVar, gVar3);
        gVar3.m20067a(gVar2.f5774c, gVar2.m20079a(0), gVar2.m20060d());
        return gVar3;
    }

    /* renamed from: a */
    public static C1088g m20073a(String str) {
        return m20072a(str, (C1088g) null);
    }

    /* renamed from: a */
    public static C1088g m20072a(String str, C1088g gVar) {
        return (!str.equals("@") || gVar == null) ? str.equals(".") ? f5767a : new C1088g(str, gVar) : gVar;
    }

    /* renamed from: a */
    private static IOException m20071a(String str, String str2) {
        return new IOException("'" + str + "': " + str2);
    }

    /* renamed from: a */
    private String m20068a(byte[] bArr, int i) {
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = i + 1;
        int i3 = bArr[i];
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            int i5 = bArr[i4] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i5 <= 32 || i5 >= 127) {
                stringBuffer.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                stringBuffer.append(f5771h.format(i5));
            } else {
                if (i5 == 34 || i5 == 40 || i5 == 41 || i5 == 46 || i5 == 59 || i5 == 92 || i5 == 64 || i5 == 36) {
                    stringBuffer.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                }
                stringBuffer.append((char) i5);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    private final void m20078a(int i, int i2) {
        if (i < 7) {
            int i3 = (7 - i) * 8;
            this.f5775d &= ~(255 << i3);
            this.f5775d = (i2 << i3) | this.f5775d;
        }
    }

    /* renamed from: a */
    private final void m20070a(String str, byte[] bArr, int i, int i2) {
        try {
            m20067a(bArr, i, i2);
        } catch (Exception unused) {
            throw m20071a(str, "Name too long");
        }
    }

    /* renamed from: a */
    private final void m20067a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.f5774c;
        int length = bArr2 == null ? 0 : bArr2.length - m20079a(0);
        int i3 = i;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = bArr[i3];
            if (i6 <= 63) {
                int i7 = i6 + 1;
                i3 += i7;
                i4 += i7;
            } else {
                throw new IllegalStateException("invalid label");
            }
        }
        int i8 = length + i4;
        if (i8 <= 255) {
            int d = m20060d();
            int i9 = d + i2;
            if (i9 <= 128) {
                byte[] bArr3 = new byte[i8];
                if (length != 0) {
                    System.arraycopy(this.f5774c, m20079a(0), bArr3, 0, length);
                }
                System.arraycopy(bArr, i, bArr3, length, i4);
                this.f5774c = bArr3;
                for (int i10 = 0; i10 < i2; i10++) {
                    m20078a(d + i10, length);
                    length += bArr3[length] + 1;
                }
                m20065b(i9);
                return;
            }
            throw new IllegalStateException("too many labels");
        }
        throw new IOException();
    }

    /* renamed from: b */
    private final void m20065b(int i) {
        this.f5775d &= -256;
        this.f5775d |= i;
    }

    /* renamed from: b */
    private static final void m20064b(C1088g gVar, C1088g gVar2) {
        if (gVar.m20079a(0) == 0) {
            gVar2.f5774c = gVar.f5774c;
            gVar2.f5775d = gVar.f5775d;
            return;
        }
        int a = gVar.m20079a(0);
        int length = gVar.f5774c.length - a;
        int b = gVar.m20066b();
        gVar2.f5774c = new byte[length];
        System.arraycopy(gVar.f5774c, a, gVar2.f5774c, 0, length);
        for (int i = 0; i < b && i < 7; i++) {
            gVar2.m20078a(i, gVar.m20079a(i) - a);
        }
        gVar2.m20065b(b);
    }

    /* renamed from: b */
    private final void m20062b(byte[] bArr, int i, int i2) {
        try {
            m20067a(bArr, i, i2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private final boolean m20063b(byte[] bArr, int i) {
        int b = m20066b();
        int a = m20079a(0);
        int i2 = i;
        int i3 = 0;
        while (i3 < b) {
            byte[] bArr2 = this.f5774c;
            if (bArr2[a] != bArr[i2]) {
                return false;
            }
            int i4 = a + 1;
            byte b2 = bArr2[a];
            int i5 = i2 + 1;
            if (b2 <= 63) {
                for (int i6 = 0; i6 < b2; i6++) {
                    byte[] bArr3 = f5772i;
                    i4++;
                    i5++;
                    if (bArr3[this.f5774c[i4] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD] != bArr3[bArr[i5] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD]) {
                        return false;
                    }
                }
                i3++;
                i2 = i5;
                a = i4;
            } else {
                throw new IllegalStateException("invalid label");
            }
        }
        return true;
    }

    /* renamed from: d */
    private final int m20060d() {
        return (int) (this.f5775d & 255);
    }

    /* renamed from: a */
    public String m20069a(boolean z) {
        int b = m20066b();
        if (b == 0) {
            return "@";
        }
        int i = 0;
        if (b == 1 && this.f5774c[m20079a(0)] == 0) {
            return ".";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int a = m20079a(0);
        while (true) {
            if (i >= b) {
                break;
            }
            byte b2 = this.f5774c[a];
            if (b2 > 63) {
                throw new IllegalStateException("invalid label");
            } else if (b2 != 0) {
                if (i > 0) {
                    stringBuffer.append('.');
                }
                stringBuffer.append(m20068a(this.f5774c, a));
                a += b2 + 1;
                i++;
            } else if (!z) {
                stringBuffer.append('.');
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m20077a(C1084c cVar) {
        cVar.m20111a(m20061c());
    }

    /* renamed from: a */
    public void m20076a(C1084c cVar, C1080a aVar) {
        int b = m20066b();
        int i = 0;
        while (i < b - 1) {
            C1088g gVar = i == 0 ? this : new C1088g(this, i);
            int i2 = -1;
            if (aVar != null) {
                i2 = aVar.m20129a(gVar);
            }
            if (i2 >= 0) {
                cVar.m20107c(49152 | i2);
                return;
            }
            if (aVar != null) {
                aVar.m20130a(cVar.m20116a(), gVar);
            }
            int a = m20079a(i);
            byte[] bArr = this.f5774c;
            cVar.m20110a(bArr, a, bArr[a] + 1);
            i++;
        }
        cVar.m20108b(0);
    }

    /* renamed from: a */
    public void m20075a(C1084c cVar, C1080a aVar, boolean z) {
        if (z) {
            m20077a(cVar);
        } else {
            m20076a(cVar, aVar);
        }
    }

    /* renamed from: a */
    public boolean m20080a() {
        int b = m20066b();
        return b != 0 && this.f5774c[m20079a(b - 1)] == 0;
    }

    /* renamed from: b */
    public int m20066b() {
        return m20060d();
    }

    /* renamed from: c */
    public byte[] m20061c() {
        int b = m20066b();
        if (b == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[this.f5774c.length - m20079a(0)];
        int a = m20079a(0);
        int i = 0;
        int i2 = 0;
        while (i < b) {
            byte[] bArr2 = this.f5774c;
            byte b2 = bArr2[a];
            if (b2 <= 63) {
                i2++;
                int i3 = a + 1;
                bArr[i2] = bArr2[a];
                for (int i4 = 0; i4 < b2; i4++) {
                    i2++;
                    i3++;
                    bArr[i2] = f5772i[this.f5774c[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD];
                }
                i++;
                a = i3;
            } else {
                throw new IllegalStateException("invalid label");
            }
        }
        return bArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        C1088g gVar = (C1088g) obj;
        if (this == gVar) {
            return 0;
        }
        int b = m20066b();
        int b2 = gVar.m20066b();
        int i = b > b2 ? b2 : b;
        for (int i2 = 1; i2 <= i; i2++) {
            int a = m20079a(b - i2);
            int a2 = gVar.m20079a(b2 - i2);
            byte b3 = this.f5774c[a];
            byte b4 = gVar.f5774c[a2];
            for (int i3 = 0; i3 < b3 && i3 < b4; i3++) {
                byte[] bArr = f5772i;
                int i4 = bArr[this.f5774c[(i3 + a) + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD] - bArr[gVar.f5774c[(i3 + a2) + 1] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD];
                if (i4 != 0) {
                    return i4;
                }
            }
            if (b3 != b4) {
                return b3 - b4;
            }
        }
        return b - b2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C1088g)) {
            return false;
        }
        C1088g gVar = (C1088g) obj;
        if (gVar.f5776e == 0) {
            gVar.hashCode();
        }
        if (this.f5776e == 0) {
            hashCode();
        }
        if (gVar.f5776e == this.f5776e && gVar.m20066b() == m20066b()) {
            return m20063b(gVar.f5774c, gVar.m20079a(0));
        }
        return false;
    }

    public int hashCode() {
        int i = this.f5776e;
        if (i != 0) {
            return i;
        }
        int i2 = 0;
        int a = m20079a(0);
        while (true) {
            byte[] bArr = this.f5774c;
            if (a < bArr.length) {
                i2 += (i2 << 3) + f5772i[bArr[a] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD];
                a++;
            } else {
                this.f5776e = i2;
                return this.f5776e;
            }
        }
    }

    public String toString() {
        return m20069a(false);
    }
}
