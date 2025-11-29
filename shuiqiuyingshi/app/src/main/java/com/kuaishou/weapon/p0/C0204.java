package com.kuaishou.weapon.p0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.android.material.timepicker.TimeModel;
import com.kwad.sdk.c.b;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ٴٴ */
/* loaded from: classes6.dex */
public class C0204 {

    /* renamed from: com.kuaishou.weapon.p0.ٴٴ$ʻ */
    /* loaded from: classes6.dex */
    public static class RunnableC0205 implements Runnable {

        /* renamed from: ʻ */
        public final /* synthetic */ Context f609;

        /* renamed from: ʼ */
        public final /* synthetic */ String f610;

        public RunnableC0205(Context context, String str) {
            this.f609 = context;
            this.f610 = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0107.m1596(this.f609, this.f610);
        }
    }

    /* renamed from: ʻ */
    public static int m2164(Context context) {
        try {
            String m2181 = m2181(b.t().j());
            if (!TextUtils.isEmpty(m2181) && !m2181.startsWith("RISK")) {
                return Integer.parseInt(m2181);
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* renamed from: ʻ */
    public static String m2165() {
        try {
            String m2181 = m2181(b.t().p());
            if (!TextUtils.isEmpty(m2181)) {
                if (!m2181.startsWith("RISK")) {
                }
            }
            return m2181;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʻ */
    public static String m2166(AccessibilityServiceInfo accessibilityServiceInfo) {
        String id = accessibilityServiceInfo.getId();
        int lastIndexOf = id.lastIndexOf("/");
        return lastIndexOf > 0 ? id.substring(0, lastIndexOf) : id;
    }

    /* renamed from: ʻ */
    public static String m2167(Context context, int i) {
        try {
            return i == 1 ? m2181(b.t().e()) : m2181(b.t().a());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʻ */
    public static String m2168(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ */
    public static Method m2169(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            if (method != null) {
                return method;
            }
        } catch (Throwable unused) {
        }
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException unused2) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException();
    }

    /* renamed from: ʻ */
    public static void m2170(Context context, String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && C0145.m1703(context).m1716(C0145.f279, 1) != 0) {
            try {
                JSONObject m1567 = new C0104(str, C0102.f82).m1567(context);
                if (map == null || map.size() <= 0) {
                    m1567.put("module_section", new JSONObject());
                } else {
                    m1567.put("module_section", new JSONObject(map));
                }
                C0129.m1680().m1681(new RunnableC0205(context, m1567.toString()));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻʻ */
    public static String m2171(Context context) {
        return C0224.f694;
    }

    /* renamed from: ʼ */
    public static int m2172(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return new JSONObject(str).getBoolean("userSet") ? 1 : 0;
            }
            return 0;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* renamed from: ʼ */
    public static String m2173() {
        try {
            Locale locale = Locale.getDefault();
            return locale.getLanguage() + "-" + locale.getCountry();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʼ */
    public static String m2174(Context context) {
        try {
            List<InputMethodInfo> inputMethodList = ((InputMethodManager) context.getSystemService("input_method")).getInputMethodList();
            StringBuilder sb = new StringBuilder();
            for (InputMethodInfo inputMethodInfo : inputMethodList) {
                sb.append(inputMethodInfo.getId());
                sb.append(";");
            }
            if (TextUtils.isEmpty(sb)) {
                return C0224.f694;
            }
            String sb2 = sb.toString();
            return sb2.endsWith(";") ? sb2.substring(0, sb2.length() - 1) : sb2;
        } catch (Exception unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʼ */
    public static String m2175(Context context, int i) {
        try {
            return i == 1 ? m2181(b.t().e()) : m2181(b.t().a());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʼ */
    public static Method m2176(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method m2169 = m2169(cls, str, clsArr);
            try {
                m2169.setAccessible(true);
                return m2169;
            } catch (Throwable unused) {
                return m2169;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: ʼʼ */
    public static String m2177(Context context) {
        try {
            return m2181(b.t().d());
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʽ */
    public static String m2178() {
        Locale locale = Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault();
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    /* renamed from: ʽ */
    public static String m2179(Context context) {
        try {
            return m2181(b.t().c());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʽ */
    public static String m2180(Context context, int i) {
        return C0224.f696;
    }

    /* renamed from: ʽ */
    public static String m2181(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("errorCode");
            return i == 0 ? jSONObject.getString("value") : i == 3 ? C0224.f694 : i == 1 ? C0224.f690 : C0224.f696;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʽʽ */
    public static String m2182(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            PackageManager packageManager = context.getPackageManager();
            String[] strArr = {"android.hardware.camera", "android.hardware.camera.autofocus", "android.hardware.camera.flash", "android.hardware.location", "android.hardware.location.gps", "android.hardware.location.network", "android.hardware.microphone", "android.hardware.sensor.compass", "android.hardware.sensor.accelerometer", "android.hardware.sensor.light", "android.hardware.sensor.proximity", "android.hardware.telephony", "android.hardware.telephony.cdma", "android.hardware.telephony.gsm", "android.hardware.touchscreen", "android.hardware.touchscreen.multitouch", "android.hardware.touchscreen.multitouch.distinct", "android.hardware.camera.front", "android.hardware.wifi", "android.hardware.bluetooth", "android.hardware.nfc", "android.hardware.fingerprint", "android.hardware.biometrics.face", "android.hardware.screen.portrait", "android.hardware.screen.landscape", "android.hardware.faketouch", "android.hardware.audio.output"};
            for (int i = 0; i < 27; i++) {
                sb.append(packageManager.hasSystemFeature(strArr[i]) ? "1" : "0");
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* renamed from: ʾ */
    public static String m2183() {
        try {
            return m2181(b.t().m());
        } catch (Throwable unused) {
            return C0224.f694;
        }
    }

    /* renamed from: ʾ */
    public static String m2184(Context context, int i) {
        try {
            return i == 1 ? m2181(b.t().e()) : m2181(b.t().a());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʾ */
    public static JSONObject m2185(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = WeaponHI.sUserId;
            String m2196 = m2196();
            String str2 = WeaponHI.sChannel;
            String m2194 = m2194();
            String m2200 = m2200();
            String str3 = "";
            jSONObject.put("userId", TextUtils.isEmpty(str) ? str3 : URLEncoder.encode(str, "UTF-8"));
            jSONObject.put("platform", TextUtils.isEmpty(m2196) ? str3 : URLEncoder.encode(m2196, "UTF-8"));
            jSONObject.put("channel", TextUtils.isEmpty(str2) ? str3 : URLEncoder.encode(str2, "UTF-8"));
            try {
                if (C0145.m1703(context).m1722("a1_p_s_p_s")) {
                    jSONObject.put("mod", TextUtils.isEmpty(m2194) ? str3 : URLEncoder.encode(m2194, "UTF-8"));
                    if (!TextUtils.isEmpty(m2200)) {
                        str3 = URLEncoder.encode(m2200, "UTF-8");
                    }
                } else {
                    jSONObject.put("mod", str3);
                }
                jSONObject.put("sysver", str3);
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001c, code lost:
        if (android.provider.Settings.Secure.getInt(r4.getContentResolver(), "adb_enabled", 0) > 0) goto L9;
     */
    /* renamed from: ʾʾ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2186(Context context) {
        boolean z = false;
        if (Build.VERSION.SDK_INT > 16) {
            if (Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0) {
                z = true;
            }
            return z;
        }
        return z;
    }

    /* renamed from: ʿ */
    public static double m2187() {
        try {
            String m2181 = m2181(b.t().o());
            if (!TextUtils.isEmpty(m2181) && !m2181.startsWith("RISK")) {
                return new JSONObject(m2181).getDouble("latitude");
            }
            return -1.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    /* renamed from: ʿ */
    public static String m2188(Context context) {
        return C0224.f694;
    }

    /* renamed from: ʿʿ */
    public static boolean m2189(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ˆ */
    public static double m2190() {
        try {
            String m2181 = m2181(b.t().o());
            if (!TextUtils.isEmpty(m2181) && !m2181.startsWith("RISK")) {
                return new JSONObject(m2181).getDouble("longitude");
            }
            return -1.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    /* renamed from: ˆ */
    public static String m2191(Context context) {
        return C0224.f696;
    }

    /* renamed from: ˈ */
    public static String m2192() {
        try {
            return m2181(b.t().d());
        } catch (Throwable unused) {
            return C0224.f694;
        }
    }

    /* renamed from: ˈ */
    public static String m2193(Context context) {
        try {
            boolean z = C0077.m1493(context, "android.permission.BLUETOOTH") == 0;
            if (Build.VERSION.SDK_INT < 23) {
                return z ? m2191(context) : C0224.f690;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
            return !TextUtils.isEmpty(string) ? string : z ? m2188(context) : C0224.f690;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˉ */
    public static String m2194() {
        return Build.MANUFACTURER + "(" + Build.MODEL + ")";
    }

    /* renamed from: ˉ */
    public static String m2195(Context context) {
        Iterator<String> keys;
        try {
            StringBuilder sb = new StringBuilder();
            JSONObject m2185 = m2185(context);
            if (m2185 != null && (keys = m2185.keys()) != null) {
                String str = "";
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = m2185.getString(next);
                    sb.append(str);
                    sb.append(next);
                    sb.append("=");
                    sb.append(string);
                    str = ";";
                }
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: ˊ */
    public static String m2196() {
        return "ANDROID_PHONE";
    }

    /* renamed from: ˊ */
    public static String m2197(Context context) {
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) != 1) {
                return C0224.f698;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            return TextUtils.isEmpty(string) ? C0224.f694 : string;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˋ */
    public static String m2198() {
        try {
            String m2181 = m2181(b.t().k());
            if (TextUtils.isEmpty(m2181) || m2181.startsWith("RISK")) {
                return m2181;
            }
            JSONObject jSONObject = new JSONObject(m2181);
            return jSONObject.getString("cellId") + ", " + jSONObject.getString("lac");
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˋ */
    public static String m2199(Context context) {
        try {
            return m2181(b.t().a());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˎ */
    public static String m2200() {
        return "ANDROID_" + Build.VERSION.RELEASE;
    }

    /* renamed from: ˎ */
    public static String m2201(Context context) {
        return C0224.f696;
    }

    /* renamed from: ˏ */
    public static String m2202(Context context) {
        StringBuilder sb;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        StringBuilder sb2 = null;
        if (accessibilityManager == null) {
            return null;
        }
        try {
            if (!accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) == null || enabledAccessibilityServiceList.size() <= 0) {
                sb = null;
            } else {
                sb = new StringBuilder();
                try {
                    for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                        String m2166 = m2166(accessibilityServiceInfo);
                        if (sb.indexOf(m2166) == -1) {
                            sb.append(m2166);
                            sb.append("|");
                        }
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        if (sb == null) {
            return null;
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '|') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb2 = sb;
        return sb2.toString();
    }

    /* renamed from: ˏ */
    public static JSONArray m2203() {
        try {
            String m2181 = m2181(b.t().n());
            if (!TextUtils.isEmpty(m2181) && !m2181.startsWith("RISK")) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray(m2181);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("1", jSONArray2.getJSONObject(i).getString("ssid"));
                    jSONObject.put("2", jSONArray2.getJSONObject(i).getString("bssid"));
                    jSONArray.put(jSONObject);
                }
                return jSONArray;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ˑ */
    public static String m2204(Context context) {
        try {
            return (String) context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(context.getPackageManager());
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: י */
    public static String m2205(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ـ */
    public static String m2206(Context context) {
        try {
            return context.getPackageName();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ٴ */
    public static String m2207(Context context) {
        try {
            return m2181(b.t().h());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᐧ */
    public static String m2208(Context context) {
        try {
            return m2181(b.t().a());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᐧᐧ */
    public static String m2209(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.name;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ᴵ */
    public static String m2210(Context context) {
        try {
            return m2181(b.t().a());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᴵᴵ */
    public static String m2211(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(TTDownloadField.TT_ACTIVITY);
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return C0224.f692;
            }
            JSONArray jSONArray = new JSONArray();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null) {
                    jSONArray.put(runningAppProcessInfo.processName);
                }
            }
            String jSONArray2 = jSONArray.toString();
            return TextUtils.isEmpty(jSONArray2) ? C0224.f694 : jSONArray2;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᵎ */
    public static String m2212(Context context) {
        try {
            return m2181(b.t().g());
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᵔ */
    public static String m2213(Context context) {
        List<InputMethodInfo> enabledInputMethodList;
        ActivityInfo activityInfo;
        String str = "";
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
                if (string == null) {
                    string = "null";
                }
                String str2 = str + "1=" + string + ";";
                InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
                if (inputMethodManager != null && (enabledInputMethodList = inputMethodManager.getEnabledInputMethodList()) != null) {
                    String str3 = str2 + "2=";
                    int i = -1;
                    for (InputMethodInfo inputMethodInfo : enabledInputMethodList) {
                        String packageName = inputMethodInfo.getPackageName();
                        if (packageName == null) {
                            packageName = "null";
                        }
                        String settingsActivity = inputMethodInfo.getSettingsActivity();
                        if (settingsActivity == null) {
                            settingsActivity = "null";
                        }
                        if (packageManager != null) {
                            try {
                                if (!packageName.equals("null") && !settingsActivity.equals("null") && (activityInfo = packageManager.getActivityInfo(new ComponentName(packageName, settingsActivity), 0)) != null) {
                                    i = activityInfo.launchMode;
                                }
                            } catch (Exception unused) {
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(str3);
                        sb.append(packageName);
                        sb.append("-");
                        sb.append(settingsActivity);
                        sb.append("-");
                        sb.append(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i)));
                        sb.append(";");
                        str3 = sb.toString();
                    }
                    return str3;
                }
                str = str2;
            } catch (Throwable unused2) {
                return str;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* renamed from: ᵢ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m2214(Context context) {
        StringBuilder sb;
        List<AccessibilityServiceInfo> installedAccessibilityServiceList;
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager == null) {
            return null;
        }
        try {
            installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList();
        } catch (Exception unused) {
        }
        if (installedAccessibilityServiceList != null && installedAccessibilityServiceList.size() > 0) {
            sb = new StringBuilder();
            try {
                for (AccessibilityServiceInfo accessibilityServiceInfo : installedAccessibilityServiceList) {
                    String m2166 = m2166(accessibilityServiceInfo);
                    if (sb.indexOf(m2166) == -1) {
                        sb.append(m2166);
                        sb.append("|");
                    }
                }
            } catch (Exception unused2) {
            }
            if (sb != null) {
                return null;
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }
        sb = null;
        if (sb != null) {
        }
    }

    /* renamed from: ⁱ */
    public static String m2215(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.firstInstallTime);
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: ﹳ */
    public static int m2216(Context context) {
        return -2;
    }

    /* renamed from: ﹶ */
    public static String m2217(Context context) {
        try {
            return m2181(b.t().b());
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ﾞ */
    public static String m2218(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            String[] strArr = {"android.permission.INTERNET", C0077.f45, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_CONTACTS", "android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.BLUETOOTH", "android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"};
            for (int i = 0; i < 11; i++) {
                sb.append(C0077.m1493(context, strArr[i]) == 0 ? "1" : "0");
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* renamed from: ﾞﾞ */
    public static int m2219(Context context) {
        try {
            String m2181 = m2181(b.t().i());
            if (!TextUtils.isEmpty(m2181) && !m2181.startsWith("RISK")) {
                return Integer.parseInt(m2181);
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }
}
