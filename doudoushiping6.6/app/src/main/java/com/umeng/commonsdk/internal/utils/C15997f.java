package com.umeng.commonsdk.internal.utils;

import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.framework.C15971b;
import com.umeng.commonsdk.internal.C15988d;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.f */
/* loaded from: classes3.dex */
public class C15997f {

    /* renamed from: com.umeng.commonsdk.internal.utils.f$a */
    /* loaded from: classes5.dex */
    public static class C15998a {

        /* renamed from: a */
        public String f49642a;

        /* renamed from: b */
        public String f49643b;
    }

    /* renamed from: com.umeng.commonsdk.internal.utils.f$b */
    /* loaded from: classes5.dex */
    public static class C15999b {

        /* renamed from: a */
        public String f49644a = null;

        /* renamed from: b */
        public int f49645b = -1;

        /* renamed from: c */
        public String f49646c = null;
    }

    /* renamed from: com.umeng.commonsdk.internal.utils.f$c */
    /* loaded from: classes5.dex */
    public static class C16000c {

        /* renamed from: a */
        public int f49647a;

        /* renamed from: b */
        public String f49648b;

        /* renamed from: c */
        public String f49649c;

        /* renamed from: d */
        public int f49650d;

        /* renamed from: e */
        public int f49651e;

        /* renamed from: f */
        public int f49652f;

        /* renamed from: g */
        public int f49653g;

        /* renamed from: h */
        public String f49654h;

        /* renamed from: i */
        public int f49655i;

        /* renamed from: j */
        public int f49656j;

        /* renamed from: k */
        public int f49657k;

        /* renamed from: l */
        public long f49658l;
    }

    /* renamed from: r */
    public static String m24544r(Context context) {
        if (context == null) {
        }
        return null;
    }

    /* renamed from: s */
    public static String m24543s(Context context) {
        return null;
    }

    /* renamed from: a */
    public static long m24574a(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            C16030ag.m24421a(context, e);
            C16138j.m23879e("getAppFirstInstallTime" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: b */
    public static long m24571b(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e) {
            C16030ag.m24421a(context, e);
            C16138j.m23879e("getAppLastUpdateTime:" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: c */
    public static String m24568c(Context context, String str) {
        try {
            return context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            C16138j.m23879e("getAppInstaller:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static int m24565d(Context context, String str) {
        if (context == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(str, 0).applicationInfo;
            if (applicationInfo != null) {
                return applicationInfo.uid;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            C16030ag.m24421a(context, e);
            C16138j.m23879e("getAppUid:" + e.getMessage());
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m24577a() {
        return C16011l.m24509a();
    }

    /* renamed from: b */
    public static String m24573b() {
        return new SimpleDateFormat().format(new Date());
    }

    /* renamed from: a */
    public static float m24575a(Context context) {
        if (context == null) {
            return 0.0f;
        }
        Configuration configuration = new Configuration();
        try {
            configuration.updateFrom(context.getResources().getConfiguration());
            return configuration.fontScale;
        } catch (Exception e) {
            C16138j.m23879e("getFontSize:" + e.getMessage());
            return 0.0f;
        }
    }

    /* renamed from: b */
    public static List<ScanResult> m24572b(Context context) {
        WifiManager wifiManager;
        List<ScanResult> list = null;
        if (context == null || (wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI)) == null) {
            return null;
        }
        if (!C16113b.m24025a(context, "android.permission.ACCESS_WIFI_STATE") || (list = wifiManager.getScanResults()) == null || list.size() == 0) {
        }
        return list;
    }

    /* renamed from: c */
    public static WifiInfo m24569c(Context context) {
        WifiManager wifiManager;
        if (context == null || !C16113b.m24025a(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI)) == null) {
            return null;
        }
        return wifiManager.getConnectionInfo();
    }

    /* renamed from: d */
    public static void m24566d(Context context) {
        WifiInfo c;
        if (context != null && (c = m24569c(context)) != null) {
            C16000c cVar = new C16000c();
            cVar.f49647a = c.describeContents();
            cVar.f49648b = c.getBSSID();
            cVar.f49649c = c.getSSID();
            if (Build.VERSION.SDK_INT >= 21) {
                cVar.f49650d = c.getFrequency();
            } else {
                cVar.f49650d = -1;
            }
            boolean z = true;
            if (c.getHiddenSSID()) {
                cVar.f49651e = 1;
            } else {
                cVar.f49651e = 0;
            }
            cVar.f49652f = c.getIpAddress();
            cVar.f49653g = c.getLinkSpeed();
            cVar.f49654h = C16113b.m23993s(context);
            cVar.f49655i = c.getNetworkId();
            cVar.f49656j = c.getRssi();
            cVar.f49657k = m24558g(context);
            cVar.f49658l = System.currentTimeMillis();
            if (c != null) {
                try {
                    JSONArray b = C16009j.m24517b(context);
                    if (b != null && b.length() > 0) {
                        for (int i = 0; i < b.length(); i++) {
                            String optString = b.optJSONObject(i).optString("ssid", null);
                            if (optString != null && optString.equals(cVar.f49649c)) {
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                        C16009j.m24520a(context, cVar);
                    }
                } catch (Exception e) {
                    C16138j.m23879e("wifiChange:" + e.getMessage());
                }
            }
        }
    }

    /* renamed from: e */
    public static JSONArray m24563e(Context context) {
        if (context == null) {
            return null;
        }
        return C16009j.m24517b(context);
    }

    /* renamed from: f */
    public static void m24560f(Context context) {
        if (context != null) {
            C16009j.m24516c(context);
        }
    }

    /* renamed from: g */
    public static int m24558g(Context context) {
        WifiManager wifiManager;
        if (context == null || !C16113b.m24025a(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI)) == null) {
            return -1;
        }
        return wifiManager.getWifiState();
    }

    /* renamed from: h */
    public static int m24556h(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: i */
    public static int m24554i(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    /* renamed from: j */
    public static DisplayMetrics m24552j(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getDisplayMetrics();
    }

    /* renamed from: j */
    private static boolean m24553j() {
        String externalStorageState = Environment.getExternalStorageState();
        return "mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState);
    }

    /* renamed from: c */
    public static long m24570c() {
        if (!m24553j() || Build.VERSION.SDK_INT < 9) {
            return 0L;
        }
        return Environment.getExternalStorageDirectory().getFreeSpace();
    }

    /* renamed from: d */
    public static long m24567d() {
        if (!m24553j() || Build.VERSION.SDK_INT < 9) {
            return 0L;
        }
        return Environment.getExternalStorageDirectory().getTotalSpace();
    }

    /* renamed from: e */
    public static String m24564e() {
        return C16010k.m24512a("df");
    }

    /* renamed from: k */
    public static String m24551k(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || !C16113b.m24025a(context, "android.permission.READ_PHONE_STATE") || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getSubscriberId();
    }

    /* renamed from: l */
    public static String m24550l(Context context) {
        if (context == null) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (!C16113b.m24025a(context, "android.permission.READ_PHONE_STATE") || telephonyManager == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return telephonyManager.getDeviceId();
        }
        try {
            String t = m24542t(context);
            try {
                if (TextUtils.isEmpty(t)) {
                    t = telephonyManager.getDeviceId();
                }
            } catch (Throwable unused) {
            }
            return t;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: t */
    private static String m24542t(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Object invoke = Class.forName("android.telephony.TelephonyManager").getMethod("getMeid", new Class[0]).invoke(null, new Object[0]);
            if (invoke == null || !(invoke instanceof String)) {
                return null;
            }
            return (String) invoke;
        } catch (Exception e) {
            C16138j.m23879e("meid:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: m */
    public static List<InputMethodInfo> m24549m(Context context) {
        if (context == null) {
            return null;
        }
        return ((InputMethodManager) context.getSystemService("input_method")).getInputMethodList();
    }

    /* renamed from: n */
    public static void m24548n(Context context) {
        if (context != null) {
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                C15999b bVar = new C15999b();
                if (C16113b.m24025a(context, "android.permission.BLUETOOTH") && defaultAdapter.isEnabled()) {
                    bVar.f49645b = defaultAdapter.getState();
                    if (Build.VERSION.SDK_INT < 23) {
                        bVar.f49644a = defaultAdapter.getAddress();
                    } else {
                        bVar.f49644a = m24576a(defaultAdapter);
                    }
                    bVar.f49646c = defaultAdapter.getName();
                    C15971b.m24681a(context, 32773, C15988d.m24619a(context).m24620a(), bVar);
                }
            } catch (Exception e) {
                C16138j.m23879e("startBluethInfo:" + e.getMessage());
            }
        }
    }

    /* renamed from: o */
    public static JSONObject m24547o(Context context) {
        if (context == null) {
            return null;
        }
        return C16009j.m24521a(context);
    }

    /* renamed from: a */
    private static String m24576a(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter == null) {
            return null;
        }
        Class<?> cls = bluetoothAdapter.getClass();
        try {
            Class<?> cls2 = Class.forName("android.bluetooth.IBluetooth");
            Field declaredField = cls.getDeclaredField("mService");
            declaredField.setAccessible(true);
            Method method = cls2.getMethod("getAddress", new Class[0]);
            method.setAccessible(true);
            return (String) method.invoke(declaredField.get(bluetoothAdapter), new Object[0]);
        } catch (Exception unused) {
            return bluetoothAdapter.getAddress();
        }
    }

    /* renamed from: p */
    public static List<C15998a> m24546p(Context context) {
        String[] list;
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(Environment.getExternalStorageDirectory() + "/Android/data/");
            if (file.isDirectory() && (list = file.list()) != null && list.length > 0) {
                for (String str : list) {
                    if (str != null && !str.startsWith(".")) {
                        C15998a aVar = new C15998a();
                        aVar.f49642a = str;
                        aVar.f49643b = m24562e(context, str);
                        arrayList.add(aVar);
                    }
                }
            }
        } catch (Exception e) {
            C16138j.m23879e("getAppList:" + e.getMessage());
        }
        return arrayList;
    }

    /* renamed from: e */
    private static String m24562e(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                return (String) applicationInfo.loadLabel(context.getPackageManager());
            }
            return null;
        } catch (Exception e) {
            C16138j.m23879e("getLabel:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: q */
    public static ActivityManager.MemoryInfo m24545q(Context context) {
        if (context == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: f */
    public static long m24561f() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* renamed from: g */
    public static String m24559g() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String obj = declaredMethod.invoke(null, "net.hostname").toString();
            return (obj == null || obj.equalsIgnoreCase("")) ? obj : C16114c.m23976b(obj);
        } catch (Exception e) {
            C16138j.m23879e("getHostName:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    public static long m24557h() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSize() * statFs.getBlockCount();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: i */
    public static long m24555i() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSize() * statFs.getAvailableBlocks();
        } catch (Exception unused) {
            return 0L;
        }
    }
}
