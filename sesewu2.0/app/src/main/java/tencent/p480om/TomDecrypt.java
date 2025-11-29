package tencent.p480om;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p444nh.LSJUtil;

/* renamed from: tencent.om.a */
/* loaded from: classes.dex */
public class TomDecrypt {
    /* renamed from: a */
    public static String m5304a(String str, byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            byte[] bArr3 = new byte[32];
            for (int i = 0; i < 32 && i < bArr.length; i++) {
                bArr3[i] = bArr[i];
            }
            bArr = bArr3;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        if (bArr2.length != 16) {
            byte[] bArr4 = new byte[16];
            for (int i2 = 0; i2 < 16 && i2 < bArr2.length; i2++) {
                bArr4[i2] = bArr2[i2];
            }
            bArr2 = bArr4;
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(LSJUtil.m6756d(str)));
    }
}
