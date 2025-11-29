package f.c.f;

import android.content.Context;
import f.b.c.e;
import f.c.g.a;
import mtopsdk.xstate.b;

/* compiled from: SDKUtils.java */
/* loaded from: classes.dex */
public class d {
    public static long a() {
        return c() + (System.currentTimeMillis() / 1000);
    }

    public static long b() {
        return a() * 1000;
    }

    public static long c() {
        String g2 = b.g();
        if (f.b.c.d.c(g2)) {
            try {
                return Long.parseLong(g2);
            } catch (NumberFormatException unused) {
                e.b("mtopsdk.SDKUtils", "[getTimeOffset]parse t_offset failed");
            }
        } else {
            b.c("t_offset", "0");
        }
        return 0L;
    }

    @Deprecated
    public static void d() {
        a.a(a.AbstractC0325a.INNER, (Context) null).l();
    }

    @Deprecated
    public static void a(String str, String str2, String str3) {
        a.a(a.AbstractC0325a.INNER, (Context) null).a(str, str3);
    }

    @Deprecated
    public static void b(String str, String str2) {
        a.a(a.AbstractC0325a.INNER, (Context) null).a(str, str2);
    }

    @Deprecated
    public static void a(String str) {
        a.a(a.AbstractC0325a.INNER, (Context) null).e(str);
    }

    @Deprecated
    public static boolean b(String str) {
        return a.a(a.AbstractC0325a.INNER, (Context) null).g(str);
    }

    @Deprecated
    public static void a(String str, String str2) {
        a.a(a.AbstractC0325a.INNER, (Context) null).e().a(str, str2);
    }

    @Deprecated
    public static boolean c(String str) {
        return a.a(a.AbstractC0325a.INNER, (Context) null).h(str);
    }

    @Deprecated
    public static boolean c(String str, String str2) {
        return a.a(a.AbstractC0325a.INNER, (Context) null).b(str, str2);
    }
}
