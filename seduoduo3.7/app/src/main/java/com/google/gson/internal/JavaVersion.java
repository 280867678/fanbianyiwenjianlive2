package com.google.gson.internal;

/* loaded from: classes2.dex */
public final class JavaVersion {

    /* renamed from: a */
    public static final int f27710a = m15352a();

    /* renamed from: a */
    public static int m15352a() {
        return m15349b(System.getProperty("java.version"));
    }

    /* renamed from: b */
    public static int m15349b(String str) {
        int c = m15347c(str);
        if (c == -1) {
            c = m15351a(str);
        }
        if (c == -1) {
            return 6;
        }
        return c;
    }

    /* renamed from: c */
    public static int m15347c(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            return (parseInt != 1 || split.length <= 1) ? parseInt : Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static int m15351a(String str) {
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

    /* renamed from: b */
    public static int m15350b() {
        return f27710a;
    }

    /* renamed from: c */
    public static boolean m15348c() {
        return f27710a >= 9;
    }
}
