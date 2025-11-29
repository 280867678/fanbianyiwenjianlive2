package com.youdao.sdk.app.other;

import io.fabric.sdk.android.services.common.CommonUtils;
import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.youdao.sdk.app.other.z */
/* loaded from: classes5.dex */
public class C17359z {

    /* renamed from: a */
    private static final AtomicLong f55164a = new AtomicLong(1);

    /* renamed from: a */
    public static String m18617a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(CommonUtils.f55850a);
            byte[] bytes = str.getBytes("UTF-8");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] digest = messageDigest.digest();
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
