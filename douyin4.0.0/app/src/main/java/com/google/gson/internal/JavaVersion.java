package com.google.gson.internal;

/* renamed from: com.google.gson.internal.f */
/* loaded from: classes2.dex */
public final class JavaVersion {

    /* renamed from: a */
    private static final int f25572a = m16152c();

    /* renamed from: c */
    private static int m16152c() {
        return m16155a(System.getProperty("java.version"));
    }

    /* renamed from: a */
    static int m16155a(String str) {
        int b = m16153b(str);
        if (b == -1) {
            b = m16151c(str);
        }
        if (b == -1) {
            return 6;
        }
        return b;
    }

    /* renamed from: b */
    private static int m16153b(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            return (parseInt != 1 || split.length <= 1) ? parseInt : Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    private static int m16151c(String str) {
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
    public static int m16156a() {
        return f25572a;
    }

    /* renamed from: b */
    public static boolean m16154b() {
        return f25572a >= 9;
    }

    private JavaVersion() {
    }
}
