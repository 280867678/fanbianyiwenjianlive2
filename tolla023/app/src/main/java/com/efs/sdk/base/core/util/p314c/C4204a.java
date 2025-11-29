package com.efs.sdk.base.core.util.p314c;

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
public final class C4204a {

    /* renamed from: a */
    private static final IvParameterSpec f15484a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* renamed from: a */
    private static SecretKeySpec m13433a(String str) {
        return new SecretKeySpec(str.getBytes(), "AES");
    }

    /* renamed from: a */
    public static byte[] m13432a(String str, String str2) {
        try {
            return m13430b(str.getBytes("UTF-8"), str2);
        } catch (UnsupportedEncodingException e) {
            Log.m13485e("efs.base", "getBytes error", e);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m13431a(byte[] bArr, String str) {
        try {
            SecretKeySpec m13433a = m13433a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, m13433a, f15484a);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            Log.m13485e("efs.base", "aes decrypt error", e);
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m13430b(byte[] bArr, String str) {
        try {
            SecretKeySpec m13433a = m13433a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, m13433a, f15484a);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            Log.m13485e("efs.base", "aes encrypt error", e);
            return null;
        }
    }
}
