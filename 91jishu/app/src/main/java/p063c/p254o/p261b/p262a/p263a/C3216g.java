package p063c.p254o.p261b.p262a.p263a;

import p063c.p254o.p255a.p260f.C3205h;

/* renamed from: c.o.b.a.a.g */
/* loaded from: classes.dex */
public class C3216g {
    /* renamed from: a */
    public static String m14790a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            C3205h.m14820f("", e, new Object[0]);
            return str2;
        }
    }
}
