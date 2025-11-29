package com.xiaomi.push;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.push.jb */
/* loaded from: classes3.dex */
public class C17073jb {
    /* renamed from: a */
    public static String m19650a(String str, String str2) {
        try {
            return (String) C17076je.m19647a(null, "android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            AbstractC16662c.m22023a("SystemProperties.get: " + e);
            return str2;
        }
    }
}
