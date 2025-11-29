package com.umeng.commonsdk.internal.utils;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.json.JSONArray;

/* renamed from: com.umeng.commonsdk.internal.utils.a */
/* loaded from: classes2.dex */
public class ApplicationLayerUtil {

    /* compiled from: ApplicationLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$a */
    /* loaded from: classes2.dex */
    public static class C5011a {
    }

    /* compiled from: ApplicationLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$b */
    /* loaded from: classes2.dex */
    public static class C5012b {

        /* renamed from: a */
        public String f34451a = null;

        /* renamed from: b */
        public int f34452b = -1;

        /* renamed from: c */
        public String f34453c = null;
    }

    /* compiled from: ApplicationLayerUtil.java */
    /* renamed from: com.umeng.commonsdk.internal.utils.a$c */
    /* loaded from: classes2.dex */
    public static class C5013c {

        /* renamed from: a */
        public int f34454a;

        /* renamed from: b */
        public String f34455b;

        /* renamed from: c */
        public String f34456c;

        /* renamed from: d */
        public int f34457d;

        /* renamed from: e */
        public int f34458e;

        /* renamed from: f */
        public int f34459f;

        /* renamed from: g */
        public int f34460g;

        /* renamed from: h */
        public String f34461h;

        /* renamed from: i */
        public int f34462i;

        /* renamed from: j */
        public int f34463j;

        /* renamed from: k */
        public int f34464k;

        /* renamed from: l */
        public long f34465l;
    }

    /* renamed from: a */
    public static WifiInfo m7007a(Context context) {
        WifiManager wifiManager;
        if (context == null || !DeviceConfig.m6683a(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) {
            return null;
        }
        return wifiManager.getConnectionInfo();
    }

    /* renamed from: b */
    public static void m7006b(Context context) {
        WifiInfo a;
        if (context != null && (a = m7007a(context)) != null) {
            C5013c cVar = new C5013c();
            cVar.f34454a = a.describeContents();
            cVar.f34455b = a.getBSSID();
            cVar.f34456c = a.getSSID();
            if (Build.VERSION.SDK_INT >= 21) {
                cVar.f34457d = a.getFrequency();
            } else {
                cVar.f34457d = -1;
            }
            boolean z = true;
            if (a.getHiddenSSID()) {
                cVar.f34458e = 1;
            } else {
                cVar.f34458e = 0;
            }
            cVar.f34459f = a.getIpAddress();
            cVar.f34460g = a.getLinkSpeed();
            cVar.f34461h = DeviceConfig.m6651t(context);
            cVar.f34462i = a.getNetworkId();
            cVar.f34463j = a.getRssi();
            cVar.f34464k = m7005c(context);
            cVar.f34465l = System.currentTimeMillis();
            if (a != null) {
                try {
                    JSONArray a2 = InfoPreference.m6988a(context);
                    if (a2 != null && a2.length() > 0) {
                        for (int i = 0; i < a2.length(); i++) {
                            String optString = a2.optJSONObject(i).optString("ssid", null);
                            if (optString != null && optString.equals(cVar.f34456c)) {
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                        InfoPreference.m6987a(context, cVar);
                    }
                } catch (Exception e) {
                    ULog.m6603b("wifiChange:" + e.getMessage());
                }
            }
        }
    }

    /* renamed from: c */
    public static int m7005c(Context context) {
        WifiManager wifiManager;
        if (context == null || !DeviceConfig.m6683a(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getSystemService("wifi")) == null) {
            return -1;
        }
        return wifiManager.getWifiState();
    }

    /* renamed from: d */
    public static String m7004d(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || !DeviceConfig.m6683a(context, "android.permission.READ_PHONE_STATE") || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return null;
        }
        return telephonyManager.getSubscriberId();
    }

    /* renamed from: e */
    public static String m7003e(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null || !DeviceConfig.m6683a(context, "android.permission.READ_PHONE_STATE") || telephonyManager == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return telephonyManager.getDeviceId();
        }
        try {
            String g = m7001g(context);
            try {
                if (TextUtils.isEmpty(g)) {
                    g = telephonyManager.getDeviceId();
                }
            } catch (Throwable unused) {
            }
            return g;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: f */
    public static void m7002f(Context context) {
        if (context != null) {
            try {
                if (DeviceConfig.m6683a(context, "android.permission.BLUETOOTH")) {
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    C5012b bVar = new C5012b();
                    if (defaultAdapter.isEnabled()) {
                        bVar.f34452b = defaultAdapter.getState();
                        if (Build.VERSION.SDK_INT < 23) {
                            bVar.f34451a = defaultAdapter.getAddress();
                        } else {
                            bVar.f34451a = m7008a(defaultAdapter);
                        }
                        bVar.f34453c = defaultAdapter.getName();
                        UMWorkDispatch.m7065a(context, 32773, UMInternalData.m7021a(context).m7022a(), bVar);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: g */
    public static String m7001g(Context context) {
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
            ULog.m6603b("meid:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m7008a(BluetoothAdapter bluetoothAdapter) {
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
}
