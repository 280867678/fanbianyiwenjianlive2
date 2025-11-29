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
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.internal.utils.a */
/* loaded from: classes.dex */
public class ApplicationLayerUtil {

    /* compiled from: ApplicationLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$a */
    /* loaded from: classes.dex */
    public static class C0676a {

        /* renamed from: a */
        public String f4089a;

        /* renamed from: b */
        public String f4090b;
    }

    /* compiled from: ApplicationLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$b */
    /* loaded from: classes.dex */
    public static class C0677b {

        /* renamed from: a */
        public String f4091a = null;

        /* renamed from: b */
        public int f4092b = -1;

        /* renamed from: c */
        public String f4093c = null;
    }

    /* compiled from: ApplicationLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$c */
    /* loaded from: classes.dex */
    public static class C0678c {

        /* renamed from: a */
        public int f4094a;

        /* renamed from: b */
        public String f4095b;

        /* renamed from: c */
        public String f4096c;

        /* renamed from: d */
        public int f4097d;

        /* renamed from: e */
        public int f4098e;

        /* renamed from: f */
        public int f4099f;

        /* renamed from: g */
        public int f4100g;

        /* renamed from: h */
        public String f4101h;

        /* renamed from: i */
        public int f4102i;

        /* renamed from: j */
        public int f4103j;

        /* renamed from: k */
        public int f4104k;

        /* renamed from: l */
        public long f4105l;
    }

    /* renamed from: a */
    public static long m10902a(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m10334e("getAppFirstInstallTime" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: b */
    public static long m10899b(Context context, String str) {
        if (context == null) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m10334e("getAppLastUpdateTime:" + e.getMessage());
            return 0L;
        }
    }

    /* renamed from: c */
    public static String m10896c(Context context, String str) {
        try {
            return context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception e) {
            UMCrashManager.reportCrash(context, e);
            ULog.m10334e("getAppInstaller:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static int m10893d(Context context, String str) {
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
            UMCrashManager.reportCrash(context, e);
            ULog.m10334e("getAppUid:" + e.getMessage());
            return 0;
        }
    }

    /* renamed from: e */
    public static JSONArray m10891e(Context context) {
        if (context == null) {
            return null;
        }
        return InfoPreference.m10844b(context);
    }

    /* renamed from: f */
    public static void m10888f(Context context) {
        if (context != null) {
            InfoPreference.m10843c(context);
        }
    }

    /* renamed from: g */
    public static int m10886g(Context context) {
        WifiManager wifiManager;
        if (context == null || !DeviceConfig.checkPermission(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) {
            return -1;
        }
        return wifiManager.getWifiState();
    }

    /* renamed from: h */
    public static int m10884h(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: i */
    public static int m10882i(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    /* renamed from: j */
    public static DisplayMetrics m10880j(Context context) {
        if (context == null) {
            return null;
        }
        return context.getResources().getDisplayMetrics();
    }

    /* renamed from: k */
    public static String m10879k(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || !DeviceConfig.checkPermission(context, "android.permission.READ_PHONE_STATE") || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getSubscriberId();
    }

    /* renamed from: l */
    public static String m10878l(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null || !DeviceConfig.checkPermission(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        try {
            String t = m10870t(context);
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

    /* renamed from: m */
    public static List<InputMethodInfo> m10877m(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return null;
        }
        return inputMethodManager.getInputMethodList();
    }

    /* renamed from: n */
    public static void m10876n(Context context) {
        if (context != null) {
            try {
                if (DeviceConfig.checkPermission(context, "android.permission.BLUETOOTH")) {
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    C0677b bVar = new C0677b();
                    if (defaultAdapter.isEnabled()) {
                        bVar.f4092b = defaultAdapter.getState();
                        bVar.f4091a = m10904a(defaultAdapter);
                        bVar.f4093c = defaultAdapter.getName();
                        UMWorkDispatch.sendEvent(context, UMInternalConfig.f4070i, UMInternalData.m10932a(context).m10933a(), bVar);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: o */
    public static JSONObject m10875o(Context context) {
        if (context == null) {
            return null;
        }
        return InfoPreference.m10848a(context);
    }

    /* renamed from: p */
    public static List<C0676a> m10874p(Context context) {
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
                        C0676a aVar = new C0676a();
                        aVar.f4089a = str;
                        aVar.f4090b = m10890e(context, str);
                        arrayList.add(aVar);
                    }
                }
            }
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("getAppList:");
            T.append(e.getMessage());
            ULog.m10334e(T.toString());
        }
        return arrayList;
    }

    /* renamed from: q */
    public static ActivityManager.MemoryInfo m10873q(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /* renamed from: r */
    public static String m10872r(Context context) {
        if (context == null) {
        }
        return null;
    }

    /* renamed from: s */
    public static String m10871s(Context context) {
        return null;
    }

    /* renamed from: t */
    private static String m10870t(Context context) {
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
            StringBuilder T = outline.m3646T("meid:");
            T.append(e.getMessage());
            ULog.m10334e(T.toString());
            return null;
        }
    }

    /* renamed from: e */
    public static String m10892e() {
        return ProcessUtil.m10839a("df");
    }

    /* renamed from: f */
    public static long m10889f() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* renamed from: j */
    private static boolean m10881j() {
        String externalStorageState = Environment.getExternalStorageState();
        return "mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState);
    }

    /* renamed from: e */
    private static String m10890e(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            if (applicationInfo != null) {
                return (String) applicationInfo.loadLabel(context.getPackageManager());
            }
            return null;
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("getLabel:");
            T.append(e.getMessage());
            ULog.m10334e(T.toString());
            return null;
        }
    }

    /* renamed from: c */
    public static WifiInfo m10897c(Context context) {
        WifiManager wifiManager;
        if (context == null || !DeviceConfig.checkPermission(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) {
            return null;
        }
        return wifiManager.getConnectionInfo();
    }

    /* renamed from: g */
    public static String m10887g() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            String obj = declaredMethod.invoke(null, "net.hostname").toString();
            return (obj == null || obj.equalsIgnoreCase("")) ? obj : HelperUtils.getUmengMD5(obj);
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("getHostName:");
            T.append(e.getMessage());
            ULog.m10334e(T.toString());
            return null;
        }
    }

    /* renamed from: h */
    public static long m10885h() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSize() * statFs.getBlockCount();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: i */
    public static long m10883i() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSize() * statFs.getAvailableBlocks();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static boolean m10905a() {
        return Root.m10836a();
    }

    /* renamed from: b */
    public static String m10901b() {
        return new SimpleDateFormat().format(new Date());
    }

    /* renamed from: a */
    public static float m10903a(Context context) {
        if (context == null) {
            return 0.0f;
        }
        Configuration configuration = new Configuration();
        try {
            configuration.updateFrom(context.getResources().getConfiguration());
            return configuration.fontScale;
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("getFontSize:");
            T.append(e.getMessage());
            ULog.m10334e(T.toString());
            return 0.0f;
        }
    }

    /* renamed from: d */
    public static void m10894d(Context context) {
        WifiInfo c;
        if (context != null && (c = m10897c(context)) != null) {
            C0678c cVar = new C0678c();
            cVar.f4094a = c.describeContents();
            cVar.f4095b = c.getBSSID();
            cVar.f4096c = c.getSSID();
            cVar.f4097d = c.getFrequency();
            boolean z = true;
            if (c.getHiddenSSID()) {
                cVar.f4098e = 1;
            } else {
                cVar.f4098e = 0;
            }
            cVar.f4099f = c.getIpAddress();
            cVar.f4100g = c.getLinkSpeed();
            cVar.f4101h = DeviceConfig.getMac(context);
            cVar.f4102i = c.getNetworkId();
            cVar.f4103j = c.getRssi();
            cVar.f4104k = m10886g(context);
            cVar.f4105l = System.currentTimeMillis();
            try {
                JSONArray b = InfoPreference.m10844b(context);
                if (b != null && b.length() > 0) {
                    for (int i = 0; i < b.length(); i++) {
                        String optString = b.optJSONObject(i).optString("ssid", null);
                        if (optString != null && optString.equals(cVar.f4096c)) {
                            break;
                        }
                    }
                }
                z = false;
                if (!z) {
                    InfoPreference.m10847a(context, cVar);
                }
            } catch (Exception e) {
                StringBuilder T = outline.m3646T("wifiChange:");
                T.append(e.getMessage());
                ULog.m10334e(T.toString());
            }
        }
    }

    /* renamed from: b */
    public static List<ScanResult> m10900b(Context context) {
        WifiManager wifiManager;
        List<ScanResult> list = null;
        if (context == null || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) {
            return null;
        }
        if (!DeviceConfig.checkPermission(context, "android.permission.ACCESS_WIFI_STATE") || ((!DeviceConfig.checkPermission(context, "android.permission.ACCESS_COARSE_LOCATION") && !DeviceConfig.checkPermission(context, "android.permission.ACCESS_FINE_LOCATION")) || (list = wifiManager.getScanResults()) == null || list.size() != 0)) {
        }
        return list;
    }

    /* renamed from: c */
    public static long m10898c() {
        if (m10881j()) {
            return Environment.getExternalStorageDirectory().getFreeSpace();
        }
        return 0L;
    }

    /* renamed from: a */
    private static String m10904a(BluetoothAdapter bluetoothAdapter) {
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

    /* renamed from: d */
    public static long m10895d() {
        if (m10881j()) {
            return Environment.getExternalStorageDirectory().getTotalSpace();
        }
        return 0L;
    }
}
