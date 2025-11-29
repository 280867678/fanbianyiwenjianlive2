package com.hex.wanshiwu.v2.nidongde.p358kh.util;

import android.util.Base64;
import com.apk.secury.EncryUtils;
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
import okio.ByteString;

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.util.KHApiDecrypt */
/* loaded from: classes2.dex */
public class KHApiDecrypt {

    /* renamed from: a */
    public static String f30146a = "sAXG875KLDdx2Adx";

    /* renamed from: a */
    public static String m13086a() {
        return Base64.encodeToString(EncryUtils.getMediaStatus(ByteString.m2524b("6538616330663831333162306136666330663466663438386661316334373731").mo2433j()), 0);
    }

    /* renamed from: b */
    public static String m13082b(String str) throws Exception {
        return Base64.encodeToString(m13084a(str.getBytes("UTF-8"), f30146a.getBytes("UTF-8")), 2);
    }

    /* renamed from: a */
    public static byte[] m13084a(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, BadPaddingException, InvalidKeyException, NoSuchAlgorithmException, IllegalBlockSizeException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        return m13083a(bArr, bArr2, 1);
    }

    /* renamed from: a */
    public static String m13085a(String str) {
        try {
            return new String(m13083a(Base64.decode(str, 2), f30146a.getBytes("UTF-8"), 2), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m13083a(byte[] bArr, byte[] bArr2, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, UnsupportedEncodingException, InvalidAlgorithmParameterException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec("FW2#AdCVGYHasxs6".getBytes("UTF-8"));
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }
}
