package com.hex.wanshiwu.v2.core.glide.meimeng;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.core.glide.meimeng.NaNaImgDecoder */
/* loaded from: classes2.dex */
public class NaNaImgDecoder {

    /* renamed from: a */
    public static final IvParameterSpec f29113a = new IvParameterSpec(new byte[]{-32, 30, -34, 99, 49, -45, 122, -4, -57, -66, 5, 89, 125, 101, 77, 34});

    /* renamed from: b */
    public static final SecretKeySpec f29114b = new SecretKeySpec(new byte[]{-78, -13, -124, 40, 102, -7, 88, 61, 30, -50, 97, -60, -32, 85, -62, 85}, "AES");

    /* renamed from: a */
    public static byte[] m14560a(byte[] bArr) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, f29114b, f29113a);
        return cipher.doFinal(bArr);
    }
}
