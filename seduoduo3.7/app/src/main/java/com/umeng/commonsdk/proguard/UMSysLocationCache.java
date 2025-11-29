package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.proguard.b */
/* loaded from: classes2.dex */
public class UMSysLocationCache {

    /* renamed from: a */
    public static boolean f34554a = true;

    /* renamed from: b */
    public static JSONArray m6879b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("umeng_common_location", 0);
        JSONArray jSONArray = null;
        if (sharedPreferences == null) {
            return null;
        }
        try {
            String string = sharedPreferences.getString("location_json_array", "");
            if (!TextUtils.isEmpty(string)) {
                jSONArray = new JSONArray(string);
            }
        } catch (JSONException e) {
            ULog.m6601b("UMSysLocationCache", "e is " + e);
        } catch (Throwable th) {
            ULog.m6601b("UMSysLocationCache", "e is " + th);
        }
        if (jSONArray != null) {
            ULog.m6601b("UMSysLocationCache", "get json str is " + jSONArray.toString());
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static void m6881a(final Context context) {
        ULog.m6601b("UMSysLocationCache", "begin location");
        if (context != null) {
            try {
                new Thread(new Runnable() { // from class: com.umeng.commonsdk.proguard.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        while (UMSysLocationCache.f34554a) {
                            try {
                                JSONArray b = UMSysLocationCache.m6879b(context);
                                if (b == null || b.length() < 200) {
                                    ULog.m6601b("UMSysLocationCache", "location status is ok, time is " + System.currentTimeMillis());
                                    final UMSysLocation aVar = new UMSysLocation(context);
                                    aVar.m6960a(new UMSysLocationListener() { // from class: com.umeng.commonsdk.proguard.b.1.1
                                        @Override // com.umeng.commonsdk.proguard.UMSysLocationListener
                                        /* renamed from: a */
                                        public void mo6878a(Location location) {
                                            int i;
                                            Throwable th;
                                            String str = "location_json_lat";
                                            if (location != null) {
                                                try {
                                                    double longitude = location.getLongitude();
                                                    double latitude = location.getLatitude();
                                                    float accuracy = location.getAccuracy();
                                                    double altitude = location.getAltitude();
                                                    ULog.m6601b("UMSysLocationCache", "lon is " + longitude + ", lat is " + latitude + ", acc is " + accuracy + ", alt is " + altitude);
                                                    if (!(longitude == 0.0d || latitude == 0.0d)) {
                                                        long time = location.getTime();
                                                        JSONObject jSONObject = new JSONObject();
                                                        try {
                                                            jSONObject.put("lng", longitude);
                                                            jSONObject.put("lat", latitude);
                                                            jSONObject.put("ts", time);
                                                            jSONObject.put("acc", accuracy);
                                                            jSONObject.put("alt", altitude);
                                                        } catch (JSONException e) {
                                                            ULog.m6601b("UMSysLocationCache", "e is " + e);
                                                        }
                                                        ULog.m6601b("UMSysLocationCache", "locationJSONObject is " + jSONObject.toString());
                                                        SharedPreferences sharedPreferences = context.getSharedPreferences("umeng_common_location", 0);
                                                        if (sharedPreferences != null) {
                                                            String string = sharedPreferences.getString("location_json_lon", "");
                                                            String string2 = sharedPreferences.getString(str, "");
                                                            ULog.m6601b("UMSysLocationCache", "--->>> get lon is " + string + ", lat is " + string2);
                                                            try {
                                                                if (TextUtils.isEmpty(string) || Double.parseDouble(string) != longitude || TextUtils.isEmpty(string2) || Double.parseDouble(string2) != latitude) {
                                                                    JSONArray b2 = UMSysLocationCache.m6879b(context);
                                                                    if (b2 == null) {
                                                                        b2 = new JSONArray();
                                                                    }
                                                                    b2.put(jSONObject);
                                                                    SharedPreferences.Editor edit = sharedPreferences.edit();
                                                                    edit.putString("location_json_lon", String.valueOf(longitude));
                                                                    edit.putString(str, String.valueOf(latitude));
                                                                    edit.putString("location_json_array", b2.toString());
                                                                    edit.commit();
                                                                    Object[] objArr = new Object[1];
                                                                    String str2 = "location put is ok~~";
                                                                    objArr[0] = str2;
                                                                    ULog.m6601b("UMSysLocationCache", objArr);
                                                                    str = str2;
                                                                } else {
                                                                    Object[] objArr2 = new Object[1];
                                                                    String str3 = "location same";
                                                                    objArr2[0] = str3;
                                                                    ULog.m6601b("UMSysLocationCache", objArr2);
                                                                    str = str3;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                i = str;
                                                                Object[] objArr3 = new Object[i];
                                                                objArr3[0] = "" + th.getMessage();
                                                                ULog.m6601b("UMSysLocationCache", objArr3);
                                                                aVar.m6961a();
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i = 1;
                                                }
                                            }
                                            aVar.m6961a();
                                        }
                                    });
                                    try {
                                        Thread.sleep(30000L);
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    boolean unused2 = UMSysLocationCache.f34554a = false;
                                    return;
                                }
                            } catch (Throwable unused3) {
                                return;
                            }
                        }
                    }
                }).start();
            } catch (Exception unused) {
            }
        }
    }
}
