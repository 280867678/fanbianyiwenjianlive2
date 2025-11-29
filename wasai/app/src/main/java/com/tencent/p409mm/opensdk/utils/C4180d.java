package com.tencent.p409mm.opensdk.utils;

/* renamed from: com.tencent.mm.opensdk.utils.d */
/* loaded from: classes.dex */
public final class C4180d {
    /* renamed from: a */
    public static boolean m5661a(int i) {
        return i == 36 || i == 46;
    }

    /* renamed from: b */
    public static boolean m5660b(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: c */
    public static int m5659c(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return Integer.parseInt(str);
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }
}
