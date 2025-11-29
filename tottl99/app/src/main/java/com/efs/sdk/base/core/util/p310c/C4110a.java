package com.efs.sdk.base.core.util.p310c;

import com.efs.sdk.base.core.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.efs.sdk.base.core.util.c.a */
/* loaded from: classes.dex */
public final class C4110a {

    /* renamed from: a */
    private static final IvParameterSpec f15300a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: a */
    private static SecretKeySpec m17914a(String str) {
        return new SecretKeySpec(str.getBytes(), "AES");
    }

    /* renamed from: a */
    public static byte[] m17915a(String str, String str2) {
        try {
            return m17917b(str.getBytes("UTF-8"), str2);
        } catch (UnsupportedEncodingException e) {
            Log.m17861e("efs.base", "getBytes error", e);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m17916a(byte[] bArr, String str) {
        try {
            SecretKeySpec m17914a = m17914a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, m17914a, f15300a);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            Log.m17861e("efs.base", "aes decrypt error", e);
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m17917b(byte[] bArr, String str) {
        try {
            SecretKeySpec m17914a = m17914a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, m17914a, f15300a);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            Log.m17861e("efs.base", "aes encrypt error", e);
            return null;
        }
    }
}
