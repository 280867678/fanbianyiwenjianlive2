package com.one.tomato.utils;

import java.util.Random;

/* compiled from: RandomUtil.java */
/* loaded from: classes2.dex */
public class w {
    private static Random a;

    public static String a(int i) {
        if (a == null) {
            a = new Random();
        }
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + String.valueOf(a.nextInt(10));
        }
        return str;
    }
}
