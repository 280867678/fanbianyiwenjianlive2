package com.hex.wanshiwu.v2.util;

import java.util.Random;

/* renamed from: com.hex.wanshiwu.v2.util.RandomStringGenerator */
/* loaded from: classes2.dex */
public class RandomStringGenerator {
    /* renamed from: a */
    public static String m8916a(int i) {
        return m8915a(i, "0123456789qwertyuiopasdfghjklzxcvbnm");
    }

    /* renamed from: b */
    public static int m8913b(int i) {
        if (i < 1) {
            i = 10;
        }
        return new Random().nextInt(i);
    }

    /* renamed from: c */
    public static String m8912c() {
        return m8915a(32, "0123456789abcdef");
    }

    /* renamed from: a */
    public static String m8917a() {
        return m8915a(10, "123456789");
    }

    /* renamed from: c */
    public static String m8911c(int i) {
        return m8915a(i, "123456789");
    }

    /* renamed from: a */
    public static String m8915a(int i, String str) {
        if (i < 1) {
            i = 10;
        }
        Random random = new Random();
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m8914b() {
        return m8915a(6, "123456789");
    }
}
