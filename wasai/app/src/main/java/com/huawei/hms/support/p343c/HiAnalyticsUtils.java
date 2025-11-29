package com.huawei.hms.support.p343c;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.p329g.AbstractC3349au;
import com.huawei.hms.p331i.p333b.CountryCodeBean;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.support.c.c */
/* loaded from: classes.dex */
public class HiAnalyticsUtils {

    /* renamed from: c */
    private static HiAnalyticsUtils f16275c;

    /* renamed from: d */
    private int f16277d = 0;

    /* renamed from: f */
    private final int f16278f = -1;

    /* renamed from: g */
    private int f16279g = -1;

    /* renamed from: h */
    private int f16280h = -1;

    /* renamed from: i */
    private boolean f16281i = false;

    /* renamed from: a */
    private static final Object f16273a = new Object();

    /* renamed from: b */
    private static final Object f16274b = new Object();

    /* renamed from: e */
    private static String f16276e = new String();

    /* renamed from: a */
    public static HiAnalyticsUtils m7992a() {
        HiAnalyticsUtils cVar;
        synchronized (f16273a) {
            if (f16275c == null) {
                f16275c = new HiAnalyticsUtils();
            }
            cVar = f16275c;
        }
        return cVar;
    }

    /* renamed from: a */
    public void m7989a(Context context, String str, Map<String, String> map) {
        if (!m7991a(context)) {
            String a = m7987a(map);
            if (!TextUtils.isEmpty(a)) {
                m7990a(context, str, a);
                AbstractC3349au.m8640a(1, str, m7983b(map));
                m7986b();
            }
        }
    }

    /* renamed from: a */
    public void m7990a(Context context, String str, String str2) {
        if (!m7991a(context) && context != null && AbstractC3349au.m8638b()) {
            AbstractC3349au.m8639a(context, str, str2);
        }
    }

    /* renamed from: a */
    private String m7987a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            HMSLog.m7975d("HiAnalyticsUtils", "AnalyticsHelper create json exception" + e.getMessage());
        }
        return jSONObject.toString();
    }

    /* renamed from: b */
    public void m7984b(Context context, String str, Map map) {
        if (!m7991a(context)) {
            String a = m7987a(map);
            if (context != null && AbstractC3349au.m8638b()) {
                AbstractC3349au.m8639a(context, str, a);
                AbstractC3349au.m8640a(1, str, m7983b(map));
                m7986b();
            }
        }
    }

    /* renamed from: b */
    private static LinkedHashMap<String, String> m7983b(Map<String, String> map) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        for (String str : map.keySet()) {
            linkedHashMap.put(str, map.get(str));
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    public static String m7988a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() != 8 && str.length() != 9) {
            return "";
        }
        try {
            Integer.parseInt(str);
            return Integer.parseInt(str.substring(0, str.length() - 7)) + "." + Integer.parseInt(str.substring(str.length() - 7, str.length() - 5)) + "." + Integer.parseInt(str.substring(str.length() - 5, str.length() - 3)) + "." + Integer.parseInt(str.substring(str.length() - 3));
        } catch (NumberFormatException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public boolean m7991a(Context context) {
        if (this.f16280h == -1 ? m7985b(context) : this.f16281i) {
            HMSLog.m7977b("HiAnalyticsUtils", "cp BI report protocol is true");
            return false;
        }
        String str = f16276e;
        if (str == null || str.isEmpty()) {
            HMSLog.m7977b("HiAnalyticsUtils", "issueCountry initial");
            f16276e = new CountryCodeBean(context, false).m8299a();
            f16276e = TextUtils.isEmpty(f16276e) ? "CN" : f16276e.toUpperCase(Locale.ENGLISH);
        }
        if ("CN".equalsIgnoreCase(f16276e) || this.f16279g != -1) {
            return this.f16279g == 0;
        }
        HMSLog.m7977b("HiAnalyticsUtils", "not ChinaROM");
        if (context == null) {
            return true;
        }
        try {
            this.f16279g = Settings.Secure.getInt(context.getContentResolver(), "hw_app_analytics_state");
            HMSLog.m7977b("HiAnalyticsUtils", "hw_app_analytics_state value is " + this.f16279g);
            return this.f16279g != 1;
        } catch (Settings.SettingNotFoundException unused) {
            HMSLog.m7977b("HiAnalyticsUtils", "Get OOBE failed");
            return true;
        }
    }

    /* renamed from: b */
    private void m7986b() {
        synchronized (f16274b) {
            if (this.f16277d < 60) {
                this.f16277d++;
            } else {
                this.f16277d = 0;
                AbstractC3349au.m8641a();
            }
        }
    }

    /* renamed from: b */
    private boolean m7985b(Context context) {
        if (context == null) {
            HMSLog.m7975d("HiAnalyticsUtils", "In getBiIsReportSetting, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("HiAnalyticsUtils", "In getBiIsReportSetting, Failed to get 'PackageManager' instance.");
            return false;
        }
        this.f16280h = 0;
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo == null || applicationInfo.metaData == null) {
                HMSLog.m7977b("HiAnalyticsUtils", "In getBiIsReportSetting, Failed to read meta data bi report setting.");
                return false;
            }
            this.f16281i = applicationInfo.metaData.getBoolean("com.huawei.hms.client.bireport.setting");
            return this.f16281i;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7975d("HiAnalyticsUtils", "In getBiIsReportSetting, Failed to read meta data bi report setting.");
            return false;
        }
    }
}
