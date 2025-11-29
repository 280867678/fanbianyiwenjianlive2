package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.internal.utils.ApplicationLayerUtil;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.internal.utils.f */
/* loaded from: classes2.dex */
public class InfoPreference {
    /* renamed from: a */
    public static JSONArray m6988a(Context context) {
        String string;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("info", 0);
            if (sharedPreferences == null || (string = sharedPreferences.getString("wifiinfo", null)) == null) {
                return null;
            }
            return new JSONArray(string);
        } catch (Exception e) {
            ULog.m6603b(e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static void m6987a(Context context, ApplicationLayerUtil.C5013c cVar) {
        JSONArray jSONArray;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("info", 0);
            String str = null;
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("wifiinfo", null);
                if (string == null) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(string);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a_dc", cVar.f34454a);
                jSONObject.put("bssid", cVar.f34455b);
                jSONObject.put("ssid", cVar.f34456c);
                jSONObject.put("a_fcy", cVar.f34457d);
                jSONObject.put("a_hssid", cVar.f34458e);
                jSONObject.put("a_ip", cVar.f34459f);
                jSONObject.put("a_ls", cVar.f34460g);
                jSONObject.put("a_mac", cVar.f34461h);
                jSONObject.put("a_nid", cVar.f34462i);
                jSONObject.put("rssi", cVar.f34463j);
                jSONObject.put("sta", cVar.f34464k);
                jSONObject.put("ts", cVar.f34465l);
                jSONArray.put(jSONObject);
                str = jSONArray.toString();
            }
            if (str != null) {
                sharedPreferences.edit().putString("wifiinfo", str).commit();
            }
        } catch (Exception e) {
            ULog.m6603b(e.getMessage());
        }
    }
}
