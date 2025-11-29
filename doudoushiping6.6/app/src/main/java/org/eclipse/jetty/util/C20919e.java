package org.eclipse.jetty.util;

import com.fasterxml.jackson.core.C4781d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* renamed from: org.eclipse.jetty.util.e */
/* loaded from: classes.dex */
public class C20919e {

    /* renamed from: a */
    static final char f65121a = '=';

    /* renamed from: b */
    static final char[] f65122b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', C4781d.f14060a};

    /* renamed from: c */
    static final byte[] f65123c = new byte[256];

    static {
        for (int i = 0; i < 256; i++) {
            f65123c[i] = -1;
        }
        for (byte b = 0; b < 64; b = (byte) (b + 1)) {
            f65123c[(byte) f65122b[b]] = b;
        }
        f65123c[61] = 0;
    }

    /* renamed from: a */
    public static String m3372a(String str) {
        try {
            return m3370a(str, (String) null);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e.toString());
        }
    }

    /* renamed from: a */
    public static String m3370a(String str, String str2) throws UnsupportedEncodingException {
        byte[] bArr;
        if (str2 == null) {
            bArr = str.getBytes(C20975u.f65395d);
        } else {
            bArr = str.getBytes(str2);
        }
        return new String(m3369a(bArr));
    }

    /* renamed from: a */
    public static char[] m3369a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        char[] cArr = new char[((length + 2) / 3) * 4];
        int i = (length / 3) * 3;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            int i5 = i4 + 1;
            byte b2 = bArr[i4];
            i2 = i5 + 1;
            byte b3 = bArr[i5];
            int i6 = i3 + 1;
            char[] cArr2 = f65122b;
            cArr[i3] = cArr2[(b >>> 2) & 63];
            int i7 = i6 + 1;
            cArr[i6] = cArr2[((b << 4) & 63) | ((b2 >>> 4) & 15)];
            int i8 = i7 + 1;
            cArr[i7] = cArr2[((b2 << 2) & 63) | ((b3 >>> 6) & 3)];
            i3 = i8 + 1;
            cArr[i8] = cArr2[b3 & 63];
        }
        if (length != i2) {
            int i9 = length % 3;
            if (i9 == 1) {
                byte b4 = bArr[i2];
                int i10 = i3 + 1;
                char[] cArr3 = f65122b;
                cArr[i3] = cArr3[(b4 >>> 2) & 63];
                int i11 = i10 + 1;
                cArr[i10] = cArr3[(b4 << 4) & 63];
                cArr[i11] = f65121a;
                cArr[i11 + 1] = f65121a;
            } else if (i9 == 2) {
                int i12 = i2 + 1;
                byte b5 = bArr[i2];
                byte b6 = bArr[i12];
                int i13 = i3 + 1;
                char[] cArr4 = f65122b;
                cArr[i3] = cArr4[(b5 >>> 2) & 63];
                int i14 = i13 + 1;
                cArr[i13] = cArr4[((b5 << 4) & 63) | ((b6 >>> 4) & 15)];
                cArr[i14] = cArr4[(b6 << 2) & 63];
                cArr[i14 + 1] = f65121a;
            }
        }
        return cArr;
    }

    /* renamed from: a */
    public static char[] m3368a(byte[] bArr, boolean z) {
        if (bArr == null) {
            return null;
        }
        if (!z) {
            return m3369a(bArr);
        }
        int length = bArr.length;
        int i = ((length + 2) / 3) * 4;
        char[] cArr = new char[i + ((i / 76) * 2) + 2];
        int i2 = (length / 3) * 3;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            int i6 = i3 + 1;
            byte b = bArr[i3];
            int i7 = i6 + 1;
            byte b2 = bArr[i6];
            i3 = i7 + 1;
            byte b3 = bArr[i7];
            int i8 = i4 + 1;
            char[] cArr2 = f65122b;
            cArr[i4] = cArr2[(b >>> 2) & 63];
            int i9 = i8 + 1;
            cArr[i8] = cArr2[((b << 4) & 63) | ((b2 >>> 4) & 15)];
            int i10 = i9 + 1;
            cArr[i9] = cArr2[((b2 << 2) & 63) | ((b3 >>> 6) & 3)];
            i4 = i10 + 1;
            cArr[i10] = cArr2[b3 & 63];
            i5 += 4;
            if (i5 % 76 == 0) {
                int i11 = i4 + 1;
                cArr[i4] = '\r';
                i4 = i11 + 1;
                cArr[i11] = '\n';
            }
        }
        if (length != i3) {
            int i12 = length % 3;
            if (i12 == 1) {
                byte b4 = bArr[i3];
                int i13 = i4 + 1;
                char[] cArr3 = f65122b;
                cArr[i4] = cArr3[(b4 >>> 2) & 63];
                int i14 = i13 + 1;
                cArr[i13] = cArr3[(b4 << 4) & 63];
                int i15 = i14 + 1;
                cArr[i14] = f65121a;
                i4 = i15 + 1;
                cArr[i15] = f65121a;
            } else if (i12 == 2) {
                int i16 = i3 + 1;
                byte b5 = bArr[i3];
                byte b6 = bArr[i16];
                int i17 = i4 + 1;
                char[] cArr4 = f65122b;
                cArr[i4] = cArr4[(b5 >>> 2) & 63];
                int i18 = i17 + 1;
                cArr[i17] = cArr4[((b5 << 4) & 63) | ((b6 >>> 4) & 15)];
                int i19 = i18 + 1;
                cArr[i18] = cArr4[(b6 << 2) & 63];
                i4 = i19 + 1;
                cArr[i19] = f65121a;
            }
        }
        cArr[i4] = '\r';
        cArr[i4 + 1] = '\n';
        return cArr;
    }

    /* renamed from: b */
    public static String m3365b(String str, String str2) throws UnsupportedEncodingException {
        byte[] b = m3366b(str);
        if (str2 == null) {
            return new String(b);
        }
        return new String(b, str2);
    }

    /* renamed from: a */
    public static byte[] m3367a(char[] cArr) {
        int i;
        byte b;
        int i2;
        int i3;
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        if (length % 4 == 0) {
            int i4 = 1;
            int i5 = length - 1;
            while (i5 >= 0 && cArr[i5] == '=') {
                i5--;
            }
            int i6 = 0;
            if (i5 < 0) {
                return new byte[0];
            }
            int i7 = ((i5 + 1) * 3) / 4;
            byte[] bArr = new byte[i7];
            int i8 = (i7 / 3) * 3;
            int i9 = 0;
            while (i6 < i8) {
                try {
                    i = i9 + 1;
                    try {
                        byte b2 = f65123c[cArr[i9]];
                        int i10 = i + 1;
                        try {
                            byte b3 = f65123c[cArr[i]];
                            int i11 = i10 + 1;
                            try {
                                b = f65123c[cArr[i10]];
                                i2 = i11 + 1;
                            } catch (IndexOutOfBoundsException unused) {
                                i = i11;
                            }
                            try {
                                byte b4 = f65123c[cArr[i11]];
                                if (b2 < 0 || b3 < 0 || b < 0 || b4 < 0) {
                                    throw new IllegalArgumentException("Not B64 encoded");
                                }
                                int i12 = i6 + 1;
                                bArr[i6] = (byte) ((b2 << 2) | (b3 >>> 4));
                                int i13 = i12 + 1;
                                int i14 = b3 << 4;
                                i3 = b >>> 2;
                                bArr[i12] = (byte) (i14 | i3);
                                i6 = i13 + 1;
                                bArr[i13] = (byte) ((b << 6) | b4);
                                i9 = i2;
                            } catch (IndexOutOfBoundsException unused2) {
                                i = i2;
                                throw new IllegalArgumentException("char " + i + " was not B64 encoded");
                            }
                        } catch (IndexOutOfBoundsException unused3) {
                            i = i10;
                        }
                    } catch (IndexOutOfBoundsException unused4) {
                    }
                } catch (IndexOutOfBoundsException unused5) {
                    i = i9;
                }
            }
            if (i7 != i6) {
                int i15 = i7 % 3;
                try {
                    try {
                        if (i15 == 1) {
                            i4 = i9 + 1;
                            byte b5 = f65123c[cArr[i9]];
                            int i16 = i4 + 1;
                            byte b6 = f65123c[cArr[i4]];
                            if (b5 < 0 || b6 < 0) {
                                throw new IllegalArgumentException("Not B64 encoded");
                            }
                            bArr[i6] = (byte) ((b6 >>> 4) | (b5 << 2));
                        } else if (i15 == 2) {
                            int i17 = i9 + 1;
                            byte b7 = f65123c[cArr[i9]];
                            int i18 = i17 + 1;
                            i4 = f65123c[cArr[i17]];
                            int i19 = i18 + 1;
                            byte b8 = f65123c[cArr[i18]];
                            if (b7 < 0 || i4 < 0 || b8 < 0) {
                                throw new IllegalArgumentException("Not B64 encoded");
                            }
                            bArr[i6] = (byte) ((b7 << 2) | (i4 >>> 4));
                            bArr[i6 + 1] = (byte) ((b8 >>> 2) | (i4 << 4));
                        }
                    } catch (IndexOutOfBoundsException unused6) {
                        i = i4;
                        throw new IllegalArgumentException("char " + i + " was not B64 encoded");
                    }
                } catch (IndexOutOfBoundsException unused7) {
                    i = i3;
                    throw new IllegalArgumentException("char " + i + " was not B64 encoded");
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException("Input block size is not 4");
    }

    /* renamed from: b */
    public static byte[] m3366b(String str) {
        if (str == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() * 4) / 3);
        m3371a(str, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static void m3371a(String str, ByteArrayOutputStream byteArrayOutputStream) {
        if (str != null) {
            if (byteArrayOutputStream != null) {
                byte[] bArr = new byte[4];
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    i++;
                    char charAt = str.charAt(i);
                    if (charAt != '=') {
                        if (!Character.isWhitespace(charAt)) {
                            byte[] bArr2 = f65123c;
                            if (bArr2[charAt] >= 0) {
                                int i3 = i2 + 1;
                                bArr[i2] = bArr2[charAt];
                                if (i3 != 1) {
                                    if (i3 == 2) {
                                        byteArrayOutputStream.write((bArr[1] >>> 4) | (bArr[0] << 2));
                                    } else if (i3 == 3) {
                                        byteArrayOutputStream.write((bArr[1] << 4) | (bArr[2] >>> 2));
                                    } else if (i3 == 4) {
                                        byteArrayOutputStream.write((bArr[2] << 6) | bArr[3]);
                                        i2 = 0;
                                    }
                                }
                                i2 = i3;
                            } else {
                                throw new IllegalArgumentException("Not B64 encoded");
                            }
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            throw new IllegalArgumentException("No outputstream for decoded bytes");
        }
    }

    /* renamed from: a */
    public static void m3374a(int i, Appendable appendable) throws IOException {
        appendable.append(f65122b[(((-67108864) & i) >> 26) & 63]);
        appendable.append(f65122b[((66060288 & i) >> 20) & 63]);
        appendable.append(f65122b[((1032192 & i) >> 14) & 63]);
        appendable.append(f65122b[((i & 16128) >> 8) & 63]);
        appendable.append(f65122b[((i & 252) >> 2) & 63]);
        appendable.append(f65122b[((i & 3) << 4) & 63]);
        appendable.append(f65121a);
    }

    /* renamed from: a */
    public static void m3373a(long j, Appendable appendable) throws IOException {
        int i = (int) ((j >> 32) & (-4));
        appendable.append(f65122b[(((-67108864) & i) >> 26) & 63]);
        appendable.append(f65122b[((66060288 & i) >> 20) & 63]);
        appendable.append(f65122b[((1032192 & i) >> 14) & 63]);
        appendable.append(f65122b[((i & 16128) >> 8) & 63]);
        appendable.append(f65122b[((i & 252) >> 2) & 63]);
        appendable.append(f65122b[(((i & 3) << 4) + (((int) (j >> 28)) & 15)) & 63]);
        int i2 = 268435455 & ((int) j);
        appendable.append(f65122b[((264241152 & i2) >> 22) & 63]);
        appendable.append(f65122b[((4128768 & i2) >> 16) & 63]);
        appendable.append(f65122b[((64512 & i2) >> 10) & 63]);
        appendable.append(f65122b[((i2 & 1008) >> 4) & 63]);
        appendable.append(f65122b[((i2 & 15) << 2) & 63]);
    }
}
