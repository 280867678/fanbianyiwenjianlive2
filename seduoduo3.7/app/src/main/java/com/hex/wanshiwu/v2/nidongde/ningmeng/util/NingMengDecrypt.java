package com.hex.wanshiwu.v2.nidongde.ningmeng.util;

import android.util.Base64;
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

/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.util.NingMengDecrypt */
/* loaded from: classes2.dex */
public class NingMengDecrypt {
    /* renamed from: a */
    public static String m11716a(String str) {
        byte[] bArr = new byte[0];
        try {
            return NMUtil.m11717a(new String(m11715a(Base64.decode(str, 0), "F3Fsdf1CMU5ysX8A".getBytes("UTF-8")), "UTF-8"));
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m11715a(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException {
        return m11714a(bArr, bArr2, 2);
    }

    /* renamed from: a */
    public static byte[] m11714a(byte[] bArr, byte[] bArr2, int i) throws UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec("A-16-Byte-String".getBytes("UTF-8"));
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }
}
