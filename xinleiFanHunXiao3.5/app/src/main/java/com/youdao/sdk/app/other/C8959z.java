package com.youdao.sdk.app.other;

import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.youdao.sdk.app.other.z */
/* loaded from: classes10.dex */
public class C8959z {

    /* renamed from: a */
    private static final AtomicLong f4220a = new AtomicLong(1);

    /* renamed from: a */
    public static String m165a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            byte[] bytes = str.getBytes("UTF-8");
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
