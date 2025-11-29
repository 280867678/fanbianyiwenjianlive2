package cn.jpush.android.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import com.zhihu.matisse.filter.Filter;

/* renamed from: cn.jpush.android.cache.a */
/* loaded from: classes.dex */
public class C1352a {

    /* renamed from: a */
    private static SharedPreferences f6612a;

    /* renamed from: a */
    public static void m18487a(Context context) {
        f6612a = context.getSharedPreferences("cn.jpush.config", 0);
    }

    /* renamed from: a */
    public static void m18486a(Context context, int i) {
        m18447r(context).edit().putInt("service_stoped", i).apply();
    }

    /* renamed from: a */
    public static void m18485a(Context context, long j) {
        if (j < 0) {
            Logger.m18388w("PushConfig", "freeze end time was incorrect!");
            return;
        }
        if (j > 1800) {
            Logger.m18392i("PushConfig", "freeze end time was greate than half an hour");
            j = 1800;
        }
        m18447r(context).edit().putLong("TAFreezeSetTime", System.currentTimeMillis()).putLong("TAFreezeEndTime", j * 1000).apply();
    }

    /* renamed from: a */
    public static void m18484a(Context context, String str) {
        m18447r(context).edit().putString("mobile_number", str).apply();
    }

    /* renamed from: a */
    public static void m18483a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = m18447r(context).edit();
        edit.putString("jpush_save_custom_builder" + str, str2).apply();
    }

    /* renamed from: a */
    public static void m18482a(Context context, boolean z) {
        m18447r(context).edit().putBoolean("ups_state", z).apply();
    }

    /* renamed from: b */
    public static int m18481b(Context context) {
        SharedPreferences reload = C1351Sp.reload(context, "cn.jpush.config");
        if (reload == null) {
            reload = m18447r(context);
        }
        int i = reload.getInt("service_stoped", -1);
        if (i >= 0) {
            return i;
        }
        int i2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getInt("service_stoped", 0);
        m18486a(context, i2);
        return i2;
    }

    /* renamed from: b */
    public static void m18479b(Context context, long j) {
        m18447r(context).edit().putLong("geofence_interval", j).apply();
    }

    /* renamed from: b */
    public static void m18478b(Context context, String str) {
        m18447r(context).edit().putString("setting_push_time", str).apply();
    }

    /* renamed from: b */
    public static void m18477b(Context context, boolean z) {
        m18447r(context).edit().putBoolean("notification_enabled", z).apply();
    }

    /* renamed from: b */
    public static boolean m18480b(Context context, int i) {
        String str;
        String str2;
        if (i != 0 && m18481b(context) >= 1) {
            str = "PushConfig";
            str2 = "The service is stopped, it will give up all the actions until you call resumePush method to resume the service.";
        } else if (i != 1 && !m18476c(context)) {
            str = "PushConfig";
            str2 = "The service is stopped, it will give up all the actions until you call JPushUPSManager.trunOn method to resume the service.";
        } else if (i == 2 || ((Boolean) C1351Sp.get(context, Key.UPSRegister())).booleanValue()) {
            return false;
        } else {
            str = "PushConfig";
            str2 = "The service is stopped, it will give up all the actions until you call JPushUPSManager.registerToken method to resume the service.";
        }
        Logger.m18387ww(str, str2);
        return true;
    }

    /* renamed from: c */
    public static long m18474c(Context context, long j) {
        long j2 = m18447r(context).getLong("geofence_interval", -1L);
        if (j2 == -1) {
            j2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getLong("geofence_interval", -1L);
            if (j2 != -1) {
                m18479b(context, j2);
            }
        }
        return j2 == -1 ? j : j2;
    }

    /* renamed from: c */
    public static void m18475c(Context context, int i) {
        m18447r(context).edit().putInt("notification_num", i).apply();
    }

    /* renamed from: c */
    public static void m18473c(Context context, String str) {
        m18447r(context).edit().putString("setting_silence_push_time", str).apply();
    }

    /* renamed from: c */
    public static void m18472c(Context context, boolean z) {
        m18447r(context).edit().putBoolean("geofence_pull_enable", z).apply();
    }

    /* renamed from: c */
    public static boolean m18476c(Context context) {
        return m18447r(context).getBoolean("ups_state", true);
    }

    /* renamed from: d */
    public static String m18469d(Context context, String str) {
        SharedPreferences r = m18447r(context);
        String string = r.getString("jpush_save_custom_builder" + str, "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jpush.android.user.profile", 0);
        String string2 = sharedPreferences.getString("jpush_save_custom_builder" + str, "");
        m18483a(context, str, string2);
        return string2;
    }

    /* renamed from: d */
    public static void m18470d(Context context, int i) {
        m18447r(context).edit().putInt("geofence_max_num", i).apply();
    }

    /* renamed from: d */
    public static void m18468d(Context context, boolean z) {
        m18447r(context).edit().putBoolean("push_lbs_enable", z).apply();
    }

    /* renamed from: d */
    public static boolean m18471d(Context context) {
        String str;
        String str2;
        if (m18481b(context) >= 1) {
            str = "PushConfig";
            str2 = "The service is stopped, it will give up all the actions until you call resumePush method to resume the service.";
        } else if (!m18476c(context)) {
            str = "PushConfig";
            str2 = "The service is stopped, it will give up all the actions until you call JPushUPSManager.trunOn method to resume the service.";
        } else if (((Boolean) C1351Sp.get(context, Key.UPSRegister())).booleanValue()) {
            return false;
        } else {
            str = "PushConfig";
            str2 = "The service is stopped, it will give up all the actions until you call JPushUPSManager.registerToken method to resume the service.";
        }
        Logger.m18397dd(str, str2);
        return true;
    }

    /* renamed from: e */
    public static int m18466e(Context context, int i) {
        int i2 = m18447r(context).getInt("geofence_max_num", -1);
        if (i2 == -1 && (i2 = context.getSharedPreferences("cn.jpush.android.user.profile", 0).getInt("geofence_max_num", -1)) != -1) {
            m18470d(context, i2);
        }
        return i2 == -1 ? i : i2;
    }

    /* renamed from: e */
    public static String m18467e(Context context) {
        return m18447r(context).getString("mobile_number", null);
    }

    /* renamed from: e */
    public static void m18465e(Context context, String str) {
        m18447r(context).edit().putString("geofence_pull_limit", str).apply();
    }

    /* renamed from: f */
    public static void m18463f(Context context, String str) {
        m18447r(context).edit().putString("geofence_last_pull_state", str).apply();
    }

    /* renamed from: f */
    public static boolean m18464f(Context context) {
        return m18447r(context).getBoolean("notification_enabled", true);
    }

    /* renamed from: g */
    public static String m18462g(Context context) {
        return m18447r(context).getString("setting_push_time", "");
    }

    /* renamed from: g */
    public static void m18461g(Context context, String str) {
        m18447r(context).edit().putString("push_ssp_last_state", str).apply();
    }

    /* renamed from: h */
    public static String m18460h(Context context) {
        return m18447r(context).getString("setting_silence_push_time", "");
    }

    /* renamed from: h */
    public static void m18459h(Context context, String str) {
        m18447r(context).edit().putString("push_inapp_last_state", str).apply();
    }

    /* renamed from: i */
    public static int m18458i(Context context) {
        return m18447r(context).getInt("notification_num", Filter.MAX);
    }

    /* renamed from: i */
    public static void m18457i(Context context, String str) {
        m18447r(context).edit().putString("push_ssp_last_info", str).apply();
    }

    /* renamed from: j */
    public static void m18455j(Context context, String str) {
        m18447r(context).edit().putString("push_inapp_last_info", str).apply();
    }

    /* renamed from: j */
    public static boolean m18456j(Context context) {
        long j = m18447r(context).getLong("TAFreezeEndTime", -1L);
        if (j > 1800) {
            j = 0;
        }
        long j2 = m18447r(context).getLong("TAFreezeSetTime", -1L);
        if (j == -1 || j2 == -1) {
            return false;
        }
        if (System.currentTimeMillis() - j2 >= 0 && System.currentTimeMillis() - j2 <= j) {
            return false;
        }
        m18447r(context).edit().putLong("TAFreezeSetTime", -1L).putLong("TAFreezeEndTime", -1L).apply();
        Logger.m18388w("PushConfig", "incorrect timestamp");
        return true;
    }

    /* renamed from: k */
    public static boolean m18454k(Context context) {
        return m18447r(context).getBoolean("geofence_pull_enable", false);
    }

    /* renamed from: l */
    public static String m18453l(Context context) {
        return m18447r(context).getString("geofence_pull_limit", "");
    }

    /* renamed from: m */
    public static String m18452m(Context context) {
        return m18447r(context).getString("geofence_last_pull_state", "");
    }

    /* renamed from: n */
    public static boolean m18451n(Context context) {
        return m18447r(context).getBoolean("push_lbs_enable", true);
    }

    /* renamed from: o */
    public static String m18450o(Context context) {
        return m18447r(context).getString("push_ssp_last_state", "0,0");
    }

    /* renamed from: p */
    public static String m18449p(Context context) {
        return m18447r(context).getString("push_inapp_last_state", "0,0");
    }

    /* renamed from: q */
    public static String m18448q(Context context) {
        SharedPreferences reload = C1351Sp.reload(context, "cn.jpush.config");
        if (reload == null) {
            reload = m18447r(context);
        }
        return reload.getString("push_inapp_last_info", ",0");
    }

    /* renamed from: r */
    private static SharedPreferences m18447r(Context context) {
        if (f6612a == null) {
            m18487a(context);
        }
        return f6612a;
    }
}
