package com.one.cucumber.utils;

import java.util.Random;

/* renamed from: com.one.cucumber.utils.ap */
/* loaded from: classes3.dex */
public class C10635ap {

    /* renamed from: a */
    private static Random f36146a;

    /* renamed from: a */
    public static String m36545a(int i) {
        if (f36146a == null) {
            f36146a = new Random();
        }
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            str = str + String.valueOf(f36146a.nextInt(10));
        }
        return str;
    }
}
