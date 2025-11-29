package okio;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class ByteString implements Serializable, Comparable<ByteString> {

    /* renamed from: a */
    public static final char[] f42183a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final ByteString f42184b = m2525a(new byte[0]);

    /* renamed from: c */
    public final byte[] f42185c;

    /* renamed from: d */
    public transient int f42186d;

    /* renamed from: e */
    public transient String f42187e;

    public ByteString(byte[] bArr) {
        this.f42185c = bArr;
    }

    /* renamed from: a */
    public static ByteString m2525a(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* renamed from: b */
    public static ByteString m2524b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        } else if (str.length() % 2 == 0) {
            byte[] bArr = new byte[str.length() / 2];
            for (int i = 0; i < bArr.length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((m2529a(str.charAt(i2)) << 4) + m2529a(str.charAt(i2 + 1)));
            }
            return m2525a(bArr);
        } else {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
    }

    /* renamed from: d */
    public static ByteString m2521d(String str) {
        if (str != null) {
            ByteString byteString = new ByteString(str.getBytes(Util.f42258a));
            byteString.f42187e = str;
            return byteString;
        }
        throw new IllegalArgumentException("s == null");
    }

    /* renamed from: c */
    public String mo2440c() {
        return Base64.m2555a(this.f42185c);
    }

    /* renamed from: e */
    public ByteString mo2438e() {
        return m2522c("MD5");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int h = byteString.mo2435h();
            byte[] bArr = this.f42185c;
            if (h == bArr.length && byteString.mo2443a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public ByteString mo2437f() {
        return m2522c("SHA-1");
    }

    /* renamed from: g */
    public ByteString mo2436g() {
        return m2522c("SHA-256");
    }

    /* renamed from: h */
    public int mo2435h() {
        return this.f42185c.length;
    }

    public int hashCode() {
        int i = this.f42186d;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.f42185c);
        this.f42186d = hashCode;
        return hashCode;
    }

    /* renamed from: i */
    public ByteString mo2434i() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f42185c;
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

    /* renamed from: j */
    public byte[] mo2433j() {
        return (byte[]) this.f42185c.clone();
    }

    /* renamed from: p */
    public String mo2432p() {
        String str = this.f42187e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f42185c, Util.f42258a);
        this.f42187e = str2;
        return str2;
    }

    public String toString() {
        if (this.f42185c.length == 0) {
            return "[size=0]";
        }
        String p = mo2432p();
        int a = m2527a(p, 64);
        if (a != -1) {
            String replace = p.substring(0, a).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (a < p.length()) {
                return "[size=" + this.f42185c.length + " text=" + replace + "…]";
            }
            return "[text=" + replace + "]";
        } else if (this.f42185c.length <= 64) {
            return "[hex=" + mo2439d() + "]";
        } else {
            return "[size=" + this.f42185c.length + " hex=" + mo2445a(0, 64).mo2439d() + "…]";
        }
    }

    /* renamed from: c */
    public final ByteString m2522c(String str) {
        try {
            return m2525a(MessageDigest.getInstance(str).digest(this.f42185c));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public static ByteString m2528a(String str) {
        if (str != null) {
            byte[] a = Base64.m2556a(str);
            if (a != null) {
                return new ByteString(a);
            }
            return null;
        }
        throw new IllegalArgumentException("base64 == null");
    }

    /* renamed from: d */
    public String mo2439d() {
        byte[] bArr = this.f42185c;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f42183a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static int m2529a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    /* renamed from: a */
    public ByteString mo2445a(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.f42185c;
            if (i2 <= bArr.length) {
                int i3 = i2 - i;
                if (i3 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i == 0 && i2 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(this.f42185c, i, bArr2, 0, i3);
                    return new ByteString(bArr2);
                }
            } else {
                throw new IllegalArgumentException("endIndex > length(" + this.f42185c.length + ")");
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    /* renamed from: b */
    public final boolean m2523b(ByteString byteString) {
        return mo2444a(0, byteString, 0, byteString.mo2435h());
    }

    /* renamed from: a */
    public byte mo2446a(int i) {
        return this.f42185c[i];
    }

    /* renamed from: a */
    public void mo2442a(Buffer buffer) {
        byte[] bArr = this.f42185c;
        buffer.write(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public boolean mo2444a(int i, ByteString byteString, int i2, int i3) {
        return byteString.mo2443a(i2, this.f42185c, i, i3);
    }

    /* renamed from: a */
    public boolean mo2443a(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.f42185c;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && Util.m2413a(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public int compareTo(ByteString byteString) {
        int h = mo2435h();
        int h2 = byteString.mo2435h();
        int min = Math.min(h, h2);
        for (int i = 0; i < min; i++) {
            int a = mo2446a(i) & 255;
            int a2 = byteString.mo2446a(i) & 255;
            if (a != a2) {
                return a < a2 ? -1 : 1;
            }
        }
        if (h == h2) {
            return 0;
        }
        return h < h2 ? -1 : 1;
    }

    /* renamed from: a */
    public static int m2527a(String str, int i) {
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
