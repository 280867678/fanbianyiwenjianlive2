package com.ali.auth.third.core.storage.aes;

import com.ali.auth.third.core.util.CommonUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class MD5 {
    public static String getMD5(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(m162("彚铡ꊿ").intern());
            instance.update(str.getBytes());
            return CommonUtils.getHashString(instance.digest());
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String getSHA256(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(m162("彄铭ꋋￒ弥钐ꊼ").intern());
            instance.update(str.getBytes());
            return CommonUtils.getHashString(instance.digest());
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ًٌٍٍَََََُُُِِِِّْْْْٜٜٜٕٟٝٓٔٞٞٙٔ٘ٙٔٝٔٛٓ  reason: not valid java name and contains not printable characters */
    private static String m162(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24343));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38053));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41610));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌََََُُِِِِِّّْْٜٕٜٜٕٖٕٓٛٗٗٛٙٝٗٛ٘ٔٔٚ٘  reason: not valid java name and contains not printable characters */
    private static int m163(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2034553666;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
