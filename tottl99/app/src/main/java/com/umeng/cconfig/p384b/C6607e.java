package com.umeng.cconfig.p384b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.cconfig.p383a.C6602c;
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
public final class C6607e {
    /* renamed from: a */
    public static synchronized JSONArray m28840a(C6605c c6605c, Context context) {
        synchronized (C6607e.class) {
            JSONArray jSONArray = null;
            if (c6605c != null && context != null) {
                try {
                    C6603a c6603a = new C6603a();
                    String uMId = UMUtils.getUMId(context);
                    if (TextUtils.isEmpty(uMId)) {
                        return null;
                    }
                    c6603a.f24746i = uMId;
                    String appkey = UMUtils.getAppkey(context);
                    if (TextUtils.isEmpty(appkey)) {
                        return null;
                    }
                    c6603a.f24745h = appkey;
                    c6603a.f24749l = Long.valueOf(System.currentTimeMillis());
                    c6603a.f24747j = Integer.valueOf(Integer.parseInt(c6605c.f24780c));
                    c6603a.f24748k = Integer.valueOf(Integer.parseInt(c6605c.f24781d));
                    c6603a.f24750m = c6605c.f24778a;
                    c6603a.f24751n = c6605c.f24779b;
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    try {
                        try {
                            jSONObject.put(C6603a.f24738a, c6603a.f24745h);
                            jSONObject.put(C6603a.f24742e, c6603a.f24749l);
                            jSONObject.put(C6603a.f24740c, c6603a.f24747j);
                            jSONObject.put(C6603a.f24741d, c6603a.f24748k);
                            jSONObject.put(C6603a.f24739b, c6603a.f24746i);
                            jSONObject.put(C6603a.f24743f, c6603a.f24750m);
                            jSONObject.put(C6603a.f24744g, c6603a.f24751n);
                            jSONArray2.put(0, jSONObject);
                            List<JSONObject> m28842b = m28842b(context);
                            if (m28842b.size() > 0) {
                                for (int i = 1; i <= m28842b.size(); i++) {
                                    jSONArray2.put(i, m28842b.get(i - 1));
                                }
                            }
                            try {
                                SharedPreferences m28839a = C6602c.m28839a(context);
                                if (m28839a != null) {
                                    SharedPreferences.Editor edit = m28839a.edit();
                                    edit.putString("abtest_sp_last_request_data", "");
                                    edit.commit();
                                }
                            } catch (Exception unused) {
                            }
                            return jSONArray2;
                        } catch (Exception unused2) {
                            ULog.m29141i("jessie", "[getUpdateAbEventLogParam] error i");
                            jSONArray = jSONArray2;
                        }
                    } catch (Exception unused3) {
                        jSONArray = jSONArray2;
                        ULog.m29141i("jessie", "[getUpdateAbEventLogParam] error ii");
                        return jSONArray;
                    }
                } catch (Exception unused4) {
                }
            }
            return jSONArray;
        }
    }

    /* renamed from: a */
    public static synchronized JSONObject m28841a(Context context) {
        JSONObject jSONObject;
        synchronized (C6607e.class) {
            JSONObject jSONObject2 = null;
            try {
                C6604b c6604b = new C6604b();
                String uMId = UMUtils.getUMId(context);
                if (TextUtils.isEmpty(uMId)) {
                    return null;
                }
                c6604b.f24765n = uMId;
                String appkey = UMUtils.getAppkey(context);
                if (TextUtils.isEmpty(appkey)) {
                    return null;
                }
                c6604b.f24766o = appkey;
                c6604b.f24767p = UMUtils.getAppVersionName(context);
                c6604b.f24768q = "9.3.3";
                c6604b.f24769r = UMUtils.getChannel(context);
                StringBuilder sb = new StringBuilder();
                sb.append(Build.VERSION.SDK_INT);
                c6604b.f24770s = sb.toString();
                c6604b.f24771t = Build.BRAND;
                c6604b.f24772u = Build.MODEL;
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                c6604b.f24773v = localeInfo[1];
                c6604b.f24776y = localeInfo[0];
                int[] resolutionArray = DeviceConfig.getResolutionArray(context);
                c6604b.f24775x = Integer.valueOf(resolutionArray[1]);
                c6604b.f24774w = Integer.valueOf(resolutionArray[0]);
                String str = "";
                if (context != null) {
                    str = UMEnvelopeBuild.imprintProperty(context, "install_datetime", str);
                }
                c6604b.f24777z = str;
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException unused) {
                }
                try {
                    jSONObject.put(C6604b.f24752a, c6604b.f24765n);
                    jSONObject.put(C6604b.f24754c, c6604b.f24767p);
                    jSONObject.put(C6604b.f24753b, c6604b.f24766o);
                    jSONObject.put(C6604b.f24755d, c6604b.f24768q);
                    jSONObject.put(C6604b.f24756e, c6604b.f24769r);
                    jSONObject.put(C6604b.f24757f, c6604b.f24770s);
                    jSONObject.put(C6604b.f24758g, c6604b.f24771t);
                    jSONObject.put(C6604b.f24759h, c6604b.f24772u);
                    jSONObject.put(C6604b.f24762k, c6604b.f24775x);
                    jSONObject.put(C6604b.f24761j, c6604b.f24774w);
                    jSONObject.put(C6604b.f24763l, c6604b.f24776y);
                    jSONObject.put(C6604b.f24760i, c6604b.f24773v);
                    jSONObject.put(C6604b.f24764m, c6604b.f24777z);
                    return jSONObject;
                } catch (JSONException unused2) {
                    jSONObject2 = jSONObject;
                    ULog.m29141i("jessie", "[getCloudConfigParam] error i");
                    return jSONObject2;
                } catch (Exception unused3) {
                    jSONObject2 = jSONObject;
                    ULog.m29141i("jessie", "[getCloudConfigParam] error ii");
                    return jSONObject2;
                }
            } catch (Exception unused4) {
            }
        }
    }

    /* renamed from: b */
    private static List<JSONObject> m28842b(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            SharedPreferences m28839a = C6602c.m28839a(context);
            if (m28839a != null) {
                String string = m28839a.getString("abtest_sp_last_request_data", "");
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
