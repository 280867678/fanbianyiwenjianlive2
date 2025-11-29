package com.tencent.beacon.base.net.c;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.a.c.b;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.c.g;
import com.tencent.beacon.pack.RequestPackage;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: NetUtils.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, String> f6052a;

    public static boolean a(Map<String, List<String>> map) {
        if (map == null) {
            return false;
        }
        if (map.containsKey("encrypt-status")) {
            c.a("[BeaconNet]", "parse response header fail! cause by svr encrypt error!", new Object[0]);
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
            a(str2, str);
            return true;
        }
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    public static NetworkInfo b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.beacon.a.c.c.d().c().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    public static void c(Map<String, String> map) {
        if (map != null) {
            if (map.containsKey("encrypt-status")) {
                c.a("[BeaconNet]", "parse response header fail! cause by svr encrypt error!", new Object[0]);
            }
            if (map.containsKey("session_id") && map.containsKey("max_time")) {
                a(map.get("session_id"), map.get("max_time"));
            }
        }
    }

    public static boolean d() {
        NetworkInfo b2 = b();
        return b2 != null && b2.isConnected();
    }

    public static String b(Map<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.trim().length() <= 0 || !a(key)) {
                c.e("[core] '%s' should be ASCII code in 32-126!", key);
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

    public static String c() {
        NetworkInfo b2 = b();
        if (b2 == null) {
            return "unknown";
        }
        if (b2.getType() == 1) {
            return "wifi";
        }
        String extraInfo = b2.getExtraInfo();
        if (extraInfo != null && extraInfo.length() > 64) {
            extraInfo = extraInfo.substring(0, 64);
        }
        return "" + extraInfo;
    }

    public static void a(String str, String str2) {
        c.a("[BeaconNet]", "update strategy sid: %s, max_time: %s", str, str2);
        g.b().a(str, str2);
    }

    public static RequestPackage a(int i2, byte[] bArr, Map<String, String> map, String str) {
        com.tencent.beacon.a.c.c d2 = com.tencent.beacon.a.c.c.d();
        e k = e.k();
        RequestPackage requestPackage = new RequestPackage();
        requestPackage.model = Build.MODEL;
        requestPackage.osVersion = k.t();
        requestPackage.platformId = d2.g();
        requestPackage.appkey = str;
        requestPackage.appVersion = b.a();
        requestPackage.sdkId = d2.h();
        requestPackage.sdkVersion = d2.i();
        requestPackage.cmd = i2;
        requestPackage.encryType = (byte) 3;
        requestPackage.zipType = (byte) 2;
        requestPackage.sBuffer = bArr;
        requestPackage.reserved = b(map);
        return requestPackage;
    }

    @Nullable
    public static Map<String, String> a(String str, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int i2 = 0;
        int i3 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            int length = key.trim().length();
            if (length <= 0 || !a(key)) {
                i2 = 0;
                c.e("[core] '%s' should be ASCII code in 32-126!", key);
                com.tencent.beacon.a.b.d.b().a(ConstantUtils.QM_TASK_STATUS_102, "[event] eventName: " + str + ", key: " + key + " should be ASCII code in 32-126!");
            } else {
                String trim = key.trim();
                if (length > 64) {
                    trim = trim.substring(i2, 64);
                    String str2 = "[event] eventName: " + str + ", key: " + trim + " should be less than 64!";
                    com.tencent.beacon.a.b.d.b().a(ConstantUtils.QM_TASK_STATUS_102, str2);
                    com.tencent.beacon.a.e.e.a(str2);
                }
                String replace = trim.replace("|", "%7C").replace("&", "%26").replace("=", "%3D");
                String value = entry.getValue();
                String trim2 = value == null ? "" : value.trim();
                if (trim2.length() > 10240) {
                    String str3 = "[event] eventName: " + str + ", key: " + replace + "'s value > 10K.";
                    com.tencent.beacon.a.b.d.b().a(ConstantUtils.QM_TASK_STATUS_103, str3);
                    com.tencent.beacon.a.e.e.a(str3);
                    trim2 = trim2.substring(0, 10240);
                }
                String replace2 = trim2.replace('\n', ' ').replace('\r', ' ').replace("|", "%7C").replace("&", "%26").replace("=", "%3D");
                hashMap.put(replace, replace2);
                i3 += replace.length() + replace2.length();
                i2 = 0;
            }
        }
        if (i3 <= 46080) {
            return hashMap;
        }
        String str4 = "[event] eventName: " + str + " params > 45K";
        com.tencent.beacon.a.b.d.b().a(ConstantUtils.QM_TASK_STATUS_104, str4);
        com.tencent.beacon.a.e.e.a(str4);
        return null;
    }

    public static boolean a(String str) {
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

    public static synchronized Map<String, String> a() {
        Map<String, String> map;
        synchronized (d.class) {
            if (f6052a == null) {
                f6052a = new HashMap(4);
                f6052a.put("wup_version", "3.0");
                f6052a.put("TYPE_COMPRESS", String.valueOf(2));
                f6052a.put("encr_type", "rsapost");
                g b2 = g.b();
                if (b2 != null) {
                    f6052a.put("bea_key", b2.d());
                }
            }
            map = f6052a;
        }
        return map;
    }

    public static void a(long j, String str) {
        c.a("[BeaconNet]", "fixBeaconInfo, serverTime: " + j + ",ip: " + str, new Object[0]);
        com.tencent.beacon.a.c.c d2 = com.tencent.beacon.a.c.c.d();
        d2.b(str);
        d2.a(j - new Date().getTime());
    }
}
