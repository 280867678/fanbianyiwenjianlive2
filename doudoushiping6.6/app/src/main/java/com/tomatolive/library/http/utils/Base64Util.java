package com.tomatolive.library.http.utils;

import com.fasterxml.jackson.core.C4781d;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.umeng.commonsdk.proguard.C16075n;
import org.eclipse.jetty.http.AbstractC20557o;

/* loaded from: classes3.dex */
public class Base64Util {
    private static final char[] base64EncodeChars = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', C4781d.f14060a};
    private static byte[] base64DecodeChars = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, AbstractC20557o.f63714a, AbstractC20557o.f63719f, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, C16075n.f50005l, C16075n.f50006m, C16075n.f50007n, 17, 18, 19, WatchPreEvent.NO_CHIOCE, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, WatchPreEvent.CHIOCE, 31, AbstractC20557o.f63715b, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    private Base64Util() {
    }

    public static String encode(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            int i3 = bArr[i] & 255;
            if (i2 == length) {
                sb.append(base64EncodeChars[i3 >>> 2]);
                sb.append(base64EncodeChars[(i3 & 3) << 4]);
                sb.append("==");
                break;
            }
            int i4 = i2 + 1;
            int i5 = bArr[i2] & 255;
            if (i4 == length) {
                sb.append(base64EncodeChars[i3 >>> 2]);
                sb.append(base64EncodeChars[((i3 & 3) << 4) | ((i5 & 240) >>> 4)]);
                sb.append(base64EncodeChars[(i5 & 15) << 2]);
                sb.append("=");
                break;
            }
            i = i4 + 1;
            int i6 = bArr[i4] & 255;
            sb.append(base64EncodeChars[i3 >>> 2]);
            sb.append(base64EncodeChars[((i3 & 3) << 4) | ((i5 & 240) >>> 4)]);
            sb.append(base64EncodeChars[((i5 & 15) << 2) | ((i6 & 192) >>> 6)]);
            sb.append(base64EncodeChars[i6 & 63]);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
        if (r1 != (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
        r0.write(r1 | ((r4 & 3) << 6));
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] decode(java.lang.String r7, java.lang.String r8) throws java.lang.Exception {
        /*
            byte[] r7 = r7.getBytes(r8)
            int r8 = r7.length
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>(r8)
            r1 = 0
        Lb:
            if (r1 >= r8) goto L87
        Ld:
            byte[] r2 = com.tomatolive.library.http.utils.Base64Util.base64DecodeChars
            int r3 = r1 + 1
            r1 = r7[r1]
            r1 = r2[r1]
            r2 = -1
            if (r3 >= r8) goto L1d
            if (r1 == r2) goto L1b
            goto L1d
        L1b:
            r1 = r3
            goto Ld
        L1d:
            if (r1 != r2) goto L21
            goto L87
        L21:
            byte[] r4 = com.tomatolive.library.http.utils.Base64Util.base64DecodeChars
            int r5 = r3 + 1
            r3 = r7[r3]
            r3 = r4[r3]
            if (r5 >= r8) goto L30
            if (r3 == r2) goto L2e
            goto L30
        L2e:
            r3 = r5
            goto L21
        L30:
            if (r3 != r2) goto L33
            goto L87
        L33:
            int r1 = r1 << 2
            r4 = r3 & 48
            int r4 = r4 >>> 4
            r1 = r1 | r4
            r0.write(r1)
        L3d:
            int r1 = r5 + 1
            r4 = r7[r5]
            r5 = 61
            if (r4 != r5) goto L4a
            byte[] r7 = r0.toByteArray()
            return r7
        L4a:
            byte[] r6 = com.tomatolive.library.http.utils.Base64Util.base64DecodeChars
            r4 = r6[r4]
            if (r1 >= r8) goto L55
            if (r4 == r2) goto L53
            goto L55
        L53:
            r5 = r1
            goto L3d
        L55:
            if (r4 != r2) goto L58
            goto L87
        L58:
            r3 = r3 & 15
            int r3 = r3 << 4
            r6 = r4 & 60
            int r6 = r6 >>> 2
            r3 = r3 | r6
            r0.write(r3)
        L64:
            int r3 = r1 + 1
            r1 = r7[r1]
            if (r1 != r5) goto L6f
            byte[] r7 = r0.toByteArray()
            return r7
        L6f:
            byte[] r6 = com.tomatolive.library.http.utils.Base64Util.base64DecodeChars
            r1 = r6[r1]
            if (r3 >= r8) goto L7a
            if (r1 == r2) goto L78
            goto L7a
        L78:
            r1 = r3
            goto L64
        L7a:
            if (r1 != r2) goto L7d
            goto L87
        L7d:
            r2 = r4 & 3
            int r2 = r2 << 6
            r1 = r1 | r2
            r0.write(r1)
            r1 = r3
            goto Lb
        L87:
            byte[] r7 = r0.toByteArray()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tomatolive.library.http.utils.Base64Util.decode(java.lang.String, java.lang.String):byte[]");
    }
}
