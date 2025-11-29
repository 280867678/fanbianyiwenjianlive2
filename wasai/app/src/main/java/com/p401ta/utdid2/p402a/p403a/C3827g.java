package com.p401ta.utdid2.p402a.p403a;

/* renamed from: com.ta.utdid2.a.a.g */
/* loaded from: classes.dex */
public class C3827g {
    public static String get(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls.newInstance(), str, str2);
        } catch (Exception unused) {
            return "";
        }
    }
}
