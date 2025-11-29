package com.one.cucumber.utils;

import com.fasterxml.jackson.core.C4781d;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.one.cucumber.utils.e */
/* loaded from: classes4.dex */
public class C10692e {
    private C10692e() {
    }

    /* renamed from: a */
    public static C10697d m36247a() {
        return C10697d.f36329a;
    }

    /* renamed from: b */
    public static C10697d m36244b() {
        return C10697d.f36330b;
    }

    /* renamed from: c */
    public static C10697d m36243c() {
        return C10697d.f36331c;
    }

    /* renamed from: a */
    public static C10697d m36246a(int i, byte[] bArr) {
        m36245a(bArr);
        int[] iArr = C10695b.f36315f;
        for (byte b : bArr) {
            if (iArr[b & 255] != -1) {
                throw new IllegalArgumentException("Illegal base64 line separator character 0x" + Integer.toString(b, 16));
            }
        }
        if (i <= 0) {
            return C10697d.f36329a;
        }
        return new C10697d(false, bArr, (i >> 2) << 2, true);
    }

    /* renamed from: d */
    public static C10695b m36242d() {
        return C10695b.f36312a;
    }

    /* renamed from: e */
    public static C10695b m36241e() {
        return C10695b.f36313b;
    }

    /* renamed from: f */
    public static C10695b m36240f() {
        return C10695b.f36314c;
    }

    /* renamed from: com.one.cucumber.utils.e$d */
    /* loaded from: classes4.dex */
    public static class C10697d {

        /* renamed from: j */
        private static final int f36334j = 76;

        /* renamed from: d */
        private final byte[] f36336d;

        /* renamed from: e */
        private final int f36337e;

        /* renamed from: f */
        private final boolean f36338f;

        /* renamed from: g */
        private final boolean f36339g;

        /* renamed from: h */
        private static final char[] f36332h = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', C4781d.f14060a};

        /* renamed from: i */
        private static final char[] f36333i = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};

        /* renamed from: k */
        private static final byte[] f36335k = {13, 10};

        /* renamed from: a */
        static final C10697d f36329a = new C10697d(false, null, -1, true);

        /* renamed from: b */
        static final C10697d f36330b = new C10697d(true, null, -1, true);

        /* renamed from: c */
        static final C10697d f36331c = new C10697d(false, f36335k, 76, true);

        private C10697d(boolean z, byte[] bArr, int i, boolean z2) {
            this.f36338f = z;
            this.f36336d = bArr;
            this.f36337e = i;
            this.f36339g = z2;
        }

        /* renamed from: a */
        private final int m36230a(int i) {
            int i2;
            if (this.f36339g) {
                i2 = ((i + 2) / 3) * 4;
            } else {
                int i3 = i % 3;
                i2 = ((i / 3) * 4) + (i3 == 0 ? 0 : i3 + 1);
            }
            int i4 = this.f36337e;
            return i4 > 0 ? i2 + (((i2 - 1) / i4) * this.f36336d.length) : i2;
        }

        /* renamed from: a */
        public byte[] m36227a(byte[] bArr) {
            byte[] bArr2 = new byte[m36230a(bArr.length)];
            int a = m36226a(bArr, 0, bArr.length, bArr2);
            return a != bArr2.length ? Arrays.copyOf(bArr2, a) : bArr2;
        }

        /* renamed from: a */
        public int m36225a(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= m36230a(bArr.length)) {
                return m36226a(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for encoding all input bytes");
        }

        /* renamed from: b */
        public String m36223b(byte[] bArr) {
            byte[] a = m36227a(bArr);
            return new String(a, 0, 0, a.length);
        }

        /* renamed from: a */
        public ByteBuffer m36228a(ByteBuffer byteBuffer) {
            int i;
            byte[] bArr = new byte[m36230a(byteBuffer.remaining())];
            if (byteBuffer.hasArray()) {
                i = m36226a(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.arrayOffset() + byteBuffer.limit(), bArr);
                byteBuffer.position(byteBuffer.limit());
            } else {
                byte[] bArr2 = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr2);
                i = m36226a(bArr2, 0, bArr2.length, bArr);
            }
            if (i != bArr.length) {
                bArr = Arrays.copyOf(bArr, i);
            }
            return ByteBuffer.wrap(bArr);
        }

        /* renamed from: a */
        public OutputStream m36229a(OutputStream outputStream) {
            C10692e.m36245a(outputStream);
            return new C10696c(outputStream, this.f36338f ? f36333i : f36332h, this.f36336d, this.f36337e, this.f36339g);
        }

        /* renamed from: a */
        public C10697d m36231a() {
            return !this.f36339g ? this : new C10697d(this.f36338f, this.f36336d, this.f36337e, false);
        }

        /* renamed from: a */
        private int m36226a(byte[] bArr, int i, int i2, byte[] bArr2) {
            char[] cArr = this.f36338f ? f36333i : f36332h;
            int i3 = ((i2 - i) / 3) * 3;
            int i4 = i + i3;
            int i5 = this.f36337e;
            if (i5 > 0 && i3 > (i5 / 4) * 3) {
                i3 = (i5 / 4) * 3;
            }
            int i6 = 0;
            while (i < i4) {
                int min = Math.min(i + i3, i4);
                int i7 = i;
                int i8 = i6;
                while (i7 < min) {
                    int i9 = i7 + 1;
                    int i10 = i9 + 1;
                    int i11 = ((bArr[i7] & 255) << 16) | ((bArr[i9] & 255) << 8);
                    i7 = i10 + 1;
                    int i12 = i11 | (bArr[i10] & 255);
                    int i13 = i8 + 1;
                    bArr2[i8] = (byte) cArr[(i12 >>> 18) & 63];
                    int i14 = i13 + 1;
                    bArr2[i13] = (byte) cArr[(i12 >>> 12) & 63];
                    int i15 = i14 + 1;
                    bArr2[i14] = (byte) cArr[(i12 >>> 6) & 63];
                    i8 = i15 + 1;
                    bArr2[i15] = (byte) cArr[i12 & 63];
                }
                int i16 = ((min - i) / 3) * 4;
                i6 += i16;
                if (i16 == this.f36337e && min < i2) {
                    int i17 = i6;
                    for (byte b : this.f36336d) {
                        i17++;
                        bArr2[i17] = b;
                    }
                    i6 = i17;
                }
                i = min;
            }
            if (i >= i2) {
                return i6;
            }
            int i18 = i + 1;
            int i19 = bArr[i] & 255;
            int i20 = i6 + 1;
            bArr2[i6] = (byte) cArr[i19 >> 2];
            if (i18 == i2) {
                int i21 = i20 + 1;
                bArr2[i20] = (byte) cArr[(i19 << 4) & 63];
                if (!this.f36339g) {
                    return i21;
                }
                int i22 = i21 + 1;
                bArr2[i21] = 61;
                int i23 = i22 + 1;
                bArr2[i22] = 61;
                return i23;
            }
            int i24 = bArr[i18] & 255;
            int i25 = i20 + 1;
            bArr2[i20] = (byte) cArr[((i19 << 4) & 63) | (i24 >> 4)];
            int i26 = i25 + 1;
            bArr2[i25] = (byte) cArr[(i24 << 2) & 63];
            if (!this.f36339g) {
                return i26;
            }
            int i27 = i26 + 1;
            bArr2[i26] = 61;
            return i27;
        }
    }

    /* renamed from: com.one.cucumber.utils.e$b */
    /* loaded from: classes4.dex */
    public static class C10695b {

        /* renamed from: a */
        static final C10695b f36312a;

        /* renamed from: b */
        static final C10695b f36313b;

        /* renamed from: c */
        static final C10695b f36314c;

        /* renamed from: f */
        private static final int[] f36315f = new int[256];

        /* renamed from: g */
        private static final int[] f36316g;

        /* renamed from: d */
        private final boolean f36317d;

        /* renamed from: e */
        private final boolean f36318e;

        private C10695b(boolean z, boolean z2) {
            this.f36317d = z;
            this.f36318e = z2;
        }

        static {
            Arrays.fill(f36315f, -1);
            for (int i = 0; i < C10697d.f36332h.length; i++) {
                f36315f[C10697d.f36332h[i]] = i;
            }
            f36315f[61] = -2;
            f36316g = new int[256];
            Arrays.fill(f36316g, -1);
            for (int i2 = 0; i2 < C10697d.f36333i.length; i2++) {
                f36316g[C10697d.f36333i[i2]] = i2;
            }
            f36316g[61] = -2;
            f36312a = new C10695b(false, false);
            f36313b = new C10695b(true, false);
            f36314c = new C10695b(false, true);
        }

        /* renamed from: a */
        public byte[] m36236a(byte[] bArr) {
            byte[] bArr2 = new byte[m36235a(bArr, 0, bArr.length)];
            int a = m36234a(bArr, 0, bArr.length, bArr2);
            return a != bArr2.length ? Arrays.copyOf(bArr2, a) : bArr2;
        }

        /* renamed from: a */
        public int m36233a(byte[] bArr, byte[] bArr2) {
            if (bArr2.length >= m36235a(bArr, 0, bArr.length)) {
                return m36234a(bArr, 0, bArr.length, bArr2);
            }
            throw new IllegalArgumentException("Output byte array is too small for decoding all input bytes");
        }

        /* renamed from: a */
        public ByteBuffer m36237a(ByteBuffer byteBuffer) {
            int i;
            int i2;
            byte[] bArr;
            int position = byteBuffer.position();
            try {
                if (byteBuffer.hasArray()) {
                    bArr = byteBuffer.array();
                    i2 = byteBuffer.arrayOffset() + byteBuffer.position();
                    i = byteBuffer.arrayOffset() + byteBuffer.limit();
                    byteBuffer.position(byteBuffer.limit());
                } else {
                    bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    i = bArr.length;
                    i2 = 0;
                }
                byte[] bArr2 = new byte[m36235a(bArr, i2, i)];
                return ByteBuffer.wrap(bArr2, 0, m36234a(bArr, i2, i, bArr2));
            } catch (IllegalArgumentException e) {
                byteBuffer.position(position);
                throw e;
            }
        }

        /* renamed from: a */
        public InputStream m36238a(InputStream inputStream) {
            C10692e.m36245a(inputStream);
            return new C10694a(inputStream, this.f36317d ? f36316g : f36315f, this.f36318e);
        }

        /* renamed from: a */
        private int m36235a(byte[] bArr, int i, int i2) {
            int i3;
            int[] iArr = this.f36317d ? f36316g : f36315f;
            int i4 = i2 - i;
            int i5 = 0;
            if (i4 == 0) {
                return 0;
            }
            if (i4 >= 2) {
                if (this.f36318e) {
                    int i6 = 0;
                    while (true) {
                        if (i >= i2) {
                            break;
                        }
                        int i7 = i + 1;
                        int i8 = bArr[i] & 255;
                        if (i8 == 61) {
                            i4 -= (i2 - i7) + 1;
                            break;
                        }
                        if (iArr[i8] == -1) {
                            i6++;
                        }
                        i = i7;
                    }
                    i4 -= i6;
                } else if (bArr[i2 - 1] == 61) {
                    i5 = bArr[i2 - 2] == 61 ? 2 : 1;
                }
                if (i5 == 0 && (i3 = i4 & 3) != 0) {
                    i5 = 4 - i3;
                }
                return (((i4 + 3) / 4) * 3) - i5;
            } else if (this.f36318e && iArr[0] == -1) {
                return 0;
            } else {
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
            if (r11[r8] == 61) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
            if (r4 != 18) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
            if (r4 != 6) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
            r5 = r5 + 1;
            r14[r5] = (byte) (r3 >> 16);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
            if (r4 != 0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
            r1 = r5 + 1;
            r14[r5] = (byte) (r3 >> 16);
            r5 = r1 + 1;
            r14[r1] = (byte) (r3 >> 8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
            if (r4 == 12) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
            if (r12 >= r13) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
            if (r10.f36318e == false) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
            r14 = r12 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00ac, code lost:
            if (r0[r11[r12]] >= 0) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:
            r12 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00b0, code lost:
            r12 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
            throw new java.lang.IllegalArgumentException("Input byte array has incorrect ending byte at " + r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d1, code lost:
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private int m36234a(byte[] r11, int r12, int r13, byte[] r14) {
            /*
                Method dump skipped, instructions count: 211
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.utils.C10692e.C10695b.m36234a(byte[], int, int, byte[]):int");
        }
    }

    /* renamed from: com.one.cucumber.utils.e$c */
    /* loaded from: classes4.dex */
    private static class C10696c extends FilterOutputStream {

        /* renamed from: b */
        private int f36320b;

        /* renamed from: c */
        private int f36321c;

        /* renamed from: d */
        private int f36322d;

        /* renamed from: f */
        private final char[] f36324f;

        /* renamed from: g */
        private final byte[] f36325g;

        /* renamed from: h */
        private final int f36326h;

        /* renamed from: i */
        private final boolean f36327i;

        /* renamed from: a */
        private int f36319a = 0;

        /* renamed from: e */
        private boolean f36323e = false;

        /* renamed from: j */
        private int f36328j = 0;

        C10696c(OutputStream outputStream, char[] cArr, byte[] bArr, int i, boolean z) {
            super(outputStream);
            this.f36324f = cArr;
            this.f36325g = bArr;
            this.f36326h = i;
            this.f36327i = z;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            write(new byte[]{(byte) (i & 255)}, 0, 1);
        }

        /* renamed from: a */
        private void m36232a() throws IOException {
            if (this.f36328j == this.f36326h) {
                this.out.write(this.f36325g);
                this.f36328j = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (this.f36323e) {
                throw new IOException("Stream is closed");
            } else if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            } else if (i2 != 0) {
                int i3 = this.f36319a;
                if (i3 != 0) {
                    if (i3 == 1) {
                        i++;
                        this.f36321c = bArr[i] & 255;
                        i2--;
                        if (i2 == 0) {
                            this.f36319a = i3 + 1;
                            return;
                        }
                    }
                    i++;
                    this.f36322d = bArr[i] & 255;
                    i2--;
                    m36232a();
                    this.out.write(this.f36324f[this.f36320b >> 2]);
                    this.out.write(this.f36324f[((this.f36320b << 4) & 63) | (this.f36321c >> 4)]);
                    this.out.write(this.f36324f[((this.f36321c << 2) & 63) | (this.f36322d >> 6)]);
                    this.out.write(this.f36324f[this.f36322d & 63]);
                    this.f36328j += 4;
                }
                int i4 = i2 / 3;
                this.f36319a = i2 - (i4 * 3);
                while (true) {
                    i4--;
                    if (i4 <= 0) {
                        break;
                    }
                    m36232a();
                    int i5 = i + 1;
                    int i6 = i5 + 1;
                    int i7 = ((bArr[i] & 255) << 16) | ((bArr[i5] & 255) << 8);
                    i = i6 + 1;
                    int i8 = i7 | (bArr[i6] & 255);
                    this.out.write(this.f36324f[(i8 >>> 18) & 63]);
                    this.out.write(this.f36324f[(i8 >>> 12) & 63]);
                    this.out.write(this.f36324f[(i8 >>> 6) & 63]);
                    this.out.write(this.f36324f[i8 & 63]);
                    this.f36328j += 4;
                }
                int i9 = this.f36319a;
                if (i9 == 1) {
                    this.f36320b = bArr[i] & 255;
                } else if (i9 == 2) {
                    this.f36320b = bArr[i] & 255;
                    this.f36321c = bArr[i + 1] & 255;
                }
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f36323e) {
                this.f36323e = true;
                int i = this.f36319a;
                if (i == 1) {
                    m36232a();
                    this.out.write(this.f36324f[this.f36320b >> 2]);
                    this.out.write(this.f36324f[(this.f36320b << 4) & 63]);
                    if (this.f36327i) {
                        this.out.write(61);
                        this.out.write(61);
                    }
                } else if (i == 2) {
                    m36232a();
                    this.out.write(this.f36324f[this.f36320b >> 2]);
                    this.out.write(this.f36324f[((this.f36320b << 4) & 63) | (this.f36321c >> 4)]);
                    this.out.write(this.f36324f[(this.f36321c << 2) & 63]);
                    if (this.f36327i) {
                        this.out.write(61);
                    }
                }
                this.f36319a = 0;
                this.out.close();
            }
        }
    }

    /* renamed from: com.one.cucumber.utils.e$a */
    /* loaded from: classes4.dex */
    private static class C10694a extends InputStream {

        /* renamed from: a */
        private final InputStream f36303a;

        /* renamed from: b */
        private final boolean f36304b;

        /* renamed from: c */
        private final int[] f36305c;

        /* renamed from: d */
        private int f36306d = 0;

        /* renamed from: e */
        private int f36307e = 18;

        /* renamed from: f */
        private int f36308f = -8;

        /* renamed from: g */
        private boolean f36309g = false;

        /* renamed from: h */
        private boolean f36310h = false;

        /* renamed from: i */
        private byte[] f36311i = new byte[1];

        C10694a(InputStream inputStream, int[] iArr, boolean z) {
            this.f36303a = inputStream;
            this.f36305c = iArr;
            this.f36304b = z;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (read(this.f36311i, 0, 1) == -1) {
                return -1;
            }
            return this.f36311i[0] & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            if (this.f36310h) {
                throw new IOException("Stream is closed");
            } else if (this.f36309g && this.f36308f < 0) {
                return -1;
            } else {
                if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
                    throw new IndexOutOfBoundsException();
                }
                if (this.f36308f >= 0) {
                    int i4 = i;
                    while (i2 != 0) {
                        i3 = i4 + 1;
                        int i5 = this.f36306d;
                        int i6 = this.f36308f;
                        bArr[i4] = (byte) (i5 >> i6);
                        i2--;
                        this.f36308f = i6 - 8;
                        if (this.f36308f < 0) {
                            this.f36306d = 0;
                        } else {
                            i4 = i3;
                        }
                    }
                    return i4 - i;
                }
                i3 = i;
                while (true) {
                    if (i2 <= 0) {
                        break;
                    }
                    int read = this.f36303a.read();
                    if (read == -1) {
                        this.f36309g = true;
                        int i7 = this.f36307e;
                        if (i7 != 18) {
                            if (i7 != 12) {
                                int i8 = i3 + 1;
                                int i9 = this.f36306d;
                                bArr[i3] = (byte) (i9 >> 16);
                                int i10 = i2 - 1;
                                if (i7 == 0) {
                                    if (i10 == 0) {
                                        this.f36306d = i9 >> 8;
                                        this.f36308f = 0;
                                    } else {
                                        i3 = i8 + 1;
                                        bArr[i8] = (byte) (i9 >> 8);
                                    }
                                }
                                i3 = i8;
                            } else {
                                throw new IOException("Base64 stream has one un-decoded dangling byte.");
                            }
                        }
                        if (i3 == i) {
                            return -1;
                        }
                        return i3 - i;
                    } else if (read == 61) {
                        int i11 = this.f36307e;
                        if (i11 == 18 || i11 == 12 || (i11 == 6 && this.f36303a.read() != 61)) {
                            throw new IOException("Illegal base64 ending sequence:" + this.f36307e);
                        }
                        int i12 = i3 + 1;
                        int i13 = this.f36306d;
                        bArr[i3] = (byte) (i13 >> 16);
                        int i14 = i2 - 1;
                        if (this.f36307e == 0) {
                            if (i14 == 0) {
                                this.f36306d = i13 >> 8;
                                this.f36308f = 0;
                            } else {
                                i3 = i12 + 1;
                                bArr[i12] = (byte) (i13 >> 8);
                                this.f36309g = true;
                            }
                        }
                        i3 = i12;
                        this.f36309g = true;
                    } else {
                        int i15 = this.f36305c[read];
                        if (i15 != -1) {
                            int i16 = this.f36306d;
                            int i17 = this.f36307e;
                            this.f36306d = (i15 << i17) | i16;
                            if (i17 == 0) {
                                this.f36307e = 18;
                                this.f36308f = 16;
                                while (true) {
                                    int i18 = this.f36308f;
                                    if (i18 < 0) {
                                        this.f36306d = 0;
                                        break;
                                    }
                                    int i19 = i3 + 1;
                                    bArr[i3] = (byte) (this.f36306d >> i18);
                                    i2--;
                                    this.f36308f = i18 - 8;
                                    if (i2 == 0 && this.f36308f >= 0) {
                                        return i19 - i;
                                    }
                                    i3 = i19;
                                }
                            } else {
                                this.f36307e = i17 - 6;
                            }
                        } else if (!this.f36304b) {
                            throw new IOException("Illegal base64 character " + Integer.toString(i15, 16));
                        }
                    }
                }
                return i3 - i;
            }
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (!this.f36310h) {
                return this.f36303a.available();
            }
            throw new IOException("Stream is closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f36310h) {
                this.f36310h = true;
                this.f36303a.close();
            }
        }
    }

    /* renamed from: a */
    public static <T> T m36245a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }
}
