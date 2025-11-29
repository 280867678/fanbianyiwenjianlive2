package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.C3317b;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import com.huawei.hms.framework.network.grs.p322a.C3280a;
import com.huawei.hms.framework.network.grs.p322a.C3281b;
import com.huawei.hms.framework.network.grs.p323b.C3293d;
import com.huawei.hms.framework.network.grs.p323b.C3298h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.framework.network.grs.a */
/* loaded from: classes.dex */
public class C3277a {

    /* renamed from: a */
    private static final String f15648a = "a";

    /* renamed from: b */
    private GrsBaseInfo f15649b;

    /* renamed from: c */
    private C3280a f15650c;

    /* renamed from: d */
    private C3298h f15651d;

    public C3277a(GrsBaseInfo grsBaseInfo, C3280a aVar, C3298h hVar) {
        this.f15649b = grsBaseInfo;
        this.f15650c = aVar;
        this.f15651d = hVar;
    }

    /* renamed from: a */
    public static CountryCodeBean m8948a(Context context, boolean z) {
        return new CountryCodeBean(context, z);
    }

    /* renamed from: a */
    private String m8940a(String str, String str2, C3281b bVar, Context context) {
        String a = this.f15650c.m8931a(this.f15649b, str, str2, bVar, context);
        if (TextUtils.isEmpty(a)) {
            return C3317b.m8785a(context.getPackageName()).m8786a(this.f15649b, str, str2);
        }
        Logger.m8956i(f15648a, "get url from sp is not empty.");
        return a;
    }

    /* renamed from: a */
    public static String m8939a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new JSONObject(str).getJSONObject(str2).getString(str3);
        } catch (JSONException e) {
            Logger.m8951w(f15648a, "Method{getServiceNameUrl} query url from SP occur an JSONException", e);
            return "";
        }
    }

    /* renamed from: a */
    public static Map<String, Map<String, String>> m8947a(String str) {
        HashMap hashMap = new HashMap(16);
        if (TextUtils.isEmpty(str)) {
            Logger.m8954v(f15648a, "isSpExpire jsonValue is null.");
            return hashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String obj = keys.next().toString();
                hashMap.put(obj, m8937a(jSONObject.getJSONObject(obj)));
            }
            return hashMap;
        } catch (JSONException e) {
            Logger.m8951w(f15648a, "getServicesUrlsMap occur a JSONException", e);
            return hashMap;
        }
    }

    /* renamed from: a */
    private Map<String, String> m8944a(String str, C3281b bVar, Context context) {
        Map<String, String> a = this.f15650c.m8932a(this.f15649b, str, bVar, context);
        return (a == null || a.isEmpty()) ? C3317b.m8785a(context.getPackageName()).m8787a(this.f15649b, str) : a;
    }

    /* renamed from: a */
    public static Map<String, String> m8943a(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.m8954v(f15648a, "isSpExpire jsonValue is null.");
            return hashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject(str2);
            if (jSONObject == null) {
                Logger.m8954v(f15648a, "getServiceNameUrls jsObject null.");
                return hashMap;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String obj = keys.next().toString();
                hashMap.put(obj, jSONObject.get(obj).toString());
            }
            return hashMap;
        } catch (JSONException e) {
            Logger.m8951w(f15648a, "Method{getServiceNameUrls} query url from SP occur an JSONException", e);
            return hashMap;
        }
    }

    /* renamed from: a */
    public static Map<String, String> m8937a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap(16);
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String obj = keys.next().toString();
                hashMap.put(obj, jSONObject.get(obj).toString());
            }
            return hashMap;
        } catch (JSONException e) {
            Logger.m8951w(f15648a, "getServiceUrls occur a JSONException", e);
            return hashMap;
        }
    }

    /* renamed from: a */
    private void m8938a(final String str, final Map<String, String> map, final IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        this.f15651d.m8852a(this.f15649b, context, new AbstractC3283b() { // from class: com.huawei.hms.framework.network.grs.a.2
            @Override // com.huawei.hms.framework.network.grs.AbstractC3283b
            /* renamed from: a */
            public void mo8920a() {
                Map map2 = map;
                if (map2 == null || map2.isEmpty()) {
                    iQueryUrlsCallBack.onCallBackFail(-3);
                } else {
                    iQueryUrlsCallBack.onCallBackSuccess(map);
                }
            }

            @Override // com.huawei.hms.framework.network.grs.AbstractC3283b
            /* renamed from: a */
            public void mo8919a(C3293d dVar) {
                Map<String, String> a = C3277a.m8943a(dVar.m8878c(), str);
                if (a == null || a.isEmpty()) {
                    Map map2 = map;
                    if (map2 == null || map2.isEmpty()) {
                        iQueryUrlsCallBack.onCallBackFail(-5);
                    } else {
                        iQueryUrlsCallBack.onCallBackSuccess(map);
                    }
                } else {
                    iQueryUrlsCallBack.onCallBackSuccess(a);
                }
            }
        }, str);
    }

    /* renamed from: a */
    public String m8949a(Context context, String str) {
        C3293d a = this.f15651d.m8851a(this.f15649b, context, str);
        return a == null ? "" : a.m8878c();
    }

    /* renamed from: a */
    public String m8942a(String str, String str2, Context context) {
        C3281b bVar = new C3281b();
        String a = m8940a(str, str2, bVar, context);
        if (bVar.m8929a()) {
            Logger.m8953v(f15648a, "get unexpired cache localUrl{%s}", a);
            return a;
        }
        String a2 = m8939a(m8949a(context, str), str, str2);
        if (TextUtils.isEmpty(a2)) {
            return a;
        }
        Logger.m8956i(f15648a, "get url is from remote server");
        return a2;
    }

    /* renamed from: a */
    public Map<String, String> m8946a(String str, Context context) {
        Map<String, String> a;
        C3281b bVar = new C3281b();
        Map<String, String> a2 = m8944a(str, bVar, context);
        return (!bVar.m8929a() && (a = m8943a(m8949a(context, str), str)) != null && !a.isEmpty()) ? a : a2;
    }

    /* renamed from: a */
    public void m8945a(String str, IQueryUrlsCallBack iQueryUrlsCallBack, Context context) {
        C3281b bVar = new C3281b();
        Map<String, String> a = m8944a(str, bVar, context);
        if (!bVar.m8929a()) {
            m8938a(str, a, iQueryUrlsCallBack, context);
        } else if (a == null || a.isEmpty()) {
            iQueryUrlsCallBack.onCallBackFail(-5);
        } else {
            iQueryUrlsCallBack.onCallBackSuccess(a);
        }
    }

    /* renamed from: a */
    public void m8941a(final String str, final String str2, final IQueryUrlCallBack iQueryUrlCallBack, Context context) {
        C3281b bVar = new C3281b();
        final String a = m8940a(str, str2, bVar, context);
        if (!bVar.m8929a()) {
            this.f15651d.m8852a(this.f15649b, context, new AbstractC3283b() { // from class: com.huawei.hms.framework.network.grs.a.1
                @Override // com.huawei.hms.framework.network.grs.AbstractC3283b
                /* renamed from: a */
                public void mo8920a() {
                    if (!TextUtils.isEmpty(a)) {
                        iQueryUrlCallBack.onCallBackSuccess(a);
                    } else {
                        iQueryUrlCallBack.onCallBackFail(-3);
                    }
                }

                @Override // com.huawei.hms.framework.network.grs.AbstractC3283b
                /* renamed from: a */
                public void mo8919a(C3293d dVar) {
                    String a2 = C3277a.m8939a(dVar.m8878c(), str, str2);
                    if (!TextUtils.isEmpty(a2)) {
                        iQueryUrlCallBack.onCallBackSuccess(a2);
                    } else if (!TextUtils.isEmpty(a)) {
                        iQueryUrlCallBack.onCallBackSuccess(a);
                    } else {
                        iQueryUrlCallBack.onCallBackFail(-5);
                    }
                }
            }, str);
        } else if (TextUtils.isEmpty(a)) {
            iQueryUrlCallBack.onCallBackFail(-5);
        } else {
            iQueryUrlCallBack.onCallBackSuccess(a);
        }
    }
}
