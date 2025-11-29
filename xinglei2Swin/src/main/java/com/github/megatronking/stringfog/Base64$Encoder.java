package com.github.megatronking.stringfog;

import com.facebook.stetho.dumpapp.Framer;
import com.github.megatronking.stringfog.Base64.Coder;
import org.apache.commons.compress.archivers.tar.TarConstants;

class Base64$Encoder extends Coder {
    private static final byte[] ENCODE = new byte[]{(byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70, (byte) 71, (byte) 72, (byte) 73, (byte) 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 77, (byte) 78, (byte) 79, (byte) 80, (byte) 81, (byte) 82, TarConstants.LF_GNUTYPE_SPARSE, (byte) 84, (byte) 85, (byte) 86, (byte) 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 89, (byte) 90, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 104, (byte) 105, (byte) 106, (byte) 107, (byte) 108, (byte) 109, (byte) 110, (byte) 111, (byte) 112, (byte) 113, (byte) 114, (byte) 115, (byte) 116, (byte) 117, (byte) 118, (byte) 119, (byte) 120, (byte) 121, (byte) 122, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, (byte) 43, (byte) 47};
    private static final byte[] ENCODE_WEBSAFE = new byte[]{(byte) 65, (byte) 66, (byte) 67, (byte) 68, (byte) 69, (byte) 70, (byte) 71, (byte) 72, (byte) 73, (byte) 74, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 77, (byte) 78, (byte) 79, (byte) 80, (byte) 81, (byte) 82, TarConstants.LF_GNUTYPE_SPARSE, (byte) 84, (byte) 85, (byte) 86, (byte) 87, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 89, (byte) 90, (byte) 97, (byte) 98, (byte) 99, (byte) 100, (byte) 101, (byte) 102, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 104, (byte) 105, (byte) 106, (byte) 107, (byte) 108, (byte) 109, (byte) 110, (byte) 111, (byte) 112, (byte) 113, (byte) 114, (byte) 115, (byte) 116, (byte) 117, (byte) 118, (byte) 119, (byte) 120, (byte) 121, (byte) 122, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, Framer.STDIN_FRAME_PREFIX, Framer.STDIN_REQUEST_FRAME_PREFIX};
    static final int LINE_GROUPS = 19;
    private final byte[] alphabet;
    private int count;
    final boolean do_cr;
    final boolean do_newline;
    final boolean do_padding;
    private final byte[] tail;
    int tailLen;

    private Base64$Encoder(int i, byte[] bArr) {
        this.output = bArr;
        boolean z = true;
        this.do_padding = (i & 1) == null ? 1 : null;
        this.do_newline = (i & 2) == null ? 1 : null;
        if ((i & 4) == null) {
            z = false;
        }
        this.do_cr = z;
        this.alphabet = (i & 8) == 0 ? ENCODE : ENCODE_WEBSAFE;
        this.tail = new byte[2];
        this.tailLen = 0;
        this.count = this.do_newline != 0 ? 19 : -1;
    }

    public int maxOutputSize(int i) {
        return ((i * 8) / 5) + 10;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean process(byte[] r18, int r19, int r20, boolean r21) {
        /*
        r17 = this;
        r0 = r17;
        r1 = r0.alphabet;
        r2 = r0.output;
        r3 = r0.count;
        r4 = r20 + r19;
        r5 = r0.tailLen;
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
        r10 = r0.tail;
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
        r0.tailLen = r7;
        r11 = r5;
        r5 = r10;
        goto L_0x0056;
    L_0x0034:
        r5 = r19 + 2;
        if (r5 > r4) goto L_0x0053;
    L_0x0038:
        r5 = r0.tail;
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
        r0.tailLen = r7;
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
        r3 = r0.do_cr;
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
        r3 = r0.do_cr;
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
        if (r21 == 0) goto L_0x01bc;
    L_0x00eb:
        r6 = r0.tailLen;
        r10 = r11 - r6;
        r15 = r4 + -1;
        if (r10 != r15) goto L_0x013a;
    L_0x00f3:
        if (r6 <= 0) goto L_0x00fb;
    L_0x00f5:
        r4 = r0.tail;
        r4 = r4[r7];
        r7 = 1;
        goto L_0x00fd;
    L_0x00fb:
        r4 = r18[r11];
    L_0x00fd:
        r4 = r4 & 255;
        r4 = r4 << r12;
        r6 = r0.tailLen;
        r6 = r6 - r7;
        r0.tailLen = r6;
        r6 = r5 + 1;
        r7 = r4 >> 6;
        r7 = r7 & 63;
        r7 = r1[r7];
        r2[r5] = r7;
        r5 = r6 + 1;
        r4 = r4 & 63;
        r1 = r1[r4];
        r2[r6] = r1;
        r1 = r0.do_padding;
        if (r1 == 0) goto L_0x0125;
    L_0x011b:
        r1 = r5 + 1;
        r4 = 61;
        r2[r5] = r4;
        r5 = r1 + 1;
        r2[r1] = r4;
    L_0x0125:
        r1 = r0.do_newline;
        if (r1 == 0) goto L_0x01e7;
    L_0x0129:
        r1 = r0.do_cr;
        if (r1 == 0) goto L_0x0132;
    L_0x012d:
        r1 = r5 + 1;
        r2[r5] = r13;
        goto L_0x0133;
    L_0x0132:
        r1 = r5;
    L_0x0133:
        r4 = r1 + 1;
        r2[r1] = r14;
    L_0x0137:
        r5 = r4;
        goto L_0x01e7;
    L_0x013a:
        r10 = r11 - r6;
        r4 = r4 - r8;
        if (r10 != r4) goto L_0x01a3;
    L_0x013f:
        if (r6 <= r9) goto L_0x0147;
    L_0x0141:
        r4 = r0.tail;
        r4 = r4[r7];
        r7 = 1;
        goto L_0x014d;
    L_0x0147:
        r4 = r11 + 1;
        r6 = r18[r11];
        r11 = r4;
        r4 = r6;
    L_0x014d:
        r4 = r4 & 255;
        r4 = r4 << r14;
        r6 = r0.tailLen;
        if (r6 <= 0) goto L_0x015c;
    L_0x0154:
        r6 = r0.tail;
        r10 = r7 + 1;
        r6 = r6[r7];
        r7 = r10;
        goto L_0x015e;
    L_0x015c:
        r6 = r18[r11];
    L_0x015e:
        r6 = r6 & 255;
        r6 = r6 << r8;
        r4 = r4 | r6;
        r6 = r0.tailLen;
        r6 = r6 - r7;
        r0.tailLen = r6;
        r6 = r5 + 1;
        r7 = r4 >> 12;
        r7 = r7 & 63;
        r7 = r1[r7];
        r2[r5] = r7;
        r5 = r6 + 1;
        r7 = r4 >> 6;
        r7 = r7 & 63;
        r7 = r1[r7];
        r2[r6] = r7;
        r6 = r5 + 1;
        r4 = r4 & 63;
        r1 = r1[r4];
        r2[r5] = r1;
        r1 = r0.do_padding;
        if (r1 == 0) goto L_0x018e;
    L_0x0187:
        r1 = r6 + 1;
        r4 = 61;
        r2[r6] = r4;
        goto L_0x018f;
    L_0x018e:
        r1 = r6;
    L_0x018f:
        r4 = r0.do_newline;
        if (r4 == 0) goto L_0x01a1;
    L_0x0193:
        r4 = r0.do_cr;
        if (r4 == 0) goto L_0x019c;
    L_0x0197:
        r4 = r1 + 1;
        r2[r1] = r13;
        r1 = r4;
    L_0x019c:
        r4 = r1 + 1;
        r2[r1] = r14;
        goto L_0x0137;
    L_0x01a1:
        r5 = r1;
        goto L_0x01e7;
    L_0x01a3:
        r1 = r0.do_newline;
        if (r1 == 0) goto L_0x01e7;
    L_0x01a7:
        if (r5 <= 0) goto L_0x01e7;
    L_0x01a9:
        r1 = 19;
        if (r3 == r1) goto L_0x01e7;
    L_0x01ad:
        r1 = r0.do_cr;
        if (r1 == 0) goto L_0x01b6;
    L_0x01b1:
        r1 = r5 + 1;
        r2[r5] = r13;
        goto L_0x01b7;
    L_0x01b6:
        r1 = r5;
    L_0x01b7:
        r5 = r1 + 1;
        r2[r1] = r14;
        goto L_0x01e7;
    L_0x01bc:
        r1 = r4 + -1;
        if (r11 != r1) goto L_0x01cd;
    L_0x01c0:
        r1 = r0.tail;
        r2 = r0.tailLen;
        r4 = r2 + 1;
        r0.tailLen = r4;
        r4 = r18[r11];
        r1[r2] = r4;
        goto L_0x01e7;
    L_0x01cd:
        r4 = r4 - r8;
        if (r11 != r4) goto L_0x01e7;
    L_0x01d0:
        r1 = r0.tail;
        r2 = r0.tailLen;
        r4 = r2 + 1;
        r0.tailLen = r4;
        r4 = r18[r11];
        r1[r2] = r4;
        r2 = r0.tailLen;
        r4 = r2 + 1;
        r0.tailLen = r4;
        r11 = r11 + r9;
        r4 = r18[r11];
        r1[r2] = r4;
    L_0x01e7:
        r0.op = r5;
        r0.count = r3;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.megatronking.stringfog.Base64$Encoder.process(byte[], int, int, boolean):boolean");
    }
}
