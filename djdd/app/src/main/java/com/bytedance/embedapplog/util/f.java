package com.bytedance.embedapplog.util;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class f {
    public static String a(String str) {
        return a(str, m707("ꚲ켡ݮￒꛓ콜ܙ").intern());
    }

    /* renamed from: ًًًٌٍٍََِِِِّٕٕٟٟٖٟٟٜٕٗ٘ٝ٘٘ٝٞٛٛٗٚٚٓٛٞٙٓٙ  reason: not valid java name and contains not printable characters */
    private static String m707(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42721));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53097));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1839));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٌَُِِّّّْْٟٟٜٜٜٜٖٝٝٛ٘ٛٙٙٗٚٚٓٝٛٗٝ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m708(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1909235099);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static String a(String str, String str2) {
        byte[] bytes = str.getBytes();
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = m707("ꚲ켡ݮￒꛓ콜ܙ").intern();
            }
            MessageDigest instance = MessageDigest.getInstance(str2);
            instance.update(bytes);
            return a(instance.digest());
        } catch (NoSuchAlgorithmException | Exception unused) {
            return null;
        }
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArr) {
                sb.append(String.format(m707("ꛄ콙ܝﾇ").intern(), Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
