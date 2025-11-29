package com.xiaomi.push;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.xiaomi.push.h */
/* loaded from: classes2.dex */
public class C6537h {

    /* renamed from: a */
    private static final byte[] f24830a = {100, 23, 84, 114, 72, 0, 4, 97, 73, 97, 2, 52, 84, 102, 18, 32};

    /* renamed from: a */
    private static Cipher m1668a(byte[] bArr, int i) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f24830a);
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        instance.init(i, secretKeySpec, ivParameterSpec);
        return instance;
    }

    /* renamed from: a */
    public static byte[] m1667a(byte[] bArr, byte[] bArr2) {
        return m1668a(bArr, 2).doFinal(bArr2);
    }

    /* renamed from: b */
    public static byte[] m1666b(byte[] bArr, byte[] bArr2) {
        return m1668a(bArr, 1).doFinal(bArr2);
    }
}
