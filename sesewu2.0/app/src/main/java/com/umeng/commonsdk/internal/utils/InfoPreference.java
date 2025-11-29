package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.internal.utils.ApplicationLayerUtil;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONArray;
import org.json.JSONObject;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.internal.utils.f */
/* loaded from: classes.dex */
public class InfoPreference {

    /* renamed from: a */
    private static final String f4134a = "info";

    /* renamed from: b */
    private static final String f4135b = "a_na";

    /* renamed from: c */
    private static final String f4136c = "a_st";

    /* renamed from: d */
    private static final String f4137d = "a_ad";

    /* renamed from: e */
    private static final String f4138e = "blueinfo";

    /* renamed from: f */
    private static final String f4139f = "a_dc";

    /* renamed from: g */
    private static final String f4140g = "bssid";

    /* renamed from: h */
    private static final String f4141h = "ssid";

    /* renamed from: i */
    private static final String f4142i = "a_fcy";

    /* renamed from: j */
    private static final String f4143j = "a_hssid";

    /* renamed from: k */
    private static final String f4144k = "a_ip";

    /* renamed from: l */
    private static final String f4145l = "a_ls";

    /* renamed from: m */
    private static final String f4146m = "a_mac";

    /* renamed from: n */
    private static final String f4147n = "a_nid";

    /* renamed from: o */
    private static final String f4148o = "rssi";

    /* renamed from: p */
    private static final String f4149p = "sta";

    /* renamed from: q */
    private static final String f4150q = "ts";

    /* renamed from: r */
    private static final String f4151r = "wifiinfo";

    /* renamed from: s */
    private static final String f4152s = "ua";

    /* renamed from: a */
    public static JSONObject m10848a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
        if (sharedPreferences == null) {
            return null;
        }
        try {
            String string = sharedPreferences.getString(f4138e, null);
            if (string != null) {
                return new JSONObject(string);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static JSONArray m10844b(Context context) {
        String string;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
            if (sharedPreferences == null || (string = sharedPreferences.getString(f4151r, null)) == null) {
                return null;
            }
            return new JSONArray(string);
        } catch (Exception e) {
            ULog.m10334e(e.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    public static void m10843c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(f4151r).commit();
        }
    }

    /* renamed from: d */
    public static String m10842d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(f4152s, null);
        }
        return null;
    }

    /* renamed from: a */
    public static void m10846a(Context context, Object obj) {
        if (obj != null) {
            try {
                ApplicationLayerUtil.C0677b bVar = (ApplicationLayerUtil.C0677b) obj;
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
                String str = null;
                if (sharedPreferences != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(f4135b, bVar.f4093c);
                    jSONObject.put(f4136c, bVar.f4092b);
                    jSONObject.put(f4137d, bVar.f4091a);
                    jSONObject.put("ts", System.currentTimeMillis());
                    str = jSONObject.toString();
                }
                if (str != null) {
                    sharedPreferences.edit().putString(f4138e, str).commit();
                }
            } catch (Exception e) {
                StringBuilder T = outline.m3646T("saveBluetoothInfo:");
                T.append(e.getMessage());
                ULog.m10334e(T.toString());
            }
        }
    }

    /* renamed from: a */
    public static void m10847a(Context context, ApplicationLayerUtil.C0678c cVar) {
        JSONArray jSONArray;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
            String str = null;
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString(f4151r, null);
                if (string == null) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(string);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(f4139f, cVar.f4094a);
                jSONObject.put(f4140g, cVar.f4095b);
                jSONObject.put(f4141h, cVar.f4096c);
                jSONObject.put(f4142i, cVar.f4097d);
                jSONObject.put(f4143j, cVar.f4098e);
                jSONObject.put(f4144k, cVar.f4099f);
                jSONObject.put(f4145l, cVar.f4100g);
                jSONObject.put(f4146m, cVar.f4101h);
                jSONObject.put(f4147n, cVar.f4102i);
                jSONObject.put(f4148o, cVar.f4103j);
                jSONObject.put(f4149p, cVar.f4104k);
                jSONObject.put("ts", cVar.f4105l);
                jSONArray.put(jSONObject);
                str = jSONArray.toString();
            }
            if (str != null) {
                sharedPreferences.edit().putString(f4151r, str).commit();
            }
        } catch (Exception e) {
            ULog.m10334e(e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m10845a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4134a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(f4152s, str).commit();
        }
    }
}
