package com.alipay.security.mobile.module.a.a;

import com.facebook.stetho.dumpapp.Framer;
import com.seven.movie.common.utils.IOUtils;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.eclipse.jetty.http.HttpTokens;

public final class a {
    private static char[] a = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'M', 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', 'Y', Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', IOUtils.DIR_SEPARATOR_UNIX};
    private static byte[] b = new byte[]{(byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) 62, (byte) -1, (byte) -1, (byte) -1, Utf8.REPLACEMENT_BYTE, TarConstants.LF_BLK, TarConstants.LF_DIR, TarConstants.LF_FIFO, TarConstants.LF_CONTIG, (byte) 56, (byte) 57, HttpTokens.COLON, HttpTokens.SEMI_COLON, (byte) 60, (byte) 61, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) 0, (byte) 1, (byte) 2, (byte) 3, (byte) 4, (byte) 5, (byte) 6, (byte) 7, (byte) 8, (byte) 9, (byte) 10, (byte) 11, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 15, Tnaf.POW_2_WIDTH, (byte) 17, (byte) 18, (byte) 19, (byte) 20, (byte) 21, (byte) 22, (byte) 23, (byte) 24, (byte) 25, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) 26, (byte) 27, (byte) 28, (byte) 29, (byte) 30, (byte) 31, HttpTokens.SPACE, Framer.ENTER_FRAME_PREFIX, (byte) 34, (byte) 35, (byte) 36, (byte) 37, (byte) 38, (byte) 39, (byte) 40, (byte) 41, (byte) 42, (byte) 43, (byte) 44, Framer.STDIN_FRAME_PREFIX, (byte) 46, (byte) 47, TarConstants.LF_NORMAL, (byte) 49, (byte) 50, TarConstants.LF_CHR, (byte) -1, (byte) -1, (byte) -1, (byte) -1, (byte) -1};

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] a(java.lang.String r9) {
        /*
        r0 = new java.lang.StringBuffer;
        r0.<init>();
        r1 = "US-ASCII";
        r9 = r9.getBytes(r1);
        r1 = r9.length;
        r2 = 0;
    L_0x000d:
        r3 = "iso8859-1";
        if (r2 >= r1) goto L_0x0047;
    L_0x0011:
        r4 = b;
        r5 = r2 + 1;
        r2 = r9[r2];
        r2 = r4[r2];
        r4 = -1;
        if (r5 >= r1) goto L_0x0021;
    L_0x001c:
        if (r2 == r4) goto L_0x001f;
    L_0x001e:
        goto L_0x0021;
    L_0x001f:
        r2 = r5;
        goto L_0x0011;
    L_0x0021:
        if (r2 == r4) goto L_0x0047;
    L_0x0023:
        r6 = b;
        r7 = r5 + 1;
        r5 = r9[r5];
        r5 = r6[r5];
        if (r7 >= r1) goto L_0x0032;
    L_0x002d:
        if (r5 == r4) goto L_0x0030;
    L_0x002f:
        goto L_0x0032;
    L_0x0030:
        r5 = r7;
        goto L_0x0023;
    L_0x0032:
        if (r5 == r4) goto L_0x0047;
    L_0x0034:
        r2 = r2 << 2;
        r6 = r5 & 48;
        r6 = r6 >>> 4;
        r2 = r2 | r6;
        r2 = (char) r2;
        r0.append(r2);
    L_0x003f:
        r2 = r7 + 1;
        r6 = r9[r7];
        r7 = 61;
        if (r6 != r7) goto L_0x0050;
    L_0x0047:
        r9 = r0.toString();
        r9 = r9.getBytes(r3);
        return r9;
    L_0x0050:
        r8 = b;
        r6 = r8[r6];
        if (r2 >= r1) goto L_0x005b;
    L_0x0056:
        if (r6 == r4) goto L_0x0059;
    L_0x0058:
        goto L_0x005b;
    L_0x0059:
        r7 = r2;
        goto L_0x003f;
    L_0x005b:
        if (r6 == r4) goto L_0x0047;
    L_0x005d:
        r5 = r5 & 15;
        r5 = r5 << 4;
        r8 = r6 & 60;
        r8 = r8 >>> 2;
        r5 = r5 | r8;
        r5 = (char) r5;
        r0.append(r5);
    L_0x006a:
        r5 = r2 + 1;
        r2 = r9[r2];
        if (r2 != r7) goto L_0x0071;
    L_0x0070:
        goto L_0x0047;
    L_0x0071:
        r8 = b;
        r2 = r8[r2];
        if (r5 >= r1) goto L_0x007c;
    L_0x0077:
        if (r2 == r4) goto L_0x007a;
    L_0x0079:
        goto L_0x007c;
    L_0x007a:
        r2 = r5;
        goto L_0x006a;
    L_0x007c:
        if (r2 == r4) goto L_0x0047;
    L_0x007e:
        r3 = r6 & 3;
        r3 = r3 << 6;
        r2 = r2 | r3;
        r2 = (char) r2;
        r0.append(r2);
        r2 = r5;
        goto L_0x000d;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.a.a.a.a(java.lang.String):byte[]");
    }
}
