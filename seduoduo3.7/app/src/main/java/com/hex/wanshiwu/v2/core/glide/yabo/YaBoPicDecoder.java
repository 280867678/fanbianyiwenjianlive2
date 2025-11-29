package com.hex.wanshiwu.v2.core.glide.yabo;

import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.core.glide.yabo.YaBoPicDecoder */
/* loaded from: classes2.dex */
public class YaBoPicDecoder {

    /* renamed from: a */
    public static String f29175a = "AES/CBC/NoPadding";

    /* renamed from: b */
    public static Cipher f29176b;

    static {
        try {
            f29176b = Cipher.getInstance(f29175a);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (NoSuchPaddingException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static byte[] m14532a(String str, String str2, byte[] bArr) throws Exception {
        byte[] a = m14533a(str);
        byte[] a2 = m14533a(str2);
        SecretKeySpec secretKeySpec = new SecretKeySpec(a, "AES");
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("AES");
        algorithmParameters.init(new IvParameterSpec(a2));
        f29176b.init(2, secretKeySpec, algorithmParameters);
        return f29176b.doFinal(bArr);
    }

    /* renamed from: a */
    public static byte[] m14533a(String str) {
        if (str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        int length = str.length() / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = (byte) ((Integer.parseInt(str.substring(i2, i3), 16) * 16) + Integer.parseInt(str.substring(i3, i2 + 2), 16));
        }
        return bArr;
    }
}
