package com.gen.p172mh.webapp_extensions.utils;

import android.util.Base64;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.gen.mh.webapp_extensions.utils.e */
/* loaded from: classes4.dex */
public final class C5452e {

    /* renamed from: a */
    private static final char[] f15880a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static byte[] m52098a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        return m52099a(bArr, bArr2, JceEncryptionConstants.f8529a, str, bArr3, true);
    }

    /* renamed from: a */
    private static byte[] m52099a(byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, boolean z) {
        SecretKey secretKey;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            try {
                if ("DES".equals(str)) {
                    secretKey = SecretKeyFactory.getInstance(str).generateSecret(new DESKeySpec(bArr2));
                } else {
                    secretKey = new SecretKeySpec(bArr2, str);
                }
                Cipher cipher = Cipher.getInstance(str2);
                int i = 1;
                if (!(bArr3 == null || bArr3.length == 0)) {
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
                    if (!z) {
                        i = 2;
                    }
                    cipher.init(i, secretKey, ivParameterSpec);
                    return cipher.doFinal(bArr);
                }
                i = 2;
                cipher.init(i, secretKey);
                return cipher.doFinal(bArr);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public static byte[] m52100a(byte[] bArr) {
        return Base64.encode(bArr, 2);
    }

    /* renamed from: b */
    public static byte[] m52097b(byte[] bArr) {
        return Base64.decode(bArr, 2);
    }
}
