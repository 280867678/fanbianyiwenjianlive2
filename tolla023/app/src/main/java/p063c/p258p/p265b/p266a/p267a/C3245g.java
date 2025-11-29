package p063c.p258p.p265b.p266a.p267a;

import p063c.p258p.p259a.p264f.C3234h;

/* renamed from: c.p.b.a.a.g */
/* loaded from: classes.dex */
public class C3245g {
    /* renamed from: a */
    public static String m15777a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            C3234h.m15807f("", e, new Object[0]);
            return str2;
        }
    }
}
