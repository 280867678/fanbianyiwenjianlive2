package com.p339ta.utdid2.p340a.p341a;

/* renamed from: com.ta.utdid2.a.a.h */
/* loaded from: classes5.dex */
public class C12088h {
    public static String get(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
