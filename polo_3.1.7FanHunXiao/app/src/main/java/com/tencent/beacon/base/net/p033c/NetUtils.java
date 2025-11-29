package com.tencent.beacon.base.net.p033c;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import com.tencent.beacon.p034c.StrategyHolder;
import com.tencent.beacon.pack.RequestPackage;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.beacon.base.net.c.d */
/* loaded from: classes2.dex */
public final class NetUtils {

    /* renamed from: a */
    public static Map<String, String> f9962a;

    /* renamed from: a */
    public static boolean m12777a(Map<String, List<String>> map) {
        if (map == null) {
            return false;
        }
        if (map.containsKey("encrypt-status")) {
            ELog.m12910a("[BeaconNet]", "parse response header fail! cause by svr encrypt error!", new Object[0]);
            return false;
        } else if (!map.containsKey("session_id") || !map.containsKey("max_time")) {
            return true;
        } else {
            List<String> list = map.get("session_id");
            List<String> list2 = map.get("max_time");
            String str = null;
            String str2 = list != null ? list.get(0) : null;
            if (list2 != null) {
                str = list2.get(0);
            }
            if (str2 == null || str == null) {
                return true;
            }
            m12779a(str2, str);
            return true;
        }
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: b */
    public static NetworkInfo m12776b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) BeaconInfo.m13006d().m13008c().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* renamed from: c */
    public static void m12773c(Map<String, String> map) {
        if (map != null) {
            if (map.containsKey("encrypt-status")) {
                ELog.m12910a("[BeaconNet]", "parse response header fail! cause by svr encrypt error!", new Object[0]);
            }
            if (map.containsKey("session_id") && map.containsKey("max_time")) {
                m12779a(map.get("session_id"), map.get("max_time"));
            }
        }
    }

    /* renamed from: d */
    public static boolean m12772d() {
        NetworkInfo b = m12776b();
        return b != null && b.isConnected();
    }

    /* renamed from: b */
    public static String m12775b(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.trim().length() <= 0 || !m12780a(key)) {
                ELog.m12897e("[core] '%s' should be ASCII code in 32-126!", key);
            } else {
                String trim = key.trim();
                sb.append("&");
                sb.append(trim.replace("|", "%7C").replace("&", "%26").replace("=", "%3D"));
                sb.append("=");
                String value = entry.getValue();
                if (value != null) {
                    sb.append(value.trim().replace('\n', ' ').replace('\r', ' ').replace("|", "%7C").replace("&", "%26").replace("=", "%3D"));
                }
            }
        }
        if (sb.length() > 0) {
            return sb.substring(1);
        }
        return "";
    }

    /* renamed from: c */
    public static String m12774c() {
        NetworkInfo b = m12776b();
        if (b == null) {
            return "unknown";
        }
        if (b.getType() == 1) {
            return "wifi";
        }
        String extraInfo = b.getExtraInfo();
        if (extraInfo != null && extraInfo.length() > 64) {
            extraInfo = extraInfo.substring(0, 64);
        }
        return "" + extraInfo;
    }

    /* renamed from: a */
    public static void m12779a(String str, String str2) {
        ELog.m12910a("[BeaconNet]", "update strategy sid: %s, max_time: %s", str, str2);
        StrategyHolder.m12715b().m12716a(str, str2);
    }

    /* renamed from: a */
    public static RequestPackage m12782a(int i, byte[] bArr, Map<String, String> map, String str) {
        BeaconInfo d = BeaconInfo.m13006d();
        DeviceInfo k = DeviceInfo.m12984k();
        RequestPackage requestPackage = new RequestPackage();
        requestPackage.model = Build.MODEL;
        requestPackage.osVersion = k.m12975t();
        requestPackage.platformId = d.m13003g();
        requestPackage.appkey = str;
        requestPackage.appVersion = AppInfo.m13033a();
        requestPackage.sdkId = d.m13002h();
        requestPackage.sdkVersion = d.m13001i();
        requestPackage.cmd = i;
        requestPackage.encryType = (byte) 3;
        requestPackage.zipType = (byte) 2;
        requestPackage.sBuffer = bArr;
        requestPackage.reserved = m12775b(map);
        return requestPackage;
    }

    @Nullable
    /* renamed from: a */
    public static Map<String, String> m12778a(String str, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            int length = key.trim().length();
            if (length <= 0 || !m12780a(key)) {
                i = 0;
                ELog.m12897e("[core] '%s' should be ASCII code in 32-126!", key);
                AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_102, "[event] eventName: " + str + ", key: " + key + " should be ASCII code in 32-126!");
            } else {
                String trim = key.trim();
                if (length > 64) {
                    trim = trim.substring(i, 64);
                    String str2 = "[event] eventName: " + str + ", key: " + trim + " should be less than 64!";
                    AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_102, str2);
                    StrictMode.m12890a(str2);
                }
                String replace = trim.replace("|", "%7C").replace("&", "%26").replace("=", "%3D");
                String value = entry.getValue();
                String trim2 = value == null ? "" : value.trim();
                if (trim2.length() > 10240) {
                    String str3 = "[event] eventName: " + str + ", key: " + replace + "'s value > 10K.";
                    AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_103, str3);
                    StrictMode.m12890a(str3);
                    trim2 = trim2.substring(0, 10240);
                }
                String replace2 = trim2.replace('\n', ' ').replace('\r', ' ').replace("|", "%7C").replace("&", "%26").replace("=", "%3D");
                hashMap.put(replace, replace2);
                i2 += replace.length() + replace2.length();
                i = 0;
            }
        }
        if (i2 <= 46080) {
            return hashMap;
        }
        String str4 = "[event] eventName: " + str + " params > 45K";
        AttaReport.m13056b().m13060a(ConstantUtils.QM_TASK_STATUS_104, str4);
        StrictMode.m12890a(str4);
        return null;
    }

    /* renamed from: a */
    public static boolean m12780a(String str) {
        int length = str.length();
        boolean z = true;
        while (true) {
            length--;
            if (length < 0) {
                return z;
            }
            char charAt = str.charAt(length);
            if (charAt < ' ' || charAt >= 127) {
                z = false;
            }
        }
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m12783a() {
        Map<String, String> map;
        synchronized (NetUtils.class) {
            if (f9962a == null) {
                f9962a = new HashMap(4);
                f9962a.put("wup_version", "3.0");
                f9962a.put("TYPE_COMPRESS", String.valueOf(2));
                f9962a.put("encr_type", "rsapost");
                StrategyHolder b = StrategyHolder.m12715b();
                if (b != null) {
                    f9962a.put("bea_key", b.m12712d());
                }
            }
            map = f9962a;
        }
        return map;
    }

    /* renamed from: a */
    public static void m12781a(long j, String str) {
        ELog.m12910a("[BeaconNet]", "fixBeaconInfo, serverTime: " + j + ",ip: " + str, new Object[0]);
        BeaconInfo d = BeaconInfo.m13006d();
        d.m13009b(str);
        d.m13015a(j - new Date().getTime());
    }
}
