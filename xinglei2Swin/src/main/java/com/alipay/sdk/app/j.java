package com.alipay.sdk.app;

import com.alipay.sdk.util.i;

public class j {
    private static boolean a;
    private static String b;

    public static void a(String str) {
        b = str;
    }

    public static String a() {
        return b;
    }

    public static boolean b() {
        return a;
    }

    public static void a(boolean z) {
        a = z;
    }

    public static String c() {
        k b = k.b(k.CANCELED.a());
        return a(b.a(), b.b(), "");
    }

    public static String d() {
        k b = k.b(k.DOUBLE_REQUEST.a());
        return a(b.a(), b.b(), "");
    }

    public static String e() {
        k b = k.b(k.PARAMS_ERROR.a());
        return a(b.a(), b.b(), "");
    }

    public static String a(int i, String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("resultStatus={");
        stringBuilder.append(i);
        stringBuilder.append("};memo={");
        stringBuilder.append(str);
        stringBuilder.append("};result={");
        stringBuilder.append(str2);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }
}
