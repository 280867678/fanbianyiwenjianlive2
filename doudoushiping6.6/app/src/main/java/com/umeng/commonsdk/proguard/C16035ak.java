package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Looper;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.proguard.ak */
/* loaded from: classes5.dex */
public class C16035ak {

    /* renamed from: a */
    public static final String f49805a = "lng";

    /* renamed from: b */
    public static final String f49806b = "lat";

    /* renamed from: c */
    public static final String f49807c = "ts";

    /* renamed from: d */
    private static final String f49808d = "UMSysLocationCache";

    /* renamed from: e */
    private static Object f49809e = new Object();

    /* renamed from: a */
    public static void m24413a(final Context context) {
        C16138j.m23900a(f49808d, "begin location");
        if (context != null) {
            try {
                new Thread(new Runnable() { // from class: com.umeng.commonsdk.proguard.ak.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Looper.prepare();
                            final C16034aj ajVar = new C16034aj(context);
                            ajVar.m24415a(new AbstractC16040an() { // from class: com.umeng.commonsdk.proguard.ak.1.1
                                @Override // com.umeng.commonsdk.proguard.AbstractC16040an
                                /* renamed from: a */
                                public void mo24410a(Location location) {
                                    if (location != null) {
                                        double longitude = location.getLongitude();
                                        double latitude = location.getLatitude();
                                        float accuracy = location.getAccuracy();
                                        double altitude = location.getAltitude();
                                        C16138j.m23900a(C16035ak.f49808d, "lon is " + longitude + ", lat is " + latitude + ", acc is " + accuracy + ", alt is " + altitude);
                                        if (!(longitude == 0.0d || latitude == 0.0d)) {
                                            long time = location.getTime();
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put(C16035ak.f49805a, longitude);
                                                jSONObject.put(C16035ak.f49806b, latitude);
                                                jSONObject.put("ts", time);
                                                jSONObject.put("acc", accuracy);
                                                jSONObject.put("alt", altitude);
                                            } catch (JSONException e) {
                                                C16138j.m23900a(C16035ak.f49808d, "e is " + e);
                                            }
                                            C16138j.m23900a(C16035ak.f49808d, "locationJSONObject is " + jSONObject.toString());
                                            synchronized (C16035ak.f49809e) {
                                                SharedPreferences sharedPreferences = context.getSharedPreferences(C15987c.f49631o, 0);
                                                if (sharedPreferences != null) {
                                                    SharedPreferences.Editor edit = sharedPreferences.edit();
                                                    edit.putString(C15987c.f49632p, jSONObject.toString());
                                                    edit.commit();
                                                } else {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    ajVar.m24416a();
                                }
                            });
                            Looper.loop();
                        } catch (Throwable th) {
                            C16030ag.m24421a(context, th);
                        }
                    }
                }).start();
            } catch (Exception e) {
                C16138j.m23900a(f49808d, "e is " + e);
                C16030ag.m24421a(context, e);
            }
        }
    }

    /* renamed from: b */
    public static JSONObject m24412b(Context context) {
        synchronized (f49809e) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(C15987c.f49631o, 0);
            JSONObject jSONObject = null;
            if (sharedPreferences == null) {
                return null;
            }
            try {
                String string = sharedPreferences.getString(C15987c.f49632p, "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject = new JSONObject(string);
                }
            } catch (JSONException e) {
                C16138j.m23900a(f49808d, "e is " + e);
                C16030ag.m24421a(context, e);
            } catch (Throwable th) {
                C16138j.m23900a(f49808d, "e is " + th);
                C16030ag.m24421a(context, th);
            }
            if (jSONObject != null) {
                C16138j.m23900a(f49808d, "json str is " + jSONObject.toString());
            }
            return jSONObject;
        }
    }
}
