package com.flurry.sdk;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* renamed from: com.flurry.sdk.ei */
/* loaded from: classes.dex */
public final class C1218ei {

    /* renamed from: com.flurry.sdk.ei$a */
    /* loaded from: classes.dex */
    public static class C1219a {
        /* renamed from: a */
        public static MessageDigest m19485a(String str) {
            try {
                return MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
                return null;
            }
        }
    }

    /* renamed from: com.flurry.sdk.ei$b */
    /* loaded from: classes.dex */
    public static class C1220b {

        /* renamed from: a */
        public static final SecureRandom f2775a = new SecureRandom();

        /* renamed from: b */
        public static final char[] f2776b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".toCharArray();

        /* renamed from: a */
        public static String m19484a() {
            char[] cArr = new char[32];
            for (int i = 0; i < 32; i++) {
                char[] cArr2 = f2776b;
                cArr[i] = cArr2[f2775a.nextInt(cArr2.length)];
            }
            return new String(cArr);
        }
    }
}
