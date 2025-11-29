package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: com.xiaomi.push.gi */
/* loaded from: classes3.dex */
public class C16993gi {

    /* renamed from: a */
    private static final byte[] f53500a = {100, 23, 84, 114, 72, 0, 4, 97, 73, 97, 2, 52, 84, 102, 18, AbstractC20557o.f63715b};

    /* renamed from: a */
    private static Cipher m20405a(byte[] bArr, int i) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, JceEncryptionConstants.f8529a);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f53500a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(i, secretKeySpec, ivParameterSpec);
        return cipher;
    }

    /* renamed from: a */
    public static byte[] m20404a(byte[] bArr, byte[] bArr2) {
        return m20405a(bArr, 2).doFinal(bArr2);
    }

    /* renamed from: b */
    public static byte[] m20403b(byte[] bArr, byte[] bArr2) {
        return m20405a(bArr, 1).doFinal(bArr2);
    }
}
