package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.internal.utils.C15997f;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.j */
/* loaded from: classes3.dex */
public class C16009j {

    /* renamed from: a */
    private static final String f49684a = "info";

    /* renamed from: b */
    private static final String f49685b = "a_na";

    /* renamed from: c */
    private static final String f49686c = "a_st";

    /* renamed from: d */
    private static final String f49687d = "a_ad";

    /* renamed from: e */
    private static final String f49688e = "blueinfo";

    /* renamed from: f */
    private static final String f49689f = "a_dc";

    /* renamed from: g */
    private static final String f49690g = "bssid";

    /* renamed from: h */
    private static final String f49691h = "ssid";

    /* renamed from: i */
    private static final String f49692i = "a_fcy";

    /* renamed from: j */
    private static final String f49693j = "a_hssid";

    /* renamed from: k */
    private static final String f49694k = "a_ip";

    /* renamed from: l */
    private static final String f49695l = "a_ls";

    /* renamed from: m */
    private static final String f49696m = "a_mac";

    /* renamed from: n */
    private static final String f49697n = "a_nid";

    /* renamed from: o */
    private static final String f49698o = "rssi";

    /* renamed from: p */
    private static final String f49699p = "sta";

    /* renamed from: q */
    private static final String f49700q = "ts";

    /* renamed from: r */
    private static final String f49701r = "wifiinfo";

    /* renamed from: s */
    private static final String f49702s = "ua";

    /* renamed from: a */
    public static JSONObject m24521a(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
        if (sharedPreferences == null) {
            return null;
        }
        try {
            String string = sharedPreferences.getString(f49688e, null);
            if (string != null) {
                return new JSONObject(string);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m24519a(Context context, Object obj) {
        if (obj != null) {
            try {
                C15997f.C15999b bVar = (C15997f.C15999b) obj;
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
                String str = null;
                if (sharedPreferences != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(f49685b, bVar.f49646c);
                    jSONObject.put(f49686c, bVar.f49645b);
                    jSONObject.put(f49687d, bVar.f49644a);
                    jSONObject.put("ts", System.currentTimeMillis());
                    str = jSONObject.toString();
                }
                if (str != null) {
                    sharedPreferences.edit().putString(f49688e, str).commit();
                }
            } catch (Exception e) {
                C16138j.m23879e("saveBluetoothInfo:" + e.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static JSONArray m24517b(Context context) {
        String string;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
            if (sharedPreferences == null || (string = sharedPreferences.getString(f49701r, null)) == null) {
                return null;
            }
            return new JSONArray(string);
        } catch (Exception e) {
            C16138j.m23879e(e.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    public static void m24516c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(f49701r).commit();
        }
    }

    /* renamed from: a */
    public static void m24520a(Context context, C15997f.C16000c cVar) {
        JSONArray jSONArray;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
            String str = null;
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString(f49701r, null);
                if (string == null) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(string);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(f49689f, cVar.f49647a);
                jSONObject.put(f49690g, cVar.f49648b);
                jSONObject.put(f49691h, cVar.f49649c);
                jSONObject.put(f49692i, cVar.f49650d);
                jSONObject.put(f49693j, cVar.f49651e);
                jSONObject.put(f49694k, cVar.f49652f);
                jSONObject.put(f49695l, cVar.f49653g);
                jSONObject.put(f49696m, cVar.f49654h);
                jSONObject.put(f49697n, cVar.f49655i);
                jSONObject.put(f49698o, cVar.f49656j);
                jSONObject.put(f49699p, cVar.f49657k);
                jSONObject.put("ts", cVar.f49658l);
                jSONArray.put(jSONObject);
                str = jSONArray.toString();
            }
            if (str != null) {
                sharedPreferences.edit().putString(f49701r, str).commit();
            }
        } catch (Exception e) {
            C16138j.m23879e(e.getMessage());
        }
    }

    /* renamed from: a */
    public static void m24518a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(f49702s, str).commit();
        }
    }

    /* renamed from: d */
    public static String m24515d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49684a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString(f49702s, null);
        }
        return null;
    }
}
