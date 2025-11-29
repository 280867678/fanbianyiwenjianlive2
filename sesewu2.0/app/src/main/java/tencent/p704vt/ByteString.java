package tencent.p704vt;

import com.umeng.commonsdk.proguard.TType;
import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import tencent.p583s1.outline;

/* renamed from: tencent.vt.i */
/* loaded from: classes.dex */
public class ByteString implements Serializable, Comparable<ByteString> {

    /* renamed from: c */
    public static final char[] f22792c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: d */
    public static final ByteString f22793d = m2105l(new byte[0]);
    private static final long serialVersionUID = 1;

    /* renamed from: a */
    public transient int f22794a;

    /* renamed from: b */
    public transient String f22795b;
    public final byte[] data;

    public ByteString(byte[] bArr) {
        this.data = bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
        r6 = null;
     */
    @javax.annotation.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p704vt.ByteString m2110b(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.ByteString.m2110b(java.lang.String):tencent.vt.i");
    }

    /* renamed from: f */
    public static ByteString m2109f(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (m2108g(str.charAt(i2 + 1)) + (m2108g(str.charAt(i2)) << 4));
            }
            return m2105l(bArr);
        }
        throw new IllegalArgumentException(outline.m3662D("Unexpected hex string: ", str));
    }

    /* renamed from: g */
    public static int m2108g(char c) {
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

    /* renamed from: i */
    public static ByteString m2106i(String str) {
        if (str != null) {
            ByteString iVar = new ByteString(str.getBytes(C5965a0.f22780a));
            iVar.f22795b = str;
            return iVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    /* renamed from: l */
    public static ByteString m2105l(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    private void readObject(ObjectInputStream objectInputStream) {
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            byte[] bArr = new byte[readInt];
            int i = 0;
            while (i < readInt) {
                int read = objectInputStream.read(bArr, i, readInt - i);
                if (read != -1) {
                    i += read;
                } else {
                    throw new EOFException();
                }
            }
            ByteString iVar = new ByteString(bArr);
            try {
                Field declaredField = ByteString.class.getDeclaredField("data");
                declaredField.setAccessible(true);
                declaredField.set(this, iVar.data);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
                throw new AssertionError();
            }
        } else {
            throw new IllegalArgumentException(outline.m3595w("byteCount < 0: ", readInt));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    /* renamed from: a */
    public String mo2056a() {
        byte[] bArr = this.data;
        byte[] bArr2 = Base64.f22788a;
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int i3 = i + 1;
            bArr3[i] = bArr2[(bArr[i2] & 255) >> 2];
            int i4 = i3 + 1;
            int i5 = i2 + 1;
            bArr3[i3] = bArr2[((bArr[i2] & 3) << 4) | ((bArr[i5] & 255) >> 4)];
            int i6 = i4 + 1;
            int i7 = i2 + 2;
            bArr3[i4] = bArr2[((bArr[i5] & TType.f4285m) << 2) | ((bArr[i7] & 255) >> 6)];
            i = i6 + 1;
            bArr3[i6] = bArr2[bArr[i7] & 63];
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            int i8 = i + 1;
            bArr3[i] = bArr2[(bArr[length] & 255) >> 2];
            int i9 = i8 + 1;
            bArr3[i8] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i9] = 61;
            bArr3[i9 + 1] = 61;
        } else if (length2 == 2) {
            int i10 = i + 1;
            bArr3[i] = bArr2[(bArr[length] & 255) >> 2];
            int i11 = i10 + 1;
            int i12 = length + 1;
            bArr3[i10] = bArr2[((bArr[i12] & 255) >> 4) | ((bArr[length] & 3) << 4)];
            bArr3[i11] = bArr2[(bArr[i12] & TType.f4285m) << 2];
            bArr3[i11 + 1] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(tencent.p704vt.ByteString r10) {
        /*
            r9 = this;
            tencent.vt.i r10 = (tencent.p704vt.ByteString) r10
            int r0 = r9.mo2051o()
            int r1 = r10.mo2051o()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L10:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2b
            byte r7 = r9.mo2055j(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.mo2055j(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L25
            int r4 = r4 + 1
            goto L10
        L25:
            if (r7 >= r8) goto L29
        L27:
            r3 = r5
            goto L31
        L29:
            r3 = r6
            goto L31
        L2b:
            if (r0 != r1) goto L2e
            goto L31
        L2e:
            if (r0 >= r1) goto L29
            goto L27
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.ByteString.compareTo(java.lang.Object):int");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString iVar = (ByteString) obj;
            int o = iVar.mo2051o();
            byte[] bArr = this.data;
            if (o == bArr.length && iVar.mo2052n(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final ByteString m2107h(String str) {
        try {
            return m2105l(MessageDigest.getInstance(str).digest(this.data));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public int hashCode() {
        int i = this.f22794a;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.data);
        this.f22794a = hashCode;
        return hashCode;
    }

    /* renamed from: j */
    public byte mo2055j(int i) {
        return this.data[i];
    }

    /* renamed from: k */
    public String mo2054k() {
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f22792c;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & TType.f4285m];
        }
        return new String(cArr);
    }

    /* renamed from: m */
    public boolean mo2053m(int i, ByteString iVar, int i2, int i3) {
        return iVar.mo2052n(i2, this.data, i, i3);
    }

    /* renamed from: n */
    public boolean mo2052n(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.data;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C5965a0.m2143a(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public int mo2051o() {
        return this.data.length;
    }

    /* renamed from: p */
    public ByteString mo2050p(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.data;
            if (i2 <= bArr.length) {
                int i3 = i2 - i;
                if (i3 < 0) {
                    throw new IllegalArgumentException("endIndex < beginIndex");
                } else if (i == 0 && i2 == bArr.length) {
                    return this;
                } else {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i, bArr2, 0, i3);
                    return new ByteString(bArr2);
                }
            } else {
                throw new IllegalArgumentException(outline.m3656J(outline.m3646T("endIndex > length("), this.data.length, ")"));
            }
        } else {
            throw new IllegalArgumentException("beginIndex < 0");
        }
    }

    /* renamed from: q */
    public ByteString mo2049q() {
        int i = 0;
        while (true) {
            byte[] bArr = this.data;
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

    /* renamed from: r */
    public byte[] mo2048r() {
        return (byte[]) this.data.clone();
    }

    /* renamed from: s */
    public String mo2047s() {
        String str = this.f22795b;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.data, C5965a0.f22780a);
        this.f22795b = str2;
        return str2;
    }

    /* renamed from: t */
    public void mo2046t(C5969f fVar) {
        byte[] bArr = this.data;
        fVar.m2113x0(bArr, 0, bArr.length);
    }

    public String toString() {
        if (this.data.length == 0) {
            return "[size=0]";
        }
        String s = mo2047s();
        int length = s.length();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= length) {
                i = s.length();
                break;
            } else if (i2 == 64) {
                break;
            } else {
                int codePointAt = s.codePointAt(i);
                if ((!Character.isISOControl(codePointAt) || codePointAt == 10 || codePointAt == 13) && codePointAt != 65533) {
                    i2++;
                    i += Character.charCount(codePointAt);
                }
            }
        }
        i = -1;
        if (i != -1) {
            String replace = s.substring(0, i).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (i >= s.length()) {
                return outline.m3661E("[text=", replace, "]");
            }
            StringBuilder T = outline.m3646T("[size=");
            T.append(this.data.length);
            T.append(" text=");
            T.append(replace);
            T.append("…]");
            return T.toString();
        } else if (this.data.length <= 64) {
            StringBuilder T2 = outline.m3646T("[hex=");
            T2.append(mo2054k());
            T2.append("]");
            return T2.toString();
        } else {
            StringBuilder T3 = outline.m3646T("[size=");
            T3.append(this.data.length);
            T3.append(" hex=");
            T3.append(mo2050p(0, 64).mo2054k());
            T3.append("…]");
            return T3.toString();
        }
    }
}
