package com.ali.auth.third.core.util;

import com.pgl.sys.ces.out.ISdkLite;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: classes.dex */
public class Rsa {
    public static final String SIGN_ALGORITHMS = "SHA1WithRSA";

    private static PublicKey a(String str, String str2) throws NoSuchAlgorithmException, Exception {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(Base64.decode(str2)));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0079: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0079 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String encrypt(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            java.lang.String r1 = "⒫狠북"
            java.lang.String r1 = m228(r1)     // Catch: all -> 0x0065, Exception -> 0x0067
            java.lang.String r1 = r1.intern()     // Catch: all -> 0x0065, Exception -> 0x0067
            java.security.PublicKey r6 = a(r1, r6)     // Catch: all -> 0x0065, Exception -> 0x0067
            java.lang.String r1 = "⒫狠북\uffd0Ⓖ狰붂\uffd0⒩狸붃ﾬⓈ狣붡ﾛ⒝狚붮ﾘ"
            java.lang.String r1 = m228(r1)     // Catch: all -> 0x0065, Exception -> 0x0067
            java.lang.String r1 = r1.intern()     // Catch: all -> 0x0065, Exception -> 0x0067
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)     // Catch: all -> 0x0065, Exception -> 0x0067
            r2 = 1
            r1.init(r2, r6)     // Catch: all -> 0x0065, Exception -> 0x0067
            java.lang.String r6 = "⒬狧붆ￒⓁ"
            java.lang.String r6 = m228(r6)     // Catch: all -> 0x0065, Exception -> 0x0067
            java.lang.String r6 = r6.intern()     // Catch: all -> 0x0065, Exception -> 0x0067
            byte[] r5 = r5.getBytes(r6)     // Catch: all -> 0x0065, Exception -> 0x0067
            int r6 = r1.getBlockSize()     // Catch: all -> 0x0065, Exception -> 0x0067
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0065, Exception -> 0x0067
            r2.<init>()     // Catch: all -> 0x0065, Exception -> 0x0067
            r3 = 0
        L_0x0039:
            int r4 = r5.length     // Catch: Exception -> 0x0063, all -> 0x0078
            if (r3 >= r4) goto L_0x004d
            int r4 = r5.length     // Catch: Exception -> 0x0063, all -> 0x0078
            int r4 = r4 - r3
            if (r4 >= r6) goto L_0x0043
            int r4 = r5.length     // Catch: Exception -> 0x0063, all -> 0x0078
            int r4 = r4 - r3
            goto L_0x0044
        L_0x0043:
            r4 = r6
        L_0x0044:
            byte[] r4 = r1.doFinal(r5, r3, r4)     // Catch: Exception -> 0x0063, all -> 0x0078
            r2.write(r4)     // Catch: Exception -> 0x0063, all -> 0x0078
            int r3 = r3 + r6
            goto L_0x0039
        L_0x004d:
            java.lang.String r5 = new java.lang.String     // Catch: Exception -> 0x0063, all -> 0x0078
            byte[] r6 = r2.toByteArray()     // Catch: Exception -> 0x0063, all -> 0x0078
            java.lang.String r6 = com.ali.auth.third.core.util.Base64.encode(r6)     // Catch: Exception -> 0x0063, all -> 0x0078
            r5.<init>(r6)     // Catch: Exception -> 0x0063, all -> 0x0078
            r2.close()     // Catch: IOException -> 0x005e
            goto L_0x0077
        L_0x005e:
            r6 = move-exception
            r6.printStackTrace()
            goto L_0x0077
        L_0x0063:
            r5 = move-exception
            goto L_0x0069
        L_0x0065:
            r5 = move-exception
            goto L_0x007a
        L_0x0067:
            r5 = move-exception
            r2 = r0
        L_0x0069:
            r5.printStackTrace()     // Catch: all -> 0x0078
            if (r2 == 0) goto L_0x0076
            r2.close()     // Catch: IOException -> 0x0072
            goto L_0x0076
        L_0x0072:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0076:
            r5 = r0
        L_0x0077:
            return r5
        L_0x0078:
            r5 = move-exception
            r0 = r2
        L_0x007a:
            if (r0 == 0) goto L_0x0084
            r0.close()     // Catch: IOException -> 0x0080
            goto L_0x0084
        L_0x0080:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0084:
            goto L_0x0086
        L_0x0085:
            throw r5
        L_0x0086:
            goto L_0x0085
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.util.Rsa.encrypt(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: ًًًٌٌٍٍٍُُِِّٕٖٟٕٟٟٟٜ٘ٞٞٓٗٔٙٛٛٓٗٝٔٔٛٗٞٔٞ  reason: not valid java name and contains not printable characters */
    private static String m228(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9465));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29363));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48576));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍَُِِّْْٜٕٟٕٟٟٟٕٝٞ٘٘ٛٗٓٙٝ٘ٔٓٛٞٗٝٚٙ  reason: not valid java name and contains not printable characters */
    private static int m229(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2014598202;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
