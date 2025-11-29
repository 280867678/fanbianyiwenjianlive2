package p462d;

import com.tencent.qcloud.core.util.IOUtils;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: d.f */
/* loaded from: classes2.dex */
public class ByteString implements Serializable, Comparable<ByteString> {

    /* renamed from: a */
    static final char[] f26229a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final ByteString f26230b = m272a(new byte[0]);

    /* renamed from: c */
    final byte[] f26231c;

    /* renamed from: d */
    transient int f26232d;

    /* renamed from: e */
    transient String f26233e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteString(byte[] bArr) {
        this.f26231c = bArr;
    }

    /* renamed from: a */
    public static ByteString m272a(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* renamed from: a */
    public static ByteString m274a(String str) {
        if (str != null) {
            ByteString fVar = new ByteString(str.getBytes(C6835u.f26273a));
            fVar.f26233e = str;
            return fVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    /* renamed from: a */
    public String mo199a() {
        String str = this.f26233e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f26231c, C6835u.f26273a);
        this.f26233e = str2;
        return str2;
    }

    /* renamed from: b */
    public String mo193b() {
        return C6828b.m314a(this.f26231c);
    }

    /* renamed from: c */
    public ByteString mo191c() {
        return m269c("SHA-1");
    }

    /* renamed from: d */
    public ByteString mo190d() {
        return m269c("SHA-256");
    }

    /* renamed from: c */
    private ByteString m269c(String str) {
        try {
            return m272a(MessageDigest.getInstance(str).digest(this.f26231c));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: e */
    public String mo189e() {
        byte[] bArr = this.f26231c;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f26229a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static ByteString m270b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        } else if (str.length() % 2 == 0) {
            byte[] bArr = new byte[str.length() / 2];
            for (int i = 0; i < bArr.length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((m276a(str.charAt(i2)) << 4) + m276a(str.charAt(i2 + 1)));
            }
            return m272a(bArr);
        } else {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
    }

    /* renamed from: a */
    private static int m276a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c >= 'A' && c <= 'F') {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    /* renamed from: f */
    public ByteString mo188f() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f26231c;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b < 65 || b > 90) {
                i++;
            } else {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new ByteString(bArr2);
            }
        }
    }

    /* renamed from: a */
    public ByteString mo197a(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.f26231c;
            if (i2 <= bArr.length) {
                int i3 = i2 - i;
                if (i3 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i == 0 && i2 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(this.f26231c, i, bArr2, 0, i3);
                    return new ByteString(bArr2);
                }
            } else {
                throw new IllegalArgumentException("endIndex > length(" + this.f26231c.length + ")");
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    /* renamed from: a */
    public byte mo198a(int i) {
        return this.f26231c[i];
    }

    /* renamed from: g */
    public int mo187g() {
        return this.f26231c.length;
    }

    /* renamed from: h */
    public byte[] mo186h() {
        return (byte[]) this.f26231c.clone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo194a(Buffer cVar) {
        byte[] bArr = this.f26231c;
        cVar.mo241c(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public boolean mo196a(int i, ByteString fVar, int i2, int i3) {
        return fVar.mo195a(i2, this.f26231c, i, i3);
    }

    /* renamed from: a */
    public boolean mo195a(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.f26231c;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C6835u.m170a(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m275a(ByteString fVar) {
        return mo196a(0, fVar, 0, fVar.mo187g());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString fVar = (ByteString) obj;
            int g = fVar.mo187g();
            byte[] bArr = this.f26231c;
            if (g == bArr.length && fVar.mo195a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f26232d;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.f26231c);
        this.f26232d = hashCode;
        return hashCode;
    }

    /* renamed from: b */
    public int compareTo(ByteString fVar) {
        int g = mo187g();
        int g2 = fVar.mo187g();
        int min = Math.min(g, g2);
        for (int i = 0; i < min; i++) {
            int a = mo198a(i) & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            int a2 = fVar.mo198a(i) & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (a != a2) {
                return a < a2 ? -1 : 1;
            }
        }
        if (g == g2) {
            return 0;
        }
        return g < g2 ? -1 : 1;
    }

    public String toString() {
        if (this.f26231c.length == 0) {
            return "[size=0]";
        }
        String a = mo199a();
        int a2 = m273a(a, 64);
        if (a2 != -1) {
            String replace = a.substring(0, a2).replace("\\", "\\\\").replace(IOUtils.LINE_SEPARATOR_UNIX, "\\n").replace("\r", "\\r");
            if (a2 < a.length()) {
                return "[size=" + this.f26231c.length + " text=" + replace + "…]";
            }
            return "[text=" + replace + "]";
        } else if (this.f26231c.length <= 64) {
            return "[hex=" + mo189e() + "]";
        } else {
            return "[size=" + this.f26231c.length + " hex=" + mo197a(0, 64).mo189e() + "…]";
        }
    }

    /* renamed from: a */
    static int m273a(String str, int i) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            if (i3 == i) {
                return i2;
            }
            int codePointAt = str.codePointAt(i2);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i3++;
            i2 += Character.charCount(codePointAt);
        }
        return str.length();
    }
}
