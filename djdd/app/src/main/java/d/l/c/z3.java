package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.duoduo.util.g;
import com.duoduo.util.t;
import com.stub.StubApp;
import com.xiaomi.push.service.g0;
import com.xiaomi.push.service.h;
import com.xiaomi.push.service.h0;
import d.l.b.a.b;
import d.l.b.a.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class z3 {

    /* renamed from: a  reason: collision with root package name */
    private static a f11084a;

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, y6> f11085b;

    /* loaded from: classes.dex */
    public interface a {
        void a(Context context, s6 s6Var);
    }

    public static int a(int i2) {
        if (i2 > 0) {
            return i2 + 1000;
        }
        return -1;
    }

    public static int a(Enum r1) {
        if (r1 != null) {
            if (r1 instanceof o6) {
                return r1.ordinal() + g.REPORT_POLITICS_ID;
            }
            if (r1 instanceof y6) {
                return r1.ordinal() + 2001;
            }
            if (r1 instanceof g4) {
                return r1.ordinal() + 3001;
            }
        }
        return -1;
    }

    public static d.l.b.a.a a(Context context) {
        boolean a2 = h.a(context).a(t6.PerfUploadSwitch.a(), false);
        boolean a3 = h.a(context).a(t6.EventUploadSwitch.a(), false);
        int a4 = h.a(context).a(t6.PerfUploadFrequency.a(), (int) t.T_DAY);
        return d.l.b.a.a.g().b(a3).a(h.a(context).a(t6.EventUploadFrequency.a(), (int) t.T_DAY)).c(a2).c(a4).a(context);
    }

    public static b a(Context context, String str, String str2, int i2, long j2, String str3) {
        b a2 = a(str);
        a2.f10002h = str2;
        a2.f10003i = i2;
        a2.f10004j = j2;
        a2.f10005k = str3;
        return a2;
    }

    public static b a(String str) {
        b bVar = new b();
        bVar.f10010a = 1000;
        bVar.f10012c = g.REPORT_POLITICS_ID;
        bVar.f10011b = str;
        return bVar;
    }

    public static c a() {
        c cVar = new c();
        cVar.f10010a = 1000;
        cVar.f10012c = 1000;
        cVar.f10011b = "P100000";
        return cVar;
    }

    public static c a(Context context, int i2, long j2, long j3) {
        c a2 = a();
        a2.f10007h = i2;
        a2.f10008i = j2;
        a2.f10009j = j3;
        return a2;
    }

    public static s6 a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        s6 s6Var = new s6();
        s6Var.d("category_client_report_data");
        s6Var.a("push_sdk_channel");
        s6Var.a(1L);
        s6Var.b(str);
        s6Var.a(true);
        s6Var.b(System.currentTimeMillis());
        s6Var.g(context.getPackageName());
        s6Var.e("com.xiaomi.xmsf");
        s6Var.f(g0.a());
        s6Var.c("quality_support");
        return s6Var;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static y6 m6003a(String str) {
        y6[] values;
        if (f11085b == null) {
            synchronized (y6.class) {
                if (f11085b == null) {
                    f11085b = new HashMap();
                    for (y6 y6Var : y6.values()) {
                        f11085b.put(y6Var.S.toLowerCase(), y6Var);
                    }
                }
            }
        }
        y6 y6Var2 = f11085b.get(str.toLowerCase());
        return y6Var2 != null ? y6Var2 : y6.Invalid;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m6004a(int i2) {
        return i2 == 1000 ? "E100000" : i2 == 3000 ? "E100002" : i2 == 2000 ? "E100001" : i2 == 6000 ? "E100003" : "";
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m6005a(Context context) {
        d.l.b.b.a.b(context, a(context));
    }

    public static void a(Context context, d.l.b.a.a aVar) {
        d.l.b.b.a.a(context, aVar, new x3(context), new y3(context));
    }

    private static void a(Context context, s6 s6Var) {
        if (m6006a(StubApp.getOrigApplicationContext(context.getApplicationContext()))) {
            h0.a(StubApp.getOrigApplicationContext(context.getApplicationContext()), s6Var);
            return;
        }
        a aVar = f11084a;
        if (aVar != null) {
            aVar.a(context, s6Var);
        }
    }

    public static void a(Context context, List<String> list) {
        if (list != null) {
            try {
                for (String str : list) {
                    s6 a2 = a(context, str);
                    if (g0.a(a2, false)) {
                        d.l.a.a.a.c.c(a2.d() + "is not valid...");
                    } else {
                        d.l.a.a.a.c.c("send event/perf data item id:" + a2.d());
                        a(context, a2);
                    }
                }
            } catch (Throwable th) {
                d.l.a.a.a.c.d(th.getMessage());
            }
        }
    }

    public static void a(a aVar) {
        f11084a = aVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m6006a(Context context) {
        return context != null && !TextUtils.isEmpty(context.getPackageName()) && "com.xiaomi.xmsf".equals(context.getPackageName());
    }
}
