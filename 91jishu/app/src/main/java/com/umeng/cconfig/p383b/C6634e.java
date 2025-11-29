package com.umeng.cconfig.p383b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.cconfig.p382a.C6629c;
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
/* loaded from: classes.dex */
public final class C6634e {
    /* renamed from: a */
    public static synchronized JSONArray m3423a(C6632c c6632c, Context context) {
        synchronized (C6634e.class) {
            JSONArray jSONArray = null;
            if (c6632c != null && context != null) {
                try {
                    C6630a c6630a = new C6630a();
                    String uMId = UMUtils.getUMId(context);
                    if (TextUtils.isEmpty(uMId)) {
                        return null;
                    }
                    c6630a.f27592i = uMId;
                    String appkey = UMUtils.getAppkey(context);
                    if (TextUtils.isEmpty(appkey)) {
                        return null;
                    }
                    c6630a.f27591h = appkey;
                    c6630a.f27595l = Long.valueOf(System.currentTimeMillis());
                    c6630a.f27593j = Integer.valueOf(Integer.parseInt(c6632c.f27626c));
                    c6630a.f27594k = Integer.valueOf(Integer.parseInt(c6632c.f27627d));
                    c6630a.f27596m = c6632c.f27624a;
                    c6630a.f27597n = c6632c.f27625b;
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    try {
                        try {
                            jSONObject.put(C6630a.f27584a, c6630a.f27591h);
                            jSONObject.put(C6630a.f27588e, c6630a.f27595l);
                            jSONObject.put(C6630a.f27586c, c6630a.f27593j);
                            jSONObject.put(C6630a.f27587d, c6630a.f27594k);
                            jSONObject.put(C6630a.f27585b, c6630a.f27592i);
                            jSONObject.put(C6630a.f27589f, c6630a.f27596m);
                            jSONObject.put(C6630a.f27590g, c6630a.f27597n);
                            jSONArray2.put(0, jSONObject);
                            List<JSONObject> m3422b = m3422b(context);
                            if (m3422b.size() > 0) {
                                for (int i = 1; i <= m3422b.size(); i++) {
                                    jSONArray2.put(i, m3422b.get(i - 1));
                                }
                            }
                            try {
                                SharedPreferences m3425a = C6629c.m3425a(context);
                                if (m3425a != null) {
                                    SharedPreferences.Editor edit = m3425a.edit();
                                    edit.putString("abtest_sp_last_request_data", "");
                                    edit.commit();
                                }
                            } catch (Exception unused) {
                            }
                            return jSONArray2;
                        } catch (Exception unused2) {
                            ULog.m3125i("jessie", "[getUpdateAbEventLogParam] error i");
                            jSONArray = jSONArray2;
                        }
                    } catch (Exception unused3) {
                        jSONArray = jSONArray2;
                        ULog.m3125i("jessie", "[getUpdateAbEventLogParam] error ii");
                        return jSONArray;
                    }
                } catch (Exception unused4) {
                }
            }
            return jSONArray;
        }
    }

    /* renamed from: a */
    public static synchronized JSONObject m3424a(Context context) {
        JSONObject jSONObject;
        synchronized (C6634e.class) {
            JSONObject jSONObject2 = null;
            try {
                C6631b c6631b = new C6631b();
                String uMId = UMUtils.getUMId(context);
                if (TextUtils.isEmpty(uMId)) {
                    return null;
                }
                c6631b.f27611n = uMId;
                String appkey = UMUtils.getAppkey(context);
                if (TextUtils.isEmpty(appkey)) {
                    return null;
                }
                c6631b.f27612o = appkey;
                c6631b.f27613p = UMUtils.getAppVersionName(context);
                c6631b.f27614q = "9.3.3";
                c6631b.f27615r = UMUtils.getChannel(context);
                StringBuilder sb = new StringBuilder();
                sb.append(Build.VERSION.SDK_INT);
                c6631b.f27616s = sb.toString();
                c6631b.f27617t = Build.BRAND;
                c6631b.f27618u = Build.MODEL;
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                c6631b.f27619v = localeInfo[1];
                c6631b.f27622y = localeInfo[0];
                int[] resolutionArray = DeviceConfig.getResolutionArray(context);
                c6631b.f27621x = Integer.valueOf(resolutionArray[1]);
                c6631b.f27620w = Integer.valueOf(resolutionArray[0]);
                String str = "";
                if (context != null) {
                    str = UMEnvelopeBuild.imprintProperty(context, "install_datetime", str);
                }
                c6631b.f27623z = str;
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException unused) {
                }
                try {
                    jSONObject.put(C6631b.f27598a, c6631b.f27611n);
                    jSONObject.put(C6631b.f27600c, c6631b.f27613p);
                    jSONObject.put(C6631b.f27599b, c6631b.f27612o);
                    jSONObject.put(C6631b.f27601d, c6631b.f27614q);
                    jSONObject.put(C6631b.f27602e, c6631b.f27615r);
                    jSONObject.put(C6631b.f27603f, c6631b.f27616s);
                    jSONObject.put(C6631b.f27604g, c6631b.f27617t);
                    jSONObject.put(C6631b.f27605h, c6631b.f27618u);
                    jSONObject.put(C6631b.f27608k, c6631b.f27621x);
                    jSONObject.put(C6631b.f27607j, c6631b.f27620w);
                    jSONObject.put(C6631b.f27609l, c6631b.f27622y);
                    jSONObject.put(C6631b.f27606i, c6631b.f27619v);
                    jSONObject.put(C6631b.f27610m, c6631b.f27623z);
                    return jSONObject;
                } catch (JSONException unused2) {
                    jSONObject2 = jSONObject;
                    ULog.m3125i("jessie", "[getCloudConfigParam] error i");
                    return jSONObject2;
                } catch (Exception unused3) {
                    jSONObject2 = jSONObject;
                    ULog.m3125i("jessie", "[getCloudConfigParam] error ii");
                    return jSONObject2;
                }
            } catch (Exception unused4) {
            }
        }
    }

    /* renamed from: b */
    private static List<JSONObject> m3422b(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            SharedPreferences m3425a = C6629c.m3425a(context);
            if (m3425a != null) {
                String string = m3425a.getString("abtest_sp_last_request_data", "");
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
