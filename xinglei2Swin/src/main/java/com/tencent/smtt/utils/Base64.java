package com.tencent.smtt.utils;

import com.facebook.stetho.dumpapp.Framer;
import java.io.UnsupportedEncodingException;
import org.apache.commons.compress.archivers.tar.TarConstants;

public class Base64 {
    static final /* synthetic */ boolean a = (Base64.class.desiredAssertionStatus() ^ 1);

    static abstract class a {
        public byte[] a;
        public int b;

        a() {
        }
    }

    static class b extends a {
        static final /* synthetic */ boolean g = (Base64.class.desiredAssertionStatus() ^ 1);
        private static final byte[] h = new byte[]{(byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70, (byte) 71, (byte) 72, (byte) 73, (byte) 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 77, (byte) 78, (byte) 79, (byte) 80, (byte) 81, (byte) 82, TarConstants.LF_GNUTYPE_SPARSE, (byte) 84, (byte) 85, (byte) 86, (byte) 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 89, (byte) 90, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 104, (byte) 105, (byte) 106, (byte) 107, (byte) 108, (byte) 109, (byte) 110, (byte) 111, (byte) 112, (byte) 113, (byte) 114, (byte) 115, (byte) 116, (byte) 117, (byte) 118, (byte) 119, (byte) 120, (byte) 121, (byte) 122, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, (byte) 43, (byte) 47};
        private static final byte[] i = new byte[]{(byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70, (byte) 71, (byte) 72, (byte) 73, (byte) 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 77, (byte) 78, (byte) 79, (byte) 80, (byte) 81, (byte) 82, TarConstants.LF_GNUTYPE_SPARSE, (byte) 84, (byte) 85, (byte) 86, (byte) 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 89, (byte) 90, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 104, (byte) 105, (byte) 106, (byte) 107, (byte) 108, (byte) 109, (byte) 110, (byte) 111, (byte) 112, (byte) 113, (byte) 114, (byte) 115, (byte) 116, (byte) 117, (byte) 118, (byte) 119, (byte) 120, (byte) 121, (byte) 122, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_REQUEST_FRAME_PREFIX};
        int c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        private final byte[] j;
        private int k;
        private final byte[] l;

        public b(int i, byte[] bArr) {
            this.a = bArr;
            boolean z = true;
            this.d = (i & 1) == 0;
            this.e = (i & 2) == 0;
            if ((i & 4) == 0) {
                z = false;
            }
            this.f = z;
            this.l = (i & 8) == 0 ? h : i;
            this.j = new byte[2];
            this.c = 0;
            this.k = this.e ? 19 : -1;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            /*
            r17 = this;
            r0 = r17;
            r1 = r0.l;
            r2 = r0.a;
            r3 = r0.k;
            r4 = r20 + r19;
            r5 = r0.c;
            r6 = -1;
            r7 = 0;
            r8 = 2;
            r9 = 1;
            if (r5 == 0) goto L_0x0053;
        L_0x0012:
            if (r5 == r9) goto L_0x0034;
        L_0x0014:
            if (r5 == r8) goto L_0x0017;
        L_0x0016:
            goto L_0x0053;
        L_0x0017:
            r5 = r19 + 1;
            if (r5 > r4) goto L_0x0053;
        L_0x001b:
            r10 = r0.j;
            r11 = r10[r7];
            r11 = r11 & 255;
            r11 = r11 << 16;
            r10 = r10[r9];
            r10 = r10 & 255;
            r10 = r10 << 8;
            r10 = r10 | r11;
            r11 = r18[r19];
            r11 = r11 & 255;
            r10 = r10 | r11;
            r0.c = r7;
            r11 = r5;
            r5 = r10;
            goto L_0x0056;
        L_0x0034:
            r5 = r19 + 2;
            if (r5 > r4) goto L_0x0053;
        L_0x0038:
            r5 = r0.j;
            r5 = r5[r7];
            r5 = r5 & 255;
            r5 = r5 << 16;
            r10 = r19 + 1;
            r11 = r18[r19];
            r11 = r11 & 255;
            r11 = r11 << 8;
            r5 = r5 | r11;
            r11 = r10 + 1;
            r10 = r18[r10];
            r10 = r10 & 255;
            r5 = r5 | r10;
            r0.c = r7;
            goto L_0x0056;
        L_0x0053:
            r11 = r19;
            r5 = -1;
        L_0x0056:
            r12 = 4;
            r13 = 13;
            r14 = 10;
            if (r5 == r6) goto L_0x0092;
        L_0x005d:
            r6 = r5 >> 18;
            r6 = r6 & 63;
            r6 = r1[r6];
            r2[r7] = r6;
            r6 = r5 >> 12;
            r6 = r6 & 63;
            r6 = r1[r6];
            r2[r9] = r6;
            r6 = r5 >> 6;
            r6 = r6 & 63;
            r6 = r1[r6];
            r2[r8] = r6;
            r5 = r5 & 63;
            r5 = r1[r5];
            r6 = 3;
            r2[r6] = r5;
            r3 = r3 + -1;
            if (r3 != 0) goto L_0x0090;
        L_0x0080:
            r3 = r0.f;
            if (r3 == 0) goto L_0x0088;
        L_0x0084:
            r3 = 5;
            r2[r12] = r13;
            goto L_0x0089;
        L_0x0088:
            r3 = 4;
        L_0x0089:
            r5 = r3 + 1;
            r2[r3] = r14;
        L_0x008d:
            r3 = 19;
            goto L_0x0093;
        L_0x0090:
            r5 = 4;
            goto L_0x0093;
        L_0x0092:
            r5 = 0;
        L_0x0093:
            r6 = r11 + 3;
            if (r6 > r4) goto L_0x00e9;
        L_0x0097:
            r15 = r18[r11];
            r15 = r15 & 255;
            r15 = r15 << 16;
            r16 = r11 + 1;
            r10 = r18[r16];
            r10 = r10 & 255;
            r10 = r10 << 8;
            r10 = r10 | r15;
            r11 = r11 + 2;
            r11 = r18[r11];
            r11 = r11 & 255;
            r10 = r10 | r11;
            r11 = r10 >> 18;
            r11 = r11 & 63;
            r11 = r1[r11];
            r2[r5] = r11;
            r11 = r5 + 1;
            r15 = r10 >> 12;
            r15 = r15 & 63;
            r15 = r1[r15];
            r2[r11] = r15;
            r11 = r5 + 2;
            r15 = r10 >> 6;
            r15 = r15 & 63;
            r15 = r1[r15];
            r2[r11] = r15;
            r11 = r5 + 3;
            r10 = r10 & 63;
            r10 = r1[r10];
            r2[r11] = r10;
            r5 = r5 + 4;
            r3 = r3 + -1;
            if (r3 != 0) goto L_0x00e7;
        L_0x00d7:
            r3 = r0.f;
            if (r3 == 0) goto L_0x00e0;
        L_0x00db:
            r3 = r5 + 1;
            r2[r5] = r13;
            goto L_0x00e1;
        L_0x00e0:
            r3 = r5;
        L_0x00e1:
            r5 = r3 + 1;
            r2[r3] = r14;
            r11 = r6;
            goto L_0x008d;
        L_0x00e7:
            r11 = r6;
            goto L_0x0093;
        L_0x00e9:
            if (r21 == 0) goto L_0x01e0;
        L_0x00eb:
            r6 = r0.c;
            r10 = r11 - r6;
            r15 = r4 + -1;
            if (r10 != r15) goto L_0x013d;
        L_0x00f3:
            if (r6 <= 0) goto L_0x00fb;
        L_0x00f5:
            r6 = r0.j;
            r6 = r6[r7];
            r7 = 1;
            goto L_0x0101;
        L_0x00fb:
            r6 = r11 + 1;
            r8 = r18[r11];
            r11 = r6;
            r6 = r8;
        L_0x0101:
            r6 = r6 & 255;
            r6 = r6 << r12;
            r8 = r0.c;
            r8 = r8 - r7;
            r0.c = r8;
            r7 = r5 + 1;
            r8 = r6 >> 6;
            r8 = r8 & 63;
            r8 = r1[r8];
            r2[r5] = r8;
            r5 = r7 + 1;
            r6 = r6 & 63;
            r1 = r1[r6];
            r2[r7] = r1;
            r1 = r0.d;
            if (r1 == 0) goto L_0x0129;
        L_0x011f:
            r1 = r5 + 1;
            r6 = 61;
            r2[r5] = r6;
            r5 = r1 + 1;
            r2[r1] = r6;
        L_0x0129:
            r1 = r0.e;
            if (r1 == 0) goto L_0x01c4;
        L_0x012d:
            r1 = r0.f;
            if (r1 == 0) goto L_0x0136;
        L_0x0131:
            r1 = r5 + 1;
            r2[r5] = r13;
            goto L_0x0137;
        L_0x0136:
            r1 = r5;
        L_0x0137:
            r5 = r1 + 1;
            r2[r1] = r14;
            goto L_0x01c4;
        L_0x013d:
            r10 = r11 - r6;
            r12 = r4 + -2;
            if (r10 != r12) goto L_0x01ac;
        L_0x0143:
            if (r6 <= r9) goto L_0x014b;
        L_0x0145:
            r6 = r0.j;
            r6 = r6[r7];
            r7 = 1;
            goto L_0x0151;
        L_0x014b:
            r6 = r11 + 1;
            r10 = r18[r11];
            r11 = r6;
            r6 = r10;
        L_0x0151:
            r6 = r6 & 255;
            r6 = r6 << r14;
            r10 = r0.c;
            if (r10 <= 0) goto L_0x0161;
        L_0x0158:
            r10 = r0.j;
            r12 = r7 + 1;
            r7 = r10[r7];
            r10 = r11;
            r11 = r7;
            goto L_0x0166;
        L_0x0161:
            r10 = r11 + 1;
            r11 = r18[r11];
            r12 = r7;
        L_0x0166:
            r7 = r11 & 255;
            r7 = r7 << r8;
            r6 = r6 | r7;
            r7 = r0.c;
            r7 = r7 - r12;
            r0.c = r7;
            r7 = r5 + 1;
            r8 = r6 >> 12;
            r8 = r8 & 63;
            r8 = r1[r8];
            r2[r5] = r8;
            r5 = r7 + 1;
            r8 = r6 >> 6;
            r8 = r8 & 63;
            r8 = r1[r8];
            r2[r7] = r8;
            r7 = r5 + 1;
            r6 = r6 & 63;
            r1 = r1[r6];
            r2[r5] = r1;
            r1 = r0.d;
            if (r1 == 0) goto L_0x0196;
        L_0x018f:
            r1 = r7 + 1;
            r5 = 61;
            r2[r7] = r5;
            goto L_0x0197;
        L_0x0196:
            r1 = r7;
        L_0x0197:
            r5 = r0.e;
            if (r5 == 0) goto L_0x01a9;
        L_0x019b:
            r5 = r0.f;
            if (r5 == 0) goto L_0x01a4;
        L_0x019f:
            r5 = r1 + 1;
            r2[r1] = r13;
            r1 = r5;
        L_0x01a4:
            r5 = r1 + 1;
            r2[r1] = r14;
            r1 = r5;
        L_0x01a9:
            r5 = r1;
            r11 = r10;
            goto L_0x01c4;
        L_0x01ac:
            r1 = r0.e;
            if (r1 == 0) goto L_0x01c4;
        L_0x01b0:
            if (r5 <= 0) goto L_0x01c4;
        L_0x01b2:
            r1 = 19;
            if (r3 == r1) goto L_0x01c4;
        L_0x01b6:
            r1 = r0.f;
            if (r1 == 0) goto L_0x01bf;
        L_0x01ba:
            r1 = r5 + 1;
            r2[r5] = r13;
            goto L_0x01c0;
        L_0x01bf:
            r1 = r5;
        L_0x01c0:
            r5 = r1 + 1;
            r2[r1] = r14;
        L_0x01c4:
            r1 = g;
            if (r1 != 0) goto L_0x01d3;
        L_0x01c8:
            r1 = r0.c;
            if (r1 != 0) goto L_0x01cd;
        L_0x01cc:
            goto L_0x01d3;
        L_0x01cd:
            r1 = new java.lang.AssertionError;
            r1.<init>();
            throw r1;
        L_0x01d3:
            r1 = g;
            if (r1 != 0) goto L_0x020b;
        L_0x01d7:
            if (r11 != r4) goto L_0x01da;
        L_0x01d9:
            goto L_0x020b;
        L_0x01da:
            r1 = new java.lang.AssertionError;
            r1.<init>();
            throw r1;
        L_0x01e0:
            r1 = r4 + -1;
            if (r11 != r1) goto L_0x01f1;
        L_0x01e4:
            r1 = r0.j;
            r2 = r0.c;
            r4 = r2 + 1;
            r0.c = r4;
            r4 = r18[r11];
            r1[r2] = r4;
            goto L_0x020b;
        L_0x01f1:
            r4 = r4 - r8;
            if (r11 != r4) goto L_0x020b;
        L_0x01f4:
            r1 = r0.j;
            r2 = r0.c;
            r4 = r2 + 1;
            r0.c = r4;
            r4 = r18[r11];
            r1[r2] = r4;
            r2 = r0.c;
            r4 = r2 + 1;
            r0.c = r4;
            r11 = r11 + r9;
            r4 = r18[r11];
            r1[r2] = r4;
        L_0x020b:
            r0.b = r5;
            r0.k = r3;
            return r9;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.b.a(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    public static byte[] a(byte[] bArr, int i) {
        return a(bArr, 0, bArr.length, i);
    }

    public static byte[] a(byte[] bArr, int i, int i2, int i3) {
        int i4;
        a bVar = new b(i3, null);
        i3 = (i2 / 3) * 4;
        int i5 = 2;
        if (!bVar.d) {
            i4 = i2 % 3;
            if (i4 != 0) {
                if (i4 == 1) {
                    i3 += 2;
                } else if (i4 == 2) {
                    i3 += 3;
                }
            }
        } else if (i2 % 3 > 0) {
            i3 += 4;
        }
        if (bVar.e && i2 > 0) {
            i4 = ((i2 - 1) / 57) + 1;
            if (!bVar.f) {
                i5 = 1;
            }
            i3 += i4 * i5;
        }
        bVar.a = new byte[i3];
        bVar.a(bArr, i, i2, true);
        if (!a) {
            if (bVar.b != i3) {
                throw new AssertionError();
            }
        }
        return bVar.a;
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(a(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
