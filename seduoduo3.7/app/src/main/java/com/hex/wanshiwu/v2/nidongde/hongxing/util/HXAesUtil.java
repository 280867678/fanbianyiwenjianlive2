package com.hex.wanshiwu.v2.nidongde.hongxing.util;

import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.util.HXAesUtil */
/* loaded from: classes2.dex */
public class HXAesUtil {
    /* renamed from: a */
    public static String m13301a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        byte[] bytes = "1dF%Uj$OQ7j8p6H6".getBytes();
        byte[] a = HXBase64Decoder.m13300a(str);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bytes));
        return new String(cipher.doFinal(a), StandardCharsets.UTF_8);
    }
}
