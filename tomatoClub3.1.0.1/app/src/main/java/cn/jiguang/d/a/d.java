package cn.jiguang.d.a;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.g.b.a;
import cn.jiguang.g.i;
import cn.jpush.android.service.PushService;
import com.tomatolive.library.utils.DateUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class d {
    private static volatile cn.jiguang.g.b.d a;

    public static int a() {
        return ((Integer) u(null).a("session_id", (String) 0)).intValue();
    }

    public static String a(Context context) {
        return (String) u(context).a("device_registration_id", "");
    }

    public static void a(Context context, int i) {
        u(context).b("session_id", Integer.valueOf(i));
    }

    public static void a(Context context, long j) {
        u(context).b("services_launched_time", Long.valueOf(j));
    }

    public static void a(Context context, long j, String str, String str2, String str3) {
        a a2 = new a().a("device_uid", Long.valueOf(j)).a("device_password", str).a("device_registration_id", str2);
        if (!i.a(str3)) {
            a2.a("devcie_id_generated", str3);
        }
        u(context).b(a2);
        a.h(cn.jiguang.d.a.b(context));
    }

    public static void a(Context context, a aVar) {
        u(context).b(aVar);
    }

    public static <T extends Serializable> void a(Context context, String str, T t) {
        u(context).b(str, t);
    }

    public static void a(Context context, String str, String str2) {
        cn.jiguang.g.b.d u = u(context);
        u.b("sdk_version_" + str, str2);
    }

    public static void a(Context context, boolean z) {
        u(context).b("upload_crash", Boolean.valueOf(z));
    }

    public static void a(String str) {
        u(null).b("brd", str);
    }

    public static boolean a(Context context, String str) {
        return u(context).b("devcie_id_generated", str);
    }

    public static a b(Context context, a aVar) {
        return u(context).a(aVar);
    }

    public static <T extends Serializable> T b(Context context, String str, T t) {
        return (T) u(context).a(str, (String) t);
    }

    public static String b(Context context) {
        return (String) u(context).a("devcie_id_generated", "");
    }

    public static String b(Context context, String str) {
        cn.jiguang.g.b.d u = u(context);
        return (String) u.a("sdk_version_" + str, "");
    }

    public static void b(Context context, int i) {
        u(context).b("sp_state", Integer.valueOf(i));
    }

    public static void b(Context context, long j) {
        u(context).b("whitelist_wakeup_time", Long.valueOf(j));
    }

    public static void b(Context context, boolean z) {
        u(context).b("is_tcp_close", Boolean.valueOf(z));
    }

    public static void b(String str) {
        u(null).b("last_location", str);
    }

    public static boolean b() {
        return ((Boolean) u(null).a("upload_crash", (String) true)).booleanValue();
    }

    public static long c(Context context) {
        return ((Long) u(context).a("device_uid", (String) 0L)).longValue();
    }

    public static String c() {
        return (String) u(null).a("brd", "");
    }

    public static void c(Context context, long j) {
        u(context).b("last_update_report_urls", Long.valueOf(j));
    }

    public static void c(Context context, String str) {
        u(context).b("analytics_account_id", str);
    }

    public static void c(Context context, boolean z) {
        u(context).b("tcp_loggedin", Boolean.valueOf(z));
    }

    public static long d(Context context, long j) {
        return ((Long) u(context).a("report_urls_ttl_millis", (String) Long.valueOf((long) DateUtils.ONE_HOUR_MILLIONS))).longValue();
    }

    public static void d(Context context, String str) {
        u(context).b("report_urls", str);
    }

    public static void d(Context context, boolean z) {
        u(context).b("power_save_is_enbale", Boolean.valueOf(z));
    }

    public static boolean d() {
        try {
            if (cn.jiguang.g.a.a.c()) {
                try {
                    return cn.jiguang.g.a.a.b().a();
                } catch (Throwable unused) {
                }
            }
            String h = cn.jiguang.g.a.h(cn.jiguang.d.a.d, PushService.class.getCanonicalName());
            String c = cn.jiguang.d.b.a.c(cn.jiguang.d.a.d);
            if (!TextUtils.isEmpty(h) && !TextUtils.isEmpty(c) && c.equals(h)) {
                cn.jiguang.d.b.d.a();
                return cn.jiguang.d.b.d.d();
            } else if (cn.jiguang.d.b.a.c() || !cn.jiguang.d.b.a.b(cn.jiguang.d.a.d)) {
                if (!cn.jiguang.g.a.b(cn.jiguang.d.a.d)) {
                    if (cn.jiguang.d.a.d != null) {
                        cn.jiguang.d.d.i.a().c(cn.jiguang.d.a.d, null, null);
                    }
                    if (cn.jiguang.d.b.a.c()) {
                        return false;
                    }
                }
                return ((Boolean) u(cn.jiguang.d.a.d).a("tcp_loggedin", (String) false)).booleanValue();
            } else {
                cn.jiguang.d.b.d.a();
                return cn.jiguang.d.b.d.d();
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static boolean d(Context context) {
        if (c(context) <= 0 || TextUtils.isEmpty(a(context))) {
            return false;
        }
        String b = cn.jiguang.d.a.b(context);
        if (TextUtils.isEmpty(b)) {
            return false;
        }
        String c = a.c(context);
        return !TextUtils.isEmpty(c) && TextUtils.equals(b, c);
    }

    public static String e(Context context) {
        return (String) u(context).a("device_password", "");
    }

    public static void e(Context context, long j) {
        u(context).b("report_urls_ttl_millis", Long.valueOf(j));
    }

    public static void e(Context context, String str) {
        u(context).b("report_sis_urls", str);
    }

    public static void f(Context context) {
        u(context).b(new a().a("device_uid", (Serializable) 0L).a("device_password", "").a("device_registration_id", "").a("devcie_id_generated", "").a("device_appkey", "").a("session_id", 0).a("brd", ""));
    }

    public static void f(Context context, long j) {
        u(context).b("key_share_process_uuid_creattime", Long.valueOf(j));
    }

    public static void f(Context context, String str) {
        u(context).b("key_share_process_uuid", str);
    }

    public static void g(Context context) {
        u(context).b(new a().a("device_uid", (Serializable) 0L).a("device_password", "").a("device_registration_id", "").a("devcie_id_generated", ""));
        a.h(null);
    }

    public static void h(Context context) {
        u(null).b(new a().a("device_uid", (Serializable) 0L).a("device_password", "").a("device_registration_id", ""));
    }

    public static boolean i(Context context) {
        return ((Boolean) u(context).a("is_tcp_close", (String) false)).booleanValue();
    }

    public static long j(Context context) {
        return ((Long) u(context).a("services_launched_time", (String) (-1L))).longValue();
    }

    public static long k(Context context) {
        return ((Long) u(context).a("whitelist_wakeup_time", (String) (-1L))).longValue();
    }

    public static String l(Context context) {
        return (String) u(context).a("last_location", "");
    }

    public static String m(Context context) {
        return (String) u(context).a("analytics_account_id", "");
    }

    public static long n(Context context) {
        return ((Long) u(context).a("last_update_report_urls", (String) 0L)).longValue();
    }

    public static String o(Context context) {
        return (String) u(context).a("report_urls", "");
    }

    public static String p(Context context) {
        return (String) u(context).a("report_sis_urls", "");
    }

    public static boolean q(Context context) {
        return ((Boolean) u(context).a("power_save_is_enbale", (String) false)).booleanValue();
    }

    public static String r(Context context) {
        return (String) u(context).a("key_share_process_uuid", "");
    }

    public static int s(Context context) {
        int intValue = ((Integer) u(context).a("sp_state", (String) 0)).intValue();
        if (intValue == 0 || intValue == 1) {
            return intValue;
        }
        return 0;
    }

    public static long t(Context context) {
        return ((Long) u(context).a("key_share_process_uuid_creattime", (String) (-1L))).longValue();
    }

    private static cn.jiguang.g.b.d u(Context context) {
        if (a == null) {
            a = cn.jiguang.g.b.d.a(context, "cn.jpush.android.user.profile");
        }
        return a;
    }
}
