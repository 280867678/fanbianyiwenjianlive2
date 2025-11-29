package com.bobo.aes;

import android.content.Context;
import android.util.Base64;
import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class JniUtils {
    private static volatile JniUtils singleton;

    public native String decryptString(Context context, String str);

    public native String encryptString(Context context, String str);

    public native byte[] jnidecrypt(Context context, String str, boolean z);

    public native String jniencrypt(Context context, byte[] bArr, boolean z);

    public native byte[] xOr(Context context, byte[] bArr);

    static {
        System.loadLibrary("boboAes");
    }

    private JniUtils() {
    }

    public static JniUtils getInstance() {
        if (singleton == null) {
            synchronized (JniUtils.class) {
                if (singleton == null) {
                    singleton = new JniUtils();
                }
            }
        }
        return singleton;
    }

    public static String decrypt(String str, String str2, String str3) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM);
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            instance.init(2, secretKeySpec, ivParameterSpec);
            return new String(instance.doFinal(Base64.decode(str3, 2)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
