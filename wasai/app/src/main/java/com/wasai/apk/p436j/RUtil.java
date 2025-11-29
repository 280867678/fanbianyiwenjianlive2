package com.wasai.apk.p436j;

import android.util.Base64;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.wasai.apk.j.o */
/* loaded from: classes2.dex */
public class RUtil {
    /* renamed from: b */
    private static RSAPublicKey m3835b(String str) throws NoSuchAlgorithmException, InvalidKeySpecException {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m3837a(String str) {
        try {
            Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            RSAPublicKey b = m3835b("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAhfdkpv3x8dUPXLTOxumNvt7TEAbiobxLhDet6J9Zwi7GBc/yjUnVtYHCkoIK/UdrOtJtaTTMVmn+30Txllp15xV74GXPLMTwhLdCSDlWpqDaUYBm5fdfDuzprrXNmtsst5r6Ao7T4eKx6+m4RXaahONxa5CrDRmitWHbUoS/mSmijWNDsh4RugkwSjwKzXUls1nQcYsLw95DrQcZ2OZFeQh0ATJ5lqFKn2IWaYOvdMwFN9GtDo/bBgVgt/cj8E3UUb3L592qftnTjHK8i1sdDcYAEoN/tHZZC3UpJ7NEEy1AR2Vfy9CrvweLZukSiDPNk6xqazPOKj0kEktUgvqGTwIDAQAB");
            instance.init(1, b);
            return Base64.encodeToString(m3836a(instance, 1, str.getBytes("UTF-8"), b.getModulus().bitLength()), 2);
        } catch (Exception e) {
            e.printStackTrace();
            C6047k.m3851a("加密字符串[" + str + "]时遇到异常");
            return "";
        }
    }

    /* renamed from: a */
    private static byte[] m3836a(Cipher cipher, int i, byte[] bArr, int i2) {
        int i3;
        byte[] bArr2;
        if (i == 2) {
            i3 = i2 / 8;
        } else {
            i3 = (i2 / 8) - 11;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i4 = 0;
        int i5 = 0;
        while (bArr.length > i4) {
            try {
                if (bArr.length - i4 > i3) {
                    bArr2 = cipher.doFinal(bArr, i4, i3);
                } else {
                    bArr2 = cipher.doFinal(bArr, i4, bArr.length - i4);
                }
                byteArrayOutputStream.write(bArr2, 0, bArr2.length);
                i5++;
                i4 = i5 * i3;
            } catch (Exception e) {
                e.printStackTrace();
                C6047k.m3851a("加解密阀值为[" + i3 + "]的数据时发生异常");
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        IOUtils.closeQuietly(byteArrayOutputStream);
        return byteArray;
    }
}
