package com.google.gson.internal;

/* renamed from: com.google.gson.internal.f */
/* loaded from: classes.dex */
public final class JavaVersion {

    /* renamed from: a */
    private static final int f23546a = m13567c();

    /* renamed from: c */
    private static int m13567c() {
        return m13570a(System.getProperty("java.version"));
    }

    /* renamed from: a */
    static int m13570a(String str) {
        int b = m13568b(str);
        if (b == -1) {
            b = m13566c(str);
        }
        if (b == -1) {
            return 6;
        }
        return b;
    }

    /* renamed from: b */
    private static int m13568b(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            return (parseInt != 1 || split.length <= 1) ? parseInt : Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    private static int m13566c(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (!Character.isDigit(charAt)) {
                    break;
                }
                sb.append(charAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static int m13571a() {
        return f23546a;
    }

    /* renamed from: b */
    public static boolean m13569b() {
        return f23546a >= 9;
    }

    private JavaVersion() {
    }
}
