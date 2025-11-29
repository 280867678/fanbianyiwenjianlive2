package p063c.p064a.p073b.p074a.p077c.p081f;

import com.umeng.analytics.pro.C6879cb;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* renamed from: c.a.b.a.c.f.a */
/* loaded from: classes.dex */
public class C1428a {

    /* renamed from: a */
    private static final byte[] f6583a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b */
    private static final byte[] f6584b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, C6879cb.f27186k, C6879cb.f27187l, C6879cb.f27188m, C6879cb.f27189n, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: c */
    private static final byte[] f6585c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: d */
    private static final byte[] f6586d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, C6879cb.f27186k, C6879cb.f27187l, C6879cb.f27188m, C6879cb.f27189n, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: e */
    private static final byte[] f6587e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: f */
    private static final byte[] f6588f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, C6879cb.f27186k, C6879cb.f27187l, C6879cb.f27188m, C6879cb.f27189n, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: c.a.b.a.c.f.a$a */
    /* loaded from: classes.dex */
    public static class C1429a extends FilterOutputStream {

        /* renamed from: a */
        private boolean f6589a;

        /* renamed from: b */
        private int f6590b;

        /* renamed from: c */
        private byte[] f6591c;

        /* renamed from: d */
        private int f6592d;

        /* renamed from: e */
        private int f6593e;

        /* renamed from: f */
        private boolean f6594f;

        /* renamed from: g */
        private byte[] f6595g;

        /* renamed from: h */
        private boolean f6596h;

        /* renamed from: i */
        private int f6597i;

        /* renamed from: j */
        private byte[] f6598j;

        public C1429a(OutputStream outputStream, int i) {
            super(outputStream);
            boolean z = true;
            this.f6594f = (i & 8) != 0;
            z = (i & 1) == 0 ? false : z;
            this.f6589a = z;
            int i2 = z ? 3 : 4;
            this.f6592d = i2;
            this.f6591c = new byte[i2];
            this.f6590b = 0;
            this.f6593e = 0;
            this.f6596h = false;
            this.f6595g = new byte[4];
            this.f6597i = i;
            this.f6598j = C1428a.m21796l(i);
        }

        /* renamed from: b */
        public void m21795b() {
            int i = this.f6590b;
            if (i > 0) {
                if (!this.f6589a) {
                    throw new IOException("Base64 input not properly padded.");
                }
                ((FilterOutputStream) this).out.write(C1428a.m21802f(this.f6595g, this.f6591c, i, this.f6597i));
                this.f6590b = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m21795b();
            super.close();
            this.f6591c = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) {
            if (this.f6596h) {
                ((FilterOutputStream) this).out.write(i);
                return;
            }
            if (this.f6589a) {
                byte[] bArr = this.f6591c;
                int i2 = this.f6590b;
                int i3 = i2 + 1;
                this.f6590b = i3;
                bArr[i2] = (byte) i;
                int i4 = this.f6592d;
                if (i3 < i4) {
                    return;
                }
                ((FilterOutputStream) this).out.write(C1428a.m21802f(this.f6595g, bArr, i4, this.f6597i));
                int i5 = this.f6593e + 4;
                this.f6593e = i5;
                if (this.f6594f && i5 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.f6593e = 0;
                }
            } else {
                byte[] bArr2 = this.f6598j;
                int i6 = i & 127;
                if (bArr2[i6] <= -5) {
                    if (bArr2[i6] != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bArr3 = this.f6591c;
                int i7 = this.f6590b;
                int i8 = i7 + 1;
                this.f6590b = i8;
                bArr3[i7] = (byte) i;
                if (i8 < this.f6592d) {
                    return;
                }
                ((FilterOutputStream) this).out.write(this.f6595g, 0, C1428a.m21804d(bArr3, 0, this.f6595g, 0, this.f6597i));
            }
            this.f6590b = 0;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            if (this.f6596h) {
                ((FilterOutputStream) this).out.write(bArr, i, i2);
                return;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                write(bArr[i + i3]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static int m21804d(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4;
        int i5;
        Objects.requireNonNull(bArr, "Source array was null.");
        Objects.requireNonNull(bArr2, "Destination array was null.");
        if (i < 0 || (i4 = i + 3) >= bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i)));
        }
        if (i2 < 0 || (i5 = i2 + 2) >= bArr2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i2)));
        }
        byte[] m21796l = m21796l(i3);
        int i6 = i + 2;
        if (bArr[i6] == 61) {
            bArr2[i2] = (byte) ((((m21796l[bArr[i + 1]] & 255) << 12) | ((m21796l[bArr[i]] & 255) << 18)) >>> 16);
            return 1;
        } else if (bArr[i4] == 61) {
            int i7 = ((m21796l[bArr[i6]] & 255) << 6) | ((m21796l[bArr[i + 1]] & 255) << 12) | ((m21796l[bArr[i]] & 255) << 18);
            bArr2[i2] = (byte) (i7 >>> 16);
            bArr2[i2 + 1] = (byte) (i7 >>> 8);
            return 2;
        } else {
            int i8 = (m21796l[bArr[i4]] & 255) | ((m21796l[bArr[i + 1]] & 255) << 12) | ((m21796l[bArr[i]] & 255) << 18) | ((m21796l[bArr[i6]] & 255) << 6);
            bArr2[i2] = (byte) (i8 >> 16);
            bArr2[i2 + 1] = (byte) (i8 >> 8);
            bArr2[i5] = (byte) i8;
            return 3;
        }
    }

    /* renamed from: e */
    private static byte[] m21803e(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        byte[] m21797k = m21797k(i4);
        int i5 = 0;
        int i6 = (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0);
        if (i2 > 2) {
            i5 = (bArr[i + 2] << 24) >>> 24;
        }
        int i7 = i6 | i5;
        if (i2 == 1) {
            bArr2[i3] = m21797k[i7 >>> 18];
            bArr2[i3 + 1] = m21797k[(i7 >>> 12) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
            return bArr2;
        } else if (i2 == 2) {
            bArr2[i3] = m21797k[i7 >>> 18];
            bArr2[i3 + 1] = m21797k[(i7 >>> 12) & 63];
            bArr2[i3 + 2] = m21797k[(i7 >>> 6) & 63];
            bArr2[i3 + 3] = 61;
            return bArr2;
        } else if (i2 != 3) {
            return bArr2;
        } else {
            bArr2[i3] = m21797k[i7 >>> 18];
            bArr2[i3 + 1] = m21797k[(i7 >>> 12) & 63];
            bArr2[i3 + 2] = m21797k[(i7 >>> 6) & 63];
            bArr2[i3 + 3] = m21797k[i7 & 63];
            return bArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static byte[] m21802f(byte[] bArr, byte[] bArr2, int i, int i2) {
        m21803e(bArr2, 0, i, bArr, 0, i2);
        return bArr;
    }

    /* renamed from: g */
    public static String m21801g(byte[] bArr) {
        return (bArr == null || bArr.length <= 0) ? "" : m21800h(bArr);
    }

    /* renamed from: h */
    public static String m21800h(byte[] bArr) {
        try {
            return m21799i(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static String m21799i(byte[] bArr, int i, int i2, int i3) {
        byte[] m21798j = m21798j(bArr, i, i2, i3);
        try {
            return new String(m21798j, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(m21798j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static byte[] m21798j(byte[] bArr, int i, int i2, int i3) {
        ByteArrayOutputStream byteArrayOutputStream;
        C1429a c1429a;
        GZIPOutputStream gZIPOutputStream;
        Objects.requireNonNull(bArr, "Cannot serialize a null array.");
        if (i < 0) {
            throw new IllegalArgumentException("Cannot have negative offset: " + i);
        } else if (i2 < 0) {
            throw new IllegalArgumentException("Cannot have length offset: " + i2);
        } else if (i + i2 > bArr.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length)));
        } else {
            if ((i3 & 2) == 0) {
                boolean z = (i3 & 8) != 0;
                int i4 = ((i2 / 3) * 4) + (i2 % 3 > 0 ? 4 : 0);
                if (z) {
                    i4 += i4 / 76;
                }
                int i5 = i4;
                byte[] bArr2 = new byte[i5];
                int i6 = i2 - 2;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                while (i7 < i6) {
                    int i10 = i7;
                    m21803e(bArr, i7 + i, 3, bArr2, i8, i3);
                    int i11 = i9 + 4;
                    if (!z || i11 < 76) {
                        i9 = i11;
                    } else {
                        bArr2[i8 + 4] = 10;
                        i8++;
                        i9 = 0;
                    }
                    i7 = i10 + 3;
                    i8 += 4;
                }
                int i12 = i7;
                if (i12 < i2) {
                    m21803e(bArr, i12 + i, i2 - i12, bArr2, i8, i3);
                    i8 += 4;
                }
                int i13 = i8;
                if (i13 > i5 - 1) {
                    return bArr2;
                }
                byte[] bArr3 = new byte[i13];
                System.arraycopy(bArr2, 0, bArr3, 0, i13);
                return bArr3;
            }
            GZIPOutputStream gZIPOutputStream2 = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    c1429a = new C1429a(byteArrayOutputStream, i3 | 1);
                    try {
                        gZIPOutputStream = new GZIPOutputStream(c1429a);
                    } catch (IOException e) {
                        e = e;
                        gZIPOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            gZIPOutputStream2.close();
                        } catch (Exception unused) {
                        }
                        try {
                            c1429a.close();
                        } catch (Exception unused2) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused3) {
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    c1429a = null;
                    gZIPOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    c1429a = null;
                }
            } catch (IOException e3) {
                e = e3;
                c1429a = null;
                gZIPOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = 0;
                c1429a = null;
            }
            try {
                gZIPOutputStream.write(bArr, i, i2);
                gZIPOutputStream.close();
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused4) {
                }
                try {
                    c1429a.close();
                } catch (Exception unused5) {
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused6) {
                }
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e4) {
                e = e4;
                gZIPOutputStream2 = byteArrayOutputStream;
                try {
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = gZIPOutputStream2;
                    gZIPOutputStream2 = gZIPOutputStream;
                    gZIPOutputStream2.close();
                    c1429a.close();
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                gZIPOutputStream2 = gZIPOutputStream;
                gZIPOutputStream2.close();
                c1429a.close();
                byteArrayOutputStream.close();
                throw th;
            }
        }
    }

    /* renamed from: k */
    private static final byte[] m21797k(int i) {
        return (i & 16) == 16 ? f6585c : (i & 32) == 32 ? f6587e : f6583a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static final byte[] m21796l(int i) {
        return (i & 16) == 16 ? f6586d : (i & 32) == 32 ? f6588f : f6584b;
    }
}
