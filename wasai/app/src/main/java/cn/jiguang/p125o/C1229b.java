package cn.jiguang.p125o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p119i.C1199a;
import com.zhihu.matisse.filter.Filter;
import java.util.HashMap;

@SuppressLint({"CommitPrefEdits"})
/* renamed from: cn.jiguang.o.b */
/* loaded from: classes.dex */
public class C1229b {

    /* renamed from: a */
    private static SharedPreferences f6268a;

    /* renamed from: b */
    private static HashMap<String, Long> f6269b;

    /* renamed from: A */
    public static void m19206A(Context context, String str) {
        m19138x(context).edit().putString("device_ids_map", str).apply();
    }

    /* renamed from: B */
    public static void m19205B(Context context, String str) {
        m19138x(context).edit().putString("lo_cf", str).apply();
    }

    /* renamed from: C */
    public static void m19204C(Context context, String str) {
        m19138x(context).edit().putString("dev_imid", str).apply();
    }

    /* renamed from: D */
    public static void m19203D(Context context, String str) {
        m19138x(context).edit().putString("dev_sm_info", str).apply();
    }

    /* renamed from: a */
    private static String m19192a(String str, String str2) {
        return str + str2;
    }

    /* renamed from: a */
    private static void m19202a() {
        f6269b = new HashMap<>();
        f6269b.put(m19192a("JDataConfigManager", "_bi"), Long.valueOf((long) JConstants.DAY));
        f6269b.put(m19192a("JWakeReport", "_ri"), Long.valueOf((long) JConstants.HOUR));
    }

    /* renamed from: a */
    public static void m19201a(Context context) {
        String y = m19136y(context);
        m19138x(context).edit().putInt(y, m19138x(context).getInt(y, 0) + 1).apply();
    }

    /* renamed from: a */
    public static void m19200a(Context context, int i) {
        m19138x(context).edit().putInt("rrat", i).apply();
    }

    /* renamed from: a */
    public static void m19199a(Context context, long j) {
        m19138x(context).edit().putLong("copy_time", j).apply();
    }

    /* renamed from: a */
    public static void m19197a(Context context, String str, int i) {
        m19138x(context).edit().putInt(m19192a("JType", "ktsv_" + str), i).apply();
    }

    /* renamed from: a */
    public static void m19196a(Context context, String str, long j) {
        String a = m19192a(str, "_blt");
        C0972a.m20676d("JCommonConfig", "update " + str + " nextBusinessTime");
        m19138x(context).edit().putLong(a, j).apply();
    }

    /* renamed from: a */
    public static void m19195a(Context context, String str, String str2) {
        m19138x(context).edit().putString(m19192a("JType", str), str2).apply();
    }

    /* renamed from: a */
    public static void m19194a(Context context, String str, boolean z) {
        m19138x(context).edit().putBoolean(m19192a(str, "_ace"), z).apply();
    }

    /* renamed from: a */
    public static void m19193a(Context context, boolean z) {
        m19138x(context).edit().putBoolean(m19192a("user_wake", "_aue"), z).apply();
    }

    /* renamed from: a */
    public static boolean m19198a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long f = m19173f(context, str);
        long b = C1199a.m19304a().m19297b(str);
        boolean z = currentTimeMillis - f > b;
        C0972a.m20676d("JCommonConfig", "is " + str + " businessTime:" + z + ",curTime:" + currentTimeMillis + ",lastBusinessTime:" + f + ",businessInterval:" + b);
        return z;
    }

    /* renamed from: b */
    private static long m19184b(String str, String str2) {
        try {
            return f6269b.get(m19192a(str, str2)).longValue();
        } catch (NullPointerException unused) {
            return 0L;
        }
    }

    /* renamed from: b */
    public static void m19190b(Context context, int i) {
        m19138x(context).edit().putInt("rrpt", i).apply();
    }

    /* renamed from: b */
    public static void m19189b(Context context, long j) {
        m19138x(context).edit().putLong("copy_report_time", j).apply();
    }

    /* renamed from: b */
    public static void m19187b(Context context, String str, long j) {
        if (j >= 0) {
            if (!str.contains("JLocation") || j <= m19165j(context, "JLocationv2")) {
                String a = m19192a(str, "_bi");
                C0972a.m20676d("JCommonConfig", "update " + str + " businessInterval:" + j);
                m19138x(context).edit().putLong(a, j).apply();
            }
        }
    }

    /* renamed from: b */
    public static void m19186b(Context context, String str, boolean z) {
        m19138x(context).edit().putBoolean(m19192a(str, "_aue"), z).apply();
    }

    /* renamed from: b */
    public static void m19185b(Context context, boolean z) {
        m19138x(context).edit().putBoolean("JArponceEnable", z).apply();
    }

    /* renamed from: b */
    public static boolean m19191b(Context context) {
        return m19138x(context).getBoolean(m19192a("user_wake", "_aue"), true);
    }

    /* renamed from: b */
    public static boolean m19188b(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long f = m19173f(context, str);
        long g = m19171g(context, str);
        boolean z = currentTimeMillis - f > g;
        C0972a.m20676d("JCommonConfig", "is " + str + " businessTime:" + z + ",curTime:" + currentTimeMillis + ",lastBusinessTime:" + f + ",businessInterval:" + g);
        return z;
    }

    /* renamed from: c */
    public static String m19183c(Context context) {
        return m19138x(context).getString("JWakeLocalState", "");
    }

    /* renamed from: c */
    public static void m19182c(Context context, long j) {
        m19138x(context).edit().putLong("dev_imid_t", j).apply();
    }

    /* renamed from: c */
    public static void m19180c(Context context, String str, long j) {
        if (j >= 0) {
            String a = m19192a(str, "_ri");
            C0972a.m20676d("JCommonConfig", "update " + str + " reportInterval:" + j);
            m19138x(context).edit().putLong(a, j).apply();
        }
    }

    /* renamed from: c */
    public static boolean m19181c(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long i = m19167i(context, str);
        long c = C1199a.m19304a().m19296c(str);
        boolean z = currentTimeMillis - i > c;
        C0972a.m20676d("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + currentTimeMillis + ",lastReportTime:" + i + ",reportInterval:" + c);
        return z;
    }

    /* renamed from: d */
    public static int m19179d(Context context) {
        return m19138x(context).getInt("rrat", 1);
    }

    /* renamed from: d */
    public static void m19178d(Context context, long j) {
        m19138x(context).edit().putLong("dev_sm_info_t", j).apply();
    }

    /* renamed from: d */
    public static boolean m19177d(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        long i = m19167i(context, str);
        long j = m19165j(context, str);
        boolean z = currentTimeMillis - i > j;
        C0972a.m20676d("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + currentTimeMillis + ",lastReportTime:" + i + ",reportInterval:" + j);
        return z;
    }

    /* renamed from: e */
    public static int m19176e(Context context) {
        return m19138x(context).getInt("rrpt", 1);
    }

    /* renamed from: e */
    public static void m19175e(Context context, String str) {
        String a = m19192a(str, "_blt");
        long currentTimeMillis = System.currentTimeMillis();
        C0972a.m20676d("JCommonConfig", "update " + str + " lastBusinessTime");
        m19138x(context).edit().putLong(a, currentTimeMillis).apply();
    }

    /* renamed from: f */
    public static long m19173f(Context context, String str) {
        return m19138x(context).getLong(m19192a(str, "_blt"), 0L);
    }

    /* renamed from: f */
    public static boolean m19174f(Context context) {
        return m19138x(context).getBoolean("JArponceEnable", false);
    }

    /* renamed from: g */
    public static long m19171g(Context context, String str) {
        return m19138x(context).getLong(m19192a(str, "_bi"), m19184b(str, "_bi"));
    }

    /* renamed from: g */
    public static String m19172g(Context context) {
        return m19138x(context).getString(m19192a("JLocation", "info"), "");
    }

    /* renamed from: h */
    public static String m19170h(Context context) {
        return m19138x(context).getString("JNotificationState", "");
    }

    /* renamed from: h */
    public static void m19169h(Context context, String str) {
        C0972a.m20676d("JCommonConfig", "update " + str + " lastReportTime");
        long currentTimeMillis = System.currentTimeMillis();
        m19138x(context).edit().putLong(m19192a(str, "_rlt"), currentTimeMillis).apply();
    }

    /* renamed from: i */
    public static long m19167i(Context context, String str) {
        return m19138x(context).getLong(m19192a(str, "_rlt"), 0L);
    }

    /* renamed from: i */
    public static String m19168i(Context context) {
        return m19138x(context).getString("JDevicesession", "");
    }

    /* renamed from: j */
    public static long m19165j(Context context, String str) {
        return m19138x(context).getLong(m19192a(str, "_ri"), m19184b(str, "_ri"));
    }

    /* renamed from: j */
    public static String m19166j(Context context) {
        return m19138x(context).getString("copy_config", "");
    }

    /* renamed from: k */
    public static String m19164k(Context context) {
        return m19138x(context).getString("copy_history", "");
    }

    /* renamed from: k */
    public static boolean m19163k(Context context, String str) {
        SharedPreferences x;
        boolean z;
        String a = m19192a(str, "_ace");
        if (str.equals("JArp")) {
            x = m19138x(context);
            z = false;
        } else {
            x = m19138x(context);
            z = true;
        }
        return x.getBoolean(a, z);
    }

    /* renamed from: l */
    public static long m19162l(Context context) {
        return m19138x(context).getLong("copy_time", 0L);
    }

    /* renamed from: l */
    public static boolean m19161l(Context context, String str) {
        return m19138x(context).getBoolean(m19192a(str, "_aue"), true);
    }

    /* renamed from: m */
    public static long m19160m(Context context) {
        return m19138x(context).getLong("copy_report_time", 0L);
    }

    /* renamed from: m */
    public static void m19159m(Context context, String str) {
        if (!C1189g.m19424a(str)) {
            String y = m19136y(context);
            if (y != null && !y.equals(str)) {
                m19138x(context).edit().remove(y).apply();
            }
            m19138x(context).edit().putString("current_time_key", str).apply();
        }
    }

    /* renamed from: n */
    public static int m19157n(Context context, String str) {
        return C1189g.m19424a(str) ? Filter.MAX : m19138x(context).getInt(str, 0);
    }

    /* renamed from: n */
    public static void m19158n(Context context) {
        m19138x(context).edit().remove("copy_config").remove("copy_history").remove("copy_time").remove("copy_report_time").apply();
    }

    /* renamed from: o */
    public static String m19156o(Context context) {
        return m19138x(context).getString("JDeviceIds", "");
    }

    /* renamed from: o */
    public static void m19155o(Context context, String str) {
        m19138x(context).edit().putString("JWakeLocalState", str).apply();
    }

    /* renamed from: p */
    public static String m19154p(Context context) {
        return m19138x(context).getString("JDeviceIdsMap", "");
    }

    /* renamed from: p */
    public static String m19153p(Context context, String str) {
        return m19138x(context).getString(m19192a("JType", str), "-1,-1");
    }

    /* renamed from: q */
    public static int m19151q(Context context, String str) {
        return m19138x(context).getInt(m19192a("JType", "ktsv_" + str), 0);
    }

    /* renamed from: q */
    public static String m19152q(Context context) {
        return m19138x(context).getString("device_ids_map", "");
    }

    /* renamed from: r */
    public static String m19150r(Context context) {
        return m19138x(context).getString("lo_cf", "");
    }

    /* renamed from: r */
    public static void m19149r(Context context, String str) {
        m19138x(context).edit().putBoolean(m19192a("JArp", str), true).apply();
    }

    /* renamed from: s */
    public static String m19148s(Context context) {
        return m19138x(context).getString("dev_imid", "");
    }

    /* renamed from: s */
    public static boolean m19147s(Context context, String str) {
        return m19138x(context).getBoolean(m19192a("JArp", str), false);
    }

    /* renamed from: t */
    public static long m19146t(Context context) {
        return m19138x(context).getLong("dev_imid_t", 0L);
    }

    /* renamed from: t */
    public static void m19145t(Context context, String str) {
        m19138x(context).edit().putString(m19192a("JLocation", "info"), str).apply();
    }

    /* renamed from: u */
    public static String m19144u(Context context) {
        return m19138x(context).getString("dev_sm_info", "");
    }

    /* renamed from: u */
    public static void m19143u(Context context, String str) {
        m19138x(context).edit().putString("JNotificationState", str).apply();
    }

    /* renamed from: v */
    public static long m19142v(Context context) {
        return m19138x(context).getLong("dev_sm_info_t", 0L);
    }

    /* renamed from: v */
    public static void m19141v(Context context, String str) {
        C0972a.m20676d("JCommonConfig", "update deviceSession");
        m19138x(context).edit().putString("JDevicesession", str).apply();
    }

    /* renamed from: w */
    private static void m19140w(Context context) {
        f6268a = context.getSharedPreferences("cn.jiguang.common", 0);
        m19202a();
    }

    /* renamed from: w */
    public static void m19139w(Context context, String str) {
        m19138x(context).edit().putString("copy_config", str).apply();
    }

    /* renamed from: x */
    private static SharedPreferences m19138x(Context context) {
        if (f6268a == null) {
            m19140w(context);
        }
        return f6268a;
    }

    /* renamed from: x */
    public static void m19137x(Context context, String str) {
        m19138x(context).edit().putString("copy_history", str).apply();
    }

    /* renamed from: y */
    private static String m19136y(Context context) {
        return m19138x(context).getString("current_time_key", null);
    }

    /* renamed from: y */
    public static void m19135y(Context context, String str) {
        m19138x(context).edit().putString("JDeviceIds", str).apply();
    }

    /* renamed from: z */
    public static void m19134z(Context context, String str) {
        m19138x(context).edit().putString("JDeviceIdsMap", str).apply();
    }
}
