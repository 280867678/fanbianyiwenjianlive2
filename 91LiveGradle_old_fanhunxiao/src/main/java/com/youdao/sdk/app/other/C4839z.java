package com.youdao.sdk.app.other;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.youdao.sdk.app.other.z */
public class C4839z {
    static {
        new AtomicLong(1);
    }

    /* renamed from: a */
    public static String m3206a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
            instance.update(bytes, 0, bytes.length);
            byte[] digest = instance.digest();
            int length = digest.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02X", Byte.valueOf(digest[i])));
            }
            return sb.toString().toLowerCase();
        } catch (Exception unused) {
            return "";
        }
    }
}
