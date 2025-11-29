package com.heytap.mcssdk.o;

import android.util.Base64;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* loaded from: classes.dex */
public abstract class b {
    public static String a(String str, String str2) {
        Cipher instance = Cipher.getInstance(m4394("Kɋ\uf049").intern());
        instance.init(2, a(str2));
        return new String(instance.doFinal(Base64.decode(str, 0)), Charset.defaultCharset()).trim();
    }

    private static Key a(String str) {
        return SecretKeyFactory.getInstance(m4394("Kɋ\uf049").intern()).generateSecret(new DESKeySpec(Base64.decode(str, 0)));
    }

    public static String b(String str, String str2) {
        SecureRandom secureRandom = new SecureRandom();
        Cipher instance = Cipher.getInstance(m4394("Kɋ\uf049").intern());
        instance.init(1, a(str2), secureRandom);
        return new String(Base64.encode(instance.doFinal(str.getBytes(m4394("℻ɚ\uf05cￒ⅖").intern())), 0), Charset.defaultCharset()).trim();
    }

    /* renamed from: ًًٌٍٍَُُُُِِّْْْْٕٕٜٖٟٖٖٛ٘ٝٞٚ٘ٓٛٞٚٛٚٗٛٛٝ  reason: not valid java name and contains not printable characters */
    private static int m4393(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1361796448;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍُُُُُُِِّّْٜٜٕٟٟٟٕٜٟٖٛٓٞ٘ٗٗٛٚٝٔٛٞٔ  reason: not valid java name and contains not printable characters */
    private static String m4394(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8558));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 526));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61466));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
