package com.tencent.wxop.stat.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.common.r */
/* loaded from: classes5.dex */
public class C13410r {

    /* renamed from: a */
    private static String f46928a = "";

    /* renamed from: a */
    public static String m26199a(Context context) {
        try {
            if (m26197a(context, "android.permission.READ_PHONE_STATE")) {
                String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                if (deviceId != null) {
                    return deviceId;
                }
            } else {
                Log.e(StatConstants.LOG_TAG, "Could not get permission of android.permission.READ_PHONE_STATE");
            }
            return null;
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "get device id error", th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m26196a(String str) {
        if (str == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 8) {
            return str;
        }
        try {
            return new String(C13398f.m26269b(C13400h.m26264a(str.getBytes("UTF-8"), 0)), "UTF-8");
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "decode error", th);
            return str;
        }
    }

    /* renamed from: a */
    public static JSONArray m26198a(Context context, int i) {
        return null;
    }

    /* renamed from: a */
    public static void m26195a(JSONObject jSONObject, String str, String str2) {
        if (str2 != null) {
            try {
                if (str2.length() > 0) {
                    jSONObject.put(str, str2);
                }
            } catch (Throwable th) {
                Log.e(StatConstants.LOG_TAG, "jsonPut error", th);
            }
        }
    }

    /* renamed from: a */
    public static boolean m26197a(Context context, String str) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "checkPermission error", th);
            return false;
        }
    }

    /* renamed from: b */
    public static String m26194b(Context context) {
        if (m26197a(context, "android.permission.ACCESS_WIFI_STATE")) {
            try {
                WifiManager wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
                return wifiManager == null ? "" : wifiManager.getConnectionInfo().getMacAddress();
            } catch (Exception e) {
                Log.e(StatConstants.LOG_TAG, "get wifi address error", e);
                return "";
            }
        } else {
            Log.e(StatConstants.LOG_TAG, "Could not get permission of android.permission.ACCESS_WIFI_STATE");
            return "";
        }
    }

    /* renamed from: b */
    public static String m26193b(String str) {
        if (str == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 8) {
            return str;
        }
        try {
            return new String(C13400h.m26262b(C13398f.m26271a(str.getBytes("UTF-8")), 0), "UTF-8");
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "encode error", th);
            return str;
        }
    }

    /* renamed from: c */
    public static WifiInfo m26192c(Context context) {
        WifiManager wifiManager;
        if (!m26197a(context, "android.permission.ACCESS_WIFI_STATE") || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI)) == null) {
            return null;
        }
        return wifiManager.getConnectionInfo();
    }

    /* renamed from: d */
    public static String m26191d(Context context) {
        try {
            WifiInfo c = m26192c(context);
            if (c != null) {
                return c.getBSSID();
            }
            return null;
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "encode error", th);
            return null;
        }
    }

    /* renamed from: e */
    public static String m26190e(Context context) {
        try {
            WifiInfo c = m26192c(context);
            if (c != null) {
                return c.getSSID();
            }
            return null;
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "encode error", th);
            return null;
        }
    }

    /* renamed from: f */
    public static boolean m26189f(Context context) {
        try {
            if (!m26197a(context, "android.permission.INTERNET") || !m26197a(context, "android.permission.ACCESS_NETWORK_STATE")) {
                Log.e(StatConstants.LOG_TAG, "can not get the permisson of android.permission.INTERNET");
            } else {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                        return true;
                    }
                    Log.w(StatConstants.LOG_TAG, "Network error");
                    return false;
                }
            }
        } catch (Throwable th) {
            Log.e(StatConstants.LOG_TAG, "isNetworkAvailable error", th);
        }
        return false;
    }
}
