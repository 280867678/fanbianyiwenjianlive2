package com.alipay.sdk.encrypt;

import android.text.TextUtils;
import java.security.SecureRandom;
import javax.crypto.Cipher;

class d {
    d() {
    }

    static byte[] a(Cipher cipher, String str) {
        SecureRandom secureRandom = new SecureRandom();
        cipher = cipher.getBlockSize();
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(secureRandom.nextDouble());
        }
        Object obj = new byte[(cipher * 2)];
        Object obj2 = new byte[cipher];
        secureRandom.nextBytes(obj2);
        int length = obj.length;
        for (int i = 1; i < length; i++) {
            obj[i] = (byte) (str.codePointAt(i % str.length()) & 127);
            if (i >= cipher) {
                obj[i] = (byte) (obj[0] & obj[i]);
            }
        }
        System.arraycopy(obj, cipher, obj2, 0, cipher);
        return obj2;
    }
}
