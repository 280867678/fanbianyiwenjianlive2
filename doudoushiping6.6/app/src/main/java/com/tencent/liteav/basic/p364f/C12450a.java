package com.tencent.liteav.basic.p364f;

import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import javax.crypto.Cipher;

/* renamed from: com.tencent.liteav.basic.f.a */
/* loaded from: classes5.dex */
public final class C12450a {

    /* renamed from: a */
    private static String f42674a = "RSA";

    /* renamed from: a */
    public static byte[] m29991a(byte[] bArr, PrivateKey privateKey) throws Exception {
        byte[] bArr2;
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, privateKey);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (true) {
            int i2 = length - i;
            if (i2 > 0) {
                if (i2 >= cipher.getBlockSize()) {
                    bArr2 = cipher.doFinal(bArr, i, cipher.getBlockSize());
                } else {
                    bArr2 = cipher.doFinal(bArr, i, i2);
                }
                byteArrayOutputStream.write(bArr2);
                i += cipher.getBlockSize();
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* renamed from: a */
    public static PrivateKey m29992a(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        return KeyFactory.getInstance(f42674a).generatePrivate(new PKCS8EncodedKeySpec(bArr));
    }
}
