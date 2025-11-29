package com.jg.bh.e;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f5413a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f5414b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: ًٌٌٌٌٌٍٍََُِّْٕٜٕٖٟٖٜٖ٘ٙٔ٘ٞٛٙٙٗٛٚٓٔٔٝٛٙٛ  reason: not valid java name and contains not printable characters */
    private static String m4443(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27382));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37567));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1897));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََُُِّّّْْْٟٖٕٕٛٙٛ٘ٚٝٛ٘ٓٔٙٓٗٚٝ٘ٚٚٞٝ  reason: not valid java name and contains not printable characters */
    private static int m4444(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-650076093);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static final String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length % 3;
        int length2 = bArr.length - length;
        int i2 = 0;
        while (i2 < length2) {
            int i3 = i2 + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16);
            i2 = i4 + 1;
            int i6 = i5 | (bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            sb.append(f5413a[i6 >> 18]);
            sb.append(f5413a[(i6 >> 12) & 63]);
            sb.append(f5413a[(i6 >> 6) & 63]);
            sb.append(f5413a[i6 & 63]);
        }
        if (length == 1) {
            int i7 = bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            sb.append(f5413a[i7 >> 2]);
            sb.append(f5413a[(i7 & 3) << 4]);
            sb.append(m4443("櫋銂").intern());
        } else if (length == 2) {
            int i8 = ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (bArr[i2 + 1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            sb.append(f5413a[i8 >> 10]);
            sb.append(f5413a[(i8 >> 4) & 63]);
            sb.append(f5413a[(i8 & 15) << 2]);
            sb.append(m4443("櫋").intern());
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (r5 == (-1)) goto L_0x0075;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        r4.write(((r6 & 15) << 4) | ((r5 & 60) >>> 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
        r0 = r1 + 1;
        r1 = r2[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (r1 != 61) goto L_0x0062;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
        r1 = com.jg.bh.e.a.f5414b[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
        if (r0 >= r3) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
        if (r1 == (-1)) goto L_0x007a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
        if (r1 == (-1)) goto L_0x0075;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
        r4.write(r1 | ((r5 & 3) << 6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        return r4.toByteArray();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final byte[] a(java.lang.String r9) {
        /*
            r8 = 61
            r7 = -1
            byte[] r2 = r9.getBytes()
            int r3 = r2.length
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>(r3)
            r0 = 0
        L_0x000e:
            if (r0 >= r3) goto L_0x0075
        L_0x0010:
            byte[] r5 = com.jg.bh.e.a.f5414b
            int r1 = r0 + 1
            r0 = r2[r0]
            r5 = r5[r0]
            if (r1 >= r3) goto L_0x001c
            if (r5 == r7) goto L_0x0080
        L_0x001c:
            if (r5 == r7) goto L_0x0075
        L_0x001e:
            byte[] r6 = com.jg.bh.e.a.f5414b
            int r0 = r1 + 1
            r1 = r2[r1]
            r6 = r6[r1]
            if (r0 >= r3) goto L_0x002a
            if (r6 == r7) goto L_0x007e
        L_0x002a:
            if (r6 == r7) goto L_0x0075
            int r1 = r5 << 2
            r5 = r6 & 48
            int r5 = r5 >>> 4
            r1 = r1 | r5
            r4.write(r1)
        L_0x0036:
            int r1 = r0 + 1
            r0 = r2[r0]
            if (r0 != r8) goto L_0x0041
            byte[] r0 = r4.toByteArray()
        L_0x0040:
            return r0
        L_0x0041:
            byte[] r5 = com.jg.bh.e.a.f5414b
            r5 = r5[r0]
            if (r1 >= r3) goto L_0x0049
            if (r5 == r7) goto L_0x007c
        L_0x0049:
            if (r5 == r7) goto L_0x0075
            r0 = r6 & 15
            int r0 = r0 << 4
            r6 = r5 & 60
            int r6 = r6 >>> 2
            r0 = r0 | r6
            r4.write(r0)
        L_0x0057:
            int r0 = r1 + 1
            r1 = r2[r1]
            if (r1 != r8) goto L_0x0062
            byte[] r0 = r4.toByteArray()
            goto L_0x0040
        L_0x0062:
            byte[] r6 = com.jg.bh.e.a.f5414b
            r1 = r6[r1]
            if (r0 >= r3) goto L_0x006a
            if (r1 == r7) goto L_0x007a
        L_0x006a:
            if (r1 == r7) goto L_0x0075
            r5 = r5 & 3
            int r5 = r5 << 6
            r1 = r1 | r5
            r4.write(r1)
            goto L_0x000e
        L_0x0075:
            byte[] r0 = r4.toByteArray()
            goto L_0x0040
        L_0x007a:
            r1 = r0
            goto L_0x0057
        L_0x007c:
            r0 = r1
            goto L_0x0036
        L_0x007e:
            r1 = r0
            goto L_0x001e
        L_0x0080:
            r0 = r1
            goto L_0x0010
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jg.bh.e.a.a(java.lang.String):byte[]");
    }
}
