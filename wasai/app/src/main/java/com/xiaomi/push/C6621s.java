package com.xiaomi.push;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.s */
/* loaded from: classes2.dex */
public class C6621s {
    /* renamed from: a */
    public static String m911a(String str, String str2) {
        try {
            return (String) C6749t.m417a(null, "android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            AbstractC6188c.m3173a("SystemProperties.get: " + e);
            return str2;
        }
    }
}
