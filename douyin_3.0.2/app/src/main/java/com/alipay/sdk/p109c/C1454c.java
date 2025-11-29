package com.alipay.sdk.p109c;

import android.text.TextUtils;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.alipay.sdk.c.c */
/* loaded from: classes.dex */
class C1454c {
    C1454c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m28835a(Cipher cipher, String str) {
        SecureRandom secureRandom = new SecureRandom();
        int blockSize = cipher.getBlockSize();
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(secureRandom.nextDouble());
        }
        byte[] bArr = new byte[blockSize * 2];
        byte[] bArr2 = new byte[blockSize];
        secureRandom.nextBytes(bArr2);
        int length = bArr.length;
        for (int i = 1; i < length; i++) {
            bArr[i] = (byte) (str.codePointAt(i % str.length()) & C6359n.f32699c);
            if (i >= blockSize) {
                bArr[i] = (byte) (bArr[0] & bArr[i]);
            }
        }
        System.arraycopy(bArr, blockSize, bArr2, 0, blockSize);
        return bArr2;
    }
}
