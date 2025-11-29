package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.b */
/* loaded from: classes.dex */
public class UMSysLocationCache {

    /* renamed from: a */
    public static final String f4299a = "lng";

    /* renamed from: b */
    public static final String f4300b = "lat";

    /* renamed from: c */
    public static final String f4301c = "ts";

    /* renamed from: d */
    public static final long f4302d = 30000;

    /* renamed from: e */
    public static final int f4303e = 200;

    /* renamed from: f */
    private static final String f4304f = "UMSysLocationCache";

    /* renamed from: g */
    private static boolean f4305g = true;

    /* renamed from: b */
    public static JSONArray m10675b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(UMInternalConfig.f4077p, 0);
        JSONArray jSONArray = null;
        if (sharedPreferences == null) {
            return null;
        }
        try {
            String string = sharedPreferences.getString(UMInternalConfig.f4078q, "");
            if (!TextUtils.isEmpty(string)) {
                jSONArray = new JSONArray(string);
            }
        } catch (JSONException e) {
            ULog.m10325i(f4304f, "e is " + e);
        } catch (Throwable th) {
            ULog.m10325i(f4304f, "e is " + th);
        }
        if (jSONArray != null) {
            StringBuilder T = outline.m3646T("get json str is ");
            T.append(jSONArray.toString());
            ULog.m10325i(f4304f, T.toString());
        }
        return jSONArray;
    }

    /* renamed from: c */
    public static void m10674c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(UMInternalConfig.f4077p, 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString(UMInternalConfig.f4078q, "");
                edit.commit();
                ULog.m10325i(f4304f, "delete is ok~~");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m10677a(final Context context) {
        ULog.m10325i(f4304f, "begin location");
        if (context != null) {
            try {
                new Thread(new Runnable() { // from class: com.umeng.commonsdk.proguard.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        while (UMSysLocationCache.f4305g) {
                            try {
                                JSONArray b = UMSysLocationCache.m10675b(context);
                                if (b == null || b.length() < 200) {
                                    ULog.m10325i(UMSysLocationCache.f4304f, "location status is ok, time is " + System.currentTimeMillis());
                                    final UMSysLocation aVar = new UMSysLocation(context);
                                    aVar.m10777a(new UMSysLocationListener() { // from class: com.umeng.commonsdk.proguard.b.1.1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.StringBuilder] */
                                        /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.StringBuilder] */
                                        /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
                                        /* JADX WARN: Type inference failed for: r4v1 */
                                        /* JADX WARN: Type inference failed for: r4v10, types: [org.json.JSONArray] */
                                        /* JADX WARN: Type inference failed for: r4v2 */
                                        /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.String] */
                                        /* JADX WARN: Type inference failed for: r7v7, types: [org.json.JSONObject, java.lang.Object] */
                                        @Override // com.umeng.commonsdk.proguard.UMSysLocationListener
                                        /* renamed from: a */
                                        public void mo10673a(Location location) {
                                            Throwable th;
                                            String str = UMInternalConfig.f4080s;
                                            ?? r4 = ", lat is ";
                                            if (location != null) {
                                                int i = 1;
                                                try {
                                                    double longitude = location.getLongitude();
                                                    double latitude = location.getLatitude();
                                                    float accuracy = location.getAccuracy();
                                                    double altitude = location.getAltitude();
                                                    Object[] objArr = new Object[1];
                                                    try {
                                                        objArr[0] = "lon is " + longitude + r4 + latitude + ", acc is " + accuracy + ", alt is " + altitude;
                                                        ULog.m10325i(UMSysLocationCache.f4304f, objArr);
                                                        if (!(longitude == 0.0d || latitude == 0.0d)) {
                                                            long time = location.getTime();
                                                            ?? jSONObject = new JSONObject();
                                                            try {
                                                                try {
                                                                    jSONObject.put("lng", longitude);
                                                                    jSONObject.put("lat", latitude);
                                                                    jSONObject.put("ts", time);
                                                                    r4 = "acc";
                                                                    jSONObject.put(r4, accuracy);
                                                                    jSONObject.put("alt", altitude);
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    i = r4;
                                                                    Object[] objArr2 = new Object[i];
                                                                    StringBuilder T = outline.m3646T("");
                                                                    T.append(th.getMessage());
                                                                    objArr2[0] = T.toString();
                                                                    ULog.m10325i(UMSysLocationCache.f4304f, objArr2);
                                                                    aVar.m10778a();
                                                                }
                                                            } catch (JSONException e) {
                                                                Object[] objArr3 = new Object[1];
                                                                objArr3[0] = "e is " + e;
                                                                ULog.m10325i(UMSysLocationCache.f4304f, objArr3);
                                                            }
                                                            r4 = 1;
                                                            Object[] objArr4 = new Object[1];
                                                            objArr4[0] = "locationJSONObject is " + jSONObject.toString();
                                                            ULog.m10325i(UMSysLocationCache.f4304f, objArr4);
                                                            SharedPreferences sharedPreferences = context.getSharedPreferences(UMInternalConfig.f4077p, 0);
                                                            if (sharedPreferences != null) {
                                                                String string = sharedPreferences.getString(UMInternalConfig.f4079r, "");
                                                                String string2 = sharedPreferences.getString(str, "");
                                                                try {
                                                                    Object[] objArr5 = new Object[1];
                                                                    objArr5[0] = "--->>> get lon is " + string + r4 + string2;
                                                                    ULog.m10325i(UMSysLocationCache.f4304f, objArr5);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    i = 1;
                                                                }
                                                                try {
                                                                    if (TextUtils.isEmpty(string) || Double.parseDouble(string) != longitude || TextUtils.isEmpty(string2) || Double.parseDouble(string2) != latitude) {
                                                                        JSONArray b2 = UMSysLocationCache.m10675b(context);
                                                                        JSONArray jSONArray = b2;
                                                                        if (b2 == null) {
                                                                            jSONArray = new JSONArray();
                                                                        }
                                                                        jSONArray.put(jSONObject);
                                                                        SharedPreferences.Editor edit = sharedPreferences.edit();
                                                                        edit.putString(UMInternalConfig.f4079r, String.valueOf(longitude));
                                                                        edit.putString(str, String.valueOf(latitude));
                                                                        edit.putString(UMInternalConfig.f4078q, jSONArray.toString());
                                                                        edit.commit();
                                                                        Object[] objArr6 = new Object[1];
                                                                        String str2 = "location put is ok~~";
                                                                        objArr6[0] = str2;
                                                                        ULog.m10325i(UMSysLocationCache.f4304f, objArr6);
                                                                        str = str2;
                                                                    } else {
                                                                        Object[] objArr7 = new Object[1];
                                                                        String str3 = "location same";
                                                                        objArr7[0] = str3;
                                                                        ULog.m10325i(UMSysLocationCache.f4304f, objArr7);
                                                                        str = str3;
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    i = str;
                                                                    Object[] objArr22 = new Object[i];
                                                                    StringBuilder T2 = outline.m3646T("");
                                                                    T2.append(th.getMessage());
                                                                    objArr22[0] = T2.toString();
                                                                    ULog.m10325i(UMSysLocationCache.f4304f, objArr22);
                                                                    aVar.m10778a();
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        i = 1;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                            }
                                            aVar.m10778a();
                                        }
                                    });
                                    try {
                                        Thread.sleep(UMSysLocationCache.f4302d);
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    boolean unused2 = UMSysLocationCache.f4305g = false;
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
