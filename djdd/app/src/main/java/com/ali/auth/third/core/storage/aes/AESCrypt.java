package com.ali.auth.third.core.storage.aes;

import android.util.Base64;
import android.util.Log;
import com.ali.auth.third.core.util.CommonUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class AESCrypt {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f998a = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static boolean DEBUG_LOG_ENABLED = false;

    private AESCrypt() {
    }

    private static SecretKeySpec a(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest instance = MessageDigest.getInstance(m160("嗓ඐಇￒ喲\u0ded\u0cf0").intern());
        byte[] bytes = str.getBytes(m160("嗕ඌ\u0c80ￒ喸").intern());
        instance.update(bytes, 0, bytes.length);
        byte[] digest = instance.digest();
        a(m160("嗓ඐಇￒ喲\u0ded\u0cf0\uffdf嗫ලಿ\uffdf").intern(), digest);
        return new SecretKeySpec(digest, m160("嗁ඝಕ").intern());
    }

    private static void a(String str, String str2) {
        if (DEBUG_LOG_ENABLED) {
            Log.d(m160("嗁ඝಕﾼ嗲ඡಶﾋ").intern(), str + m160("嗛").intern() + str2.length() + m160("嗝\u0df8ಝ").intern() + str2 + m160("嗝").intern());
        }
    }

    private static void a(String str, byte[] bArr) {
        if (DEBUG_LOG_ENABLED) {
            Log.d(m160("嗁ඝಕﾼ嗲ඡಶﾋ").intern(), str + m160("嗛").intern() + bArr.length + m160("嗝\u0df8ಝ").intern() + CommonUtils.getHashString(bArr) + m160("嗝").intern());
        }
    }

    public static String decrypt(String str, String str2) throws GeneralSecurityException {
        try {
            SecretKeySpec a2 = a(str);
            a(m160("嗢ඹವﾚ営\u0decಃﾑ嗣භಢﾚ嗤ඛಯﾏ嗨ල\u0cb4ﾫ嗥චಲ").intern(), str2);
            byte[] decode = Base64.decode(str2, 2);
            a(m160("嗤ලಥﾐ嗤ලಢﾼ嗩ඨಮﾚ嗲ඌಣﾇ嗴").intern(), decode);
            byte[] decrypt = decrypt(a2, f998a, decode);
            a(m160("嗤ලಥﾍ嗹ඨಲﾚ嗤කಿﾋ嗥ණ").intern(), decrypt);
            String str3 = new String(decrypt, m160("嗕ඌ\u0c80ￒ喸").intern());
            a(m160("嗭ලವﾌ嗡\u0dbfಣ").intern(), str3);
            return str3;
        } catch (UnsupportedEncodingException e2) {
            if (DEBUG_LOG_ENABLED) {
                Log.e(m160("嗁ඝಕﾼ嗲ඡಶﾋ").intern(), m160("嗕බವﾊ嗰ඨ\u0ca9ﾍ嗴ලಢﾺ嗮ර\u0ca9ﾛ嗩බಡﾺ嗸රಣﾏ嗴න\u0ca9ﾑ喠").intern(), e2);
            }
            throw new GeneralSecurityException(e2);
        }
    }

    public static byte[] decrypt(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher instance = Cipher.getInstance(m160("嗁ඝಕ\uffd0嗃කಅ\uffd0嗐ඓಅﾬ喷ඈಧﾛ嗤නನﾘ").intern());
        instance.init(2, secretKeySpec, new IvParameterSpec(bArr));
        byte[] doFinal = instance.doFinal(bArr2);
        a(m160("嗤ලಥﾍ嗹ඨಲﾚ嗤කಿﾋ嗥ණ").intern(), doFinal);
        return doFinal;
    }

    public static String encrypt(String str, String str2) throws GeneralSecurityException {
        try {
            SecretKeySpec a2 = a(str);
            a(m160("嗭ලವﾌ嗡\u0dbfಣ").intern(), str2);
            String encodeToString = Base64.encodeToString(encrypt(a2, f998a, str2.getBytes(m160("嗕ඌ\u0c80ￒ喸").intern())), 2);
            a(m160("嗂ඹವﾚ営\u0dec೨ﾱ嗏ඇ\u0c91ﾭ嗁ඈ").intern(), encodeToString);
            return encodeToString;
        } catch (UnsupportedEncodingException e2) {
            if (DEBUG_LOG_ENABLED) {
                Log.e(m160("嗁ඝಕﾼ嗲ඡಶﾋ").intern(), m160("嗕බವﾊ嗰ඨ\u0ca9ﾍ嗴ලಢﾺ嗮ර\u0ca9ﾛ嗩බಡﾺ嗸රಣﾏ嗴න\u0ca9ﾑ喠").intern(), e2);
            }
            throw new GeneralSecurityException(e2);
        }
    }

    public static byte[] encrypt(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher instance = Cipher.getInstance(m160("嗁ඝಕ\uffd0嗃කಅ\uffd0嗐ඓಅﾬ喷ඈಧﾛ嗤නನﾘ").intern());
        instance.init(1, secretKeySpec, new IvParameterSpec(bArr));
        byte[] doFinal = instance.doFinal(bArr2);
        a(m160("嗣නಶﾗ嗥ඪಒﾚ嗸ඬ").intern(), doFinal);
        return doFinal;
    }

    /* renamed from: ًٌٌٌٌٍٍَُُُِّْٖٟٖٜٜٖٕٓٚٛٝٞٛٞٛٞٚٙٝٝٝٓٔٝٚ٘  reason: not valid java name and contains not printable characters */
    private static String m160(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21888));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3544));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3270));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍَََََُِّّّّْْٟٜٖٟ٘ٞٚٔٗٓٛٓٓٓٛٞ٘ٚٔ٘٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m161(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 884635770;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
