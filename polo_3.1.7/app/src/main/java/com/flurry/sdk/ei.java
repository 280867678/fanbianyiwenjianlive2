package com.flurry.sdk;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public final class ei {

    /* loaded from: classes.dex */
    public static class a {
        public static MessageDigest a(String str) {
            try {
                return MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final SecureRandom f1973a = new SecureRandom();

        /* renamed from: b  reason: collision with root package name */
        public static final char[] f1974b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".toCharArray();

        public static String a() {
            char[] cArr = new char[32];
            for (int i2 = 0; i2 < 32; i2++) {
                char[] cArr2 = f1974b;
                cArr[i2] = cArr2[f1973a.nextInt(cArr2.length)];
            }
            return new String(cArr);
        }
    }
}
