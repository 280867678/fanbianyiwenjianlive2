package com.umeng.cconfig.p388b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.cconfig.p387a.C6971c;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.cconfig.b.e */
/* loaded from: classes2.dex */
public final class C6976e {
    /* renamed from: a */
    public static synchronized JSONArray m3552a(C6974c c6974c, Context context) {
        synchronized (C6976e.class) {
            JSONArray jSONArray = null;
            if (c6974c != null && context != null) {
                try {
                    C6972a c6972a = new C6972a();
                    String uMId = UMUtils.getUMId(context);
                    if (TextUtils.isEmpty(uMId)) {
                        return null;
                    }
                    c6972a.f28350i = uMId;
                    String appkey = UMUtils.getAppkey(context);
                    if (TextUtils.isEmpty(appkey)) {
                        return null;
                    }
                    c6972a.f28349h = appkey;
                    c6972a.f28353l = Long.valueOf(System.currentTimeMillis());
                    c6972a.f28351j = Integer.valueOf(Integer.parseInt(c6974c.f28384c));
                    c6972a.f28352k = Integer.valueOf(Integer.parseInt(c6974c.f28385d));
                    c6972a.f28354m = c6974c.f28382a;
                    c6972a.f28355n = c6974c.f28383b;
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    try {
                        try {
                            jSONObject.put(C6972a.f28342a, c6972a.f28349h);
                            jSONObject.put(C6972a.f28346e, c6972a.f28353l);
                            jSONObject.put(C6972a.f28344c, c6972a.f28351j);
                            jSONObject.put(C6972a.f28345d, c6972a.f28352k);
                            jSONObject.put(C6972a.f28343b, c6972a.f28350i);
                            jSONObject.put(C6972a.f28347f, c6972a.f28354m);
                            jSONObject.put(C6972a.f28348g, c6972a.f28355n);
                            jSONArray2.put(0, jSONObject);
                            List<JSONObject> m3551b = m3551b(context);
                            if (m3551b.size() > 0) {
                                for (int i = 1; i <= m3551b.size(); i++) {
                                    jSONArray2.put(i, m3551b.get(i - 1));
                                }
                            }
                            try {
                                SharedPreferences m3554a = C6971c.m3554a(context);
                                if (m3554a != null) {
                                    SharedPreferences.Editor edit = m3554a.edit();
                                    edit.putString("abtest_sp_last_request_data", "");
                                    edit.commit();
                                }
                            } catch (Exception unused) {
                            }
                            return jSONArray2;
                        } catch (Exception unused2) {
                            ULog.m3254i("jessie", "[getUpdateAbEventLogParam] error i");
                            jSONArray = jSONArray2;
                        }
                    } catch (Exception unused3) {
                        jSONArray = jSONArray2;
                        ULog.m3254i("jessie", "[getUpdateAbEventLogParam] error ii");
                        return jSONArray;
                    }
                } catch (Exception unused4) {
                }
            }
            return jSONArray;
        }
    }

    /* renamed from: a */
    public static synchronized JSONObject m3553a(Context context) {
        JSONObject jSONObject;
        synchronized (C6976e.class) {
            JSONObject jSONObject2 = null;
            try {
                C6973b c6973b = new C6973b();
                String uMId = UMUtils.getUMId(context);
                if (TextUtils.isEmpty(uMId)) {
                    return null;
                }
                c6973b.f28369n = uMId;
                String appkey = UMUtils.getAppkey(context);
                if (TextUtils.isEmpty(appkey)) {
                    return null;
                }
                c6973b.f28370o = appkey;
                c6973b.f28371p = UMUtils.getAppVersionName(context);
                c6973b.f28372q = "9.3.3";
                c6973b.f28373r = UMUtils.getChannel(context);
                StringBuilder sb = new StringBuilder();
                sb.append(Build.VERSION.SDK_INT);
                c6973b.f28374s = sb.toString();
                c6973b.f28375t = Build.BRAND;
                c6973b.f28376u = Build.MODEL;
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                c6973b.f28377v = localeInfo[1];
                c6973b.f28380y = localeInfo[0];
                int[] resolutionArray = DeviceConfig.getResolutionArray(context);
                c6973b.f28379x = Integer.valueOf(resolutionArray[1]);
                c6973b.f28378w = Integer.valueOf(resolutionArray[0]);
                String str = "";
                if (context != null) {
                    str = UMEnvelopeBuild.imprintProperty(context, "install_datetime", str);
                }
                c6973b.f28381z = str;
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException unused) {
                }
                try {
                    jSONObject.put(C6973b.f28356a, c6973b.f28369n);
                    jSONObject.put(C6973b.f28358c, c6973b.f28371p);
                    jSONObject.put(C6973b.f28357b, c6973b.f28370o);
                    jSONObject.put(C6973b.f28359d, c6973b.f28372q);
                    jSONObject.put(C6973b.f28360e, c6973b.f28373r);
                    jSONObject.put(C6973b.f28361f, c6973b.f28374s);
                    jSONObject.put(C6973b.f28362g, c6973b.f28375t);
                    jSONObject.put(C6973b.f28363h, c6973b.f28376u);
                    jSONObject.put(C6973b.f28366k, c6973b.f28379x);
                    jSONObject.put(C6973b.f28365j, c6973b.f28378w);
                    jSONObject.put(C6973b.f28367l, c6973b.f28380y);
                    jSONObject.put(C6973b.f28364i, c6973b.f28377v);
                    jSONObject.put(C6973b.f28368m, c6973b.f28381z);
                    return jSONObject;
                } catch (JSONException unused2) {
                    jSONObject2 = jSONObject;
                    ULog.m3254i("jessie", "[getCloudConfigParam] error i");
                    return jSONObject2;
                } catch (Exception unused3) {
                    jSONObject2 = jSONObject;
                    ULog.m3254i("jessie", "[getCloudConfigParam] error ii");
                    return jSONObject2;
                }
            } catch (Exception unused4) {
            }
        }
    }

    /* renamed from: b */
    private static List<JSONObject> m3551b(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            SharedPreferences m3554a = C6971c.m3554a(context);
            if (m3554a != null) {
                String string = m3554a.getString("abtest_sp_last_request_data", "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        JSONArray jSONArray = new JSONArray(string);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String string2 = jSONArray.getString(i);
                            if (!TextUtils.isEmpty(string2)) {
                                arrayList.add(new JSONObject(string2));
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
