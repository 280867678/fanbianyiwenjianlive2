package com.alipay.p066b.p067a.p068a.p069a.p070a;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.security.MessageDigest;

/* renamed from: com.alipay.b.a.a.a.a.b */
/* loaded from: classes2.dex */
public final class C2690b {
    /* renamed from: a */
    public static String m66992a(String str) {
        try {
            if (C2688a.m67004a(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance(CommonUtils.f55850a);
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                sb.append(String.format("%02x", Byte.valueOf(digest[i])));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
