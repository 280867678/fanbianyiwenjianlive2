package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.p380uc.crashsdk.export.LogType;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6580o;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.s */
/* loaded from: classes.dex */
public class C6591s {

    /* renamed from: a */
    private static final String f26798a = "fs_lc_tl_uapp";

    /* renamed from: f */
    private static final String f26799f = "-1";

    /* renamed from: g */
    private static Context f26800g;

    /* renamed from: b */
    private final int f26801b;

    /* renamed from: c */
    private final int f26802c;

    /* renamed from: d */
    private final int f26803d;

    /* renamed from: e */
    private final int f26804e;

    /* renamed from: h */
    private JSONObject f26805h;

    /* renamed from: com.umeng.analytics.pro.s$a */
    /* loaded from: classes.dex */
    private static class C6593a {

        /* renamed from: a */
        private static final C6591s f26806a = new C6591s();

        private C6593a() {
        }
    }

    private C6591s() {
        this.f26801b = 128;
        this.f26802c = LogType.UNEXP;
        this.f26803d = 1024;
        this.f26804e = 10;
        this.f26805h = null;
        if (0 == 0) {
            try {
                m3523b(f26800g);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static C6591s m3532a(Context context) {
        if (f26800g == null && context != null) {
            f26800g = context.getApplicationContext();
        }
        return C6593a.f26806a;
    }

    /* renamed from: a */
    private JSONObject m3524a(Map<String, Object> map) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (key != null) {
                        String subStr = HelperUtils.subStr(key, 128);
                        Object value = entry.getValue();
                        if (value != null) {
                            int i = 0;
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    jSONArray = new JSONArray();
                                    while (i < iArr.length) {
                                        jSONArray.put(iArr[i]);
                                        i++;
                                    }
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    jSONArray = new JSONArray();
                                    while (i < dArr.length) {
                                        jSONArray.put(dArr[i]);
                                        i++;
                                    }
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    jSONArray = new JSONArray();
                                    while (i < jArr.length) {
                                        jSONArray.put(jArr[i]);
                                        i++;
                                    }
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    jSONArray = new JSONArray();
                                    while (i < fArr.length) {
                                        jSONArray.put(fArr[i]);
                                        i++;
                                    }
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    jSONArray = new JSONArray();
                                    while (i < sArr.length) {
                                        jSONArray.put((int) sArr[i]);
                                        i++;
                                    }
                                }
                            } else if (value instanceof List) {
                                List list = (List) value;
                                jSONArray = new JSONArray();
                                while (i < list.size()) {
                                    Object obj = list.get(i);
                                    if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                                        jSONArray.put(list.get(i));
                                    }
                                    i++;
                                }
                                if (jSONArray.length() > 0) {
                                }
                            } else {
                                if (value instanceof String) {
                                    value = HelperUtils.subStr(value.toString(), LogType.UNEXP);
                                } else if (!(value instanceof Long) && !(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Short)) {
                                    MLog.m3164e("The param has not support type. please check !");
                                }
                                jSONObject.put(subStr, value);
                            }
                            jSONObject.put(subStr, jSONArray);
                        }
                    }
                } catch (Exception e) {
                    MLog.m3160e(e);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m3533a() {
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f26800g, "track_list", "");
            if (TextUtils.isEmpty(imprintProperty)) {
                return;
            }
            String[] split = imprintProperty.split("!");
            JSONObject jSONObject = new JSONObject();
            int i = 0;
            if (this.f26805h != null) {
                for (String str : split) {
                    String subStr = HelperUtils.subStr(str, 128);
                    if (this.f26805h.has(subStr)) {
                        jSONObject.put(subStr, this.f26805h.get(subStr));
                    }
                }
            }
            this.f26805h = new JSONObject();
            if (split.length >= 10) {
                while (i < 10) {
                    m3527a(split[i], jSONObject);
                    i++;
                }
            } else {
                while (i < split.length) {
                    m3527a(split[i], jSONObject);
                    i++;
                }
            }
            m3520c(f26800g);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m3527a(String str, JSONObject jSONObject) {
        String subStr = HelperUtils.subStr(str, 128);
        m3526a(subStr, jSONObject.has(subStr) ? ((Boolean) jSONObject.get(subStr)).booleanValue() : false);
    }

    /* renamed from: a */
    private void m3526a(String str, boolean z) {
        try {
            if (C6547d.f26468Y.equals(str) || C6547d.f26466W.equals(str) || "id".equals(str) || "ts".equals(str) || this.f26805h.has(str)) {
                return;
            }
            this.f26805h.put(str, z);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private boolean m3531a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.m3164e("key is " + str + ", please check key, illegal");
        return false;
    }

    /* renamed from: b */
    private void m3523b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f26798a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f26805h = new JSONObject(string);
            }
            m3533a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private boolean m3522b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.m3164e("value is " + str + ", please check value, illegal");
        return false;
    }

    /* renamed from: b */
    private boolean m3521b(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m3531a(entry.getKey())) {
                            UMLog.m3365aq(C6572j.f26676h, 0, "\\|");
                            return false;
                        } else if (entry.getValue() == null) {
                            UMLog.m3365aq(C6572j.f26677i, 0, "\\|");
                            return false;
                        } else if (entry.getValue() instanceof String) {
                            if (C6547d.f26475aE.equals(entry.getKey())) {
                                if (!m3519c(entry.getValue().toString())) {
                                    UMLog.m3365aq(C6572j.f26640P, 0, "\\|");
                                    return false;
                                }
                            } else if ("_$!url".equals(entry.getKey())) {
                                if (!m3519c(entry.getValue().toString())) {
                                    UMLog.m3365aq("url参数长度超过限制。|参数url长度不能超过1024字符。", 0, "\\|");
                                    return false;
                                }
                            } else if (!m3522b(entry.getValue().toString())) {
                                UMLog.m3365aq(C6572j.f26678j, 0, "\\|");
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
                return true;
            }
        }
        UMLog.m3365aq(C6572j.f26675g, 0, "\\|");
        return false;
    }

    /* renamed from: c */
    private void m3520c(Context context) {
        try {
            if (this.f26805h == null) {
                return;
            }
            PreferenceWrapper.getDefault(f26800g).edit().putString(f26798a, this.f26805h.toString()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m3519c(String str) {
        if (str == null) {
            return true;
        }
        try {
            return str.trim().getBytes().length <= 1024;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m3530a(String str, String str2, long j, int i, String str3) {
        try {
            if (m3531a(str) && m3522b(str2)) {
                if (Arrays.asList(C6547d.f26477aG).contains(str)) {
                    MLog.m3164e("key is " + str + ", please check key, illegal");
                    UMLog.m3365aq(C6572j.f26681m, 0, "\\|");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", currentTimeMillis);
                if (j > 0) {
                    jSONObject.put(C6547d.f26466W, j);
                }
                jSONObject.put("__t", C6568i.f26605a);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
                String m3476d = UMUtils.isMainProgress(f26800g) ? C6601y.m3487a().m3476d(UMGlobalContext.getAppContext(f26800g)) : C6601y.m3487a().m3483a(UMGlobalContext.getAppContext(f26800g), currentTimeMillis);
                if (TextUtils.isEmpty(m3476d)) {
                    m3476d = f26799f;
                }
                jSONObject.put("__i", m3476d);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C6547d.f26499au, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f26800g).getProcessName(f26800g));
                m3533a();
                JSONObject jSONObject3 = this.f26805h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f26805h.get(str)).booleanValue()) {
                    jSONObject.put(C6547d.f26468Y, 1);
                    this.f26805h.put(str, true);
                    m3520c(f26800g);
                }
                Context context = f26800g;
                UMWorkDispatch.sendEvent(context, C6580o.C6582a.f26753a, CoreProtocol.getInstance(context), jSONObject);
                return;
            }
            UMLog.m3365aq(C6572j.f26680l, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3529a(String str, Map<String, Object> map, long j, String str2, boolean z) {
        Context context;
        int i;
        JSONArray jSONArray;
        String key;
        try {
            if (!m3531a(str)) {
                UMLog.m3365aq(C6572j.f26674f, 0, "\\|");
            } else if (m3521b(map)) {
                if (map.size() > 100) {
                    MLog.m3164e("map size is " + map.size() + ", please check");
                } else if (Arrays.asList(C6547d.f26477aG).contains(str)) {
                    MLog.m3164e("key is " + str + ", please check key, illegal");
                    UMLog.m3365aq(C6572j.f26670b, 0, "\\|");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", str);
                    jSONObject.put("ts", System.currentTimeMillis());
                    if (j > 0) {
                        jSONObject.put(C6547d.f26466W, j);
                    }
                    jSONObject.put("__t", C6568i.f26605a);
                    ULog.m3128i("befort ekv map, event is " + jSONObject.toString());
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (Arrays.asList(C6547d.f26477aG).contains(entry.getKey())) {
                            UMLog.m3365aq(C6572j.f26673e, 0, "\\|");
                            return;
                        }
                        Object value = entry.getValue();
                        if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof Float) && !(value instanceof Double)) {
                            if (!value.getClass().isArray()) {
                                MLog.m3164e("please check key or value, illegal type!");
                                return;
                            }
                            if (value instanceof int[]) {
                                int[] iArr = (int[]) value;
                                if (iArr.length > 10) {
                                    MLog.m3164e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (int i2 : iArr) {
                                    jSONArray.put(i2);
                                }
                                key = entry.getKey();
                            } else if (value instanceof double[]) {
                                double[] dArr = (double[]) value;
                                if (dArr.length > 10) {
                                    MLog.m3164e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (double d : dArr) {
                                    jSONArray.put(d);
                                }
                                key = entry.getKey();
                            } else if (value instanceof long[]) {
                                long[] jArr = (long[]) value;
                                if (jArr.length > 10) {
                                    MLog.m3164e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (long j2 : jArr) {
                                    jSONArray.put(j2);
                                }
                                key = entry.getKey();
                            } else if (value instanceof float[]) {
                                float[] fArr = (float[]) value;
                                if (fArr.length > 10) {
                                    MLog.m3164e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (float f : fArr) {
                                    jSONArray.put(f);
                                }
                                key = entry.getKey();
                            } else if (value instanceof short[]) {
                                short[] sArr = (short[]) value;
                                if (sArr.length > 10) {
                                    MLog.m3164e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (short s : sArr) {
                                    jSONArray.put((int) s);
                                }
                                key = entry.getKey();
                            } else if (!(value instanceof String[])) {
                                MLog.m3164e("please check key or value, illegal type!");
                                return;
                            } else {
                                String[] strArr = (String[]) value;
                                if (strArr.length > 10) {
                                    MLog.m3164e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (int i3 = 0; i3 < strArr.length; i3++) {
                                    if (strArr[i3] == null) {
                                        MLog.m3164e("please check array, null item!");
                                        return;
                                    } else if (!m3522b(strArr[i3])) {
                                        return;
                                    } else {
                                        jSONArray.put(strArr[i3]);
                                    }
                                }
                                key = entry.getKey();
                            }
                            jSONObject.put(key, jSONArray);
                        }
                        jSONObject.put(entry.getKey(), value);
                    }
                    String m3476d = UMUtils.isMainProgress(f26800g) ? C6601y.m3487a().m3476d(UMGlobalContext.getAppContext(f26800g)) : C6601y.m3487a().m3483a(UMGlobalContext.getAppContext(f26800g), jSONObject.getLong("ts"));
                    if (TextUtils.isEmpty(m3476d)) {
                        m3476d = f26799f;
                    }
                    jSONObject.put("__i", m3476d);
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str2);
                            if (jSONObject2.length() > 0) {
                                jSONObject.put(C6547d.f26499au, jSONObject2);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    jSONObject.put("ds", 0);
                    jSONObject.put("pn", UMGlobalContext.getInstance(f26800g).getProcessName(f26800g));
                    m3533a();
                    JSONObject jSONObject3 = this.f26805h;
                    if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f26805h.get(str)).booleanValue()) {
                        jSONObject.put(C6547d.f26468Y, 1);
                        this.f26805h.put(str, true);
                        m3520c(f26800g);
                    }
                    ULog.m3128i("----->>>>>ekv event json is " + jSONObject.toString());
                    if (!z) {
                        context = f26800g;
                        i = C6580o.C6582a.f26753a;
                    } else {
                        context = f26800g;
                        i = C6580o.C6582a.f26766n;
                    }
                    UMWorkDispatch.sendEvent(context, i, CoreProtocol.getInstance(context), jSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3528a(String str, Map<String, Object> map, String str2) {
        try {
            if (!m3531a(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(C6547d.f26466W, 0);
            jSONObject.put("__t", C6568i.f26606b);
            ULog.m3128i("befort gkv map, event is " + jSONObject.toString());
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            for (int i = 0; i < 10 && it.hasNext(); i++) {
                Map.Entry<String, Object> next = it.next();
                if (!C6547d.f26468Y.equals(next.getKey()) && !C6547d.f26466W.equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                    Object value = next.getValue();
                    if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                        jSONObject.put(next.getKey(), value);
                    }
                }
            }
            String m3476d = C6601y.m3487a().m3476d(UMGlobalContext.getAppContext(f26800g));
            if (TextUtils.isEmpty(m3476d)) {
                m3476d = f26799f;
            }
            jSONObject.put("__i", m3476d);
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    if (jSONObject2.length() > 0) {
                        jSONObject.put(C6547d.f26499au, jSONObject2);
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("ds", 0);
            jSONObject.put("pn", UMGlobalContext.getInstance(f26800g).getProcessName(f26800g));
            ULog.m3128i("----->>>>>gkv event json is " + jSONObject.toString());
            Context context = f26800g;
            UMWorkDispatch.sendEvent(context, C6580o.C6582a.f26754b, CoreProtocol.getInstance(context), jSONObject);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3525a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    m3533a();
                    JSONObject jSONObject = this.f26805h;
                    if (jSONObject == null) {
                        this.f26805h = new JSONObject();
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            JSONObject jSONObject2 = this.f26805h;
                            if (jSONObject2 == null) {
                                this.f26805h = new JSONObject();
                            } else if (jSONObject2.length() >= 5) {
                                break;
                            }
                            String str = list.get(i);
                            if (!TextUtils.isEmpty(str)) {
                                m3526a(HelperUtils.subStr(str, 128), false);
                            }
                        }
                    } else if (jSONObject.length() >= 5) {
                        MLog.m3170d("already setFistLaunchEvent, igone.");
                        return;
                    } else {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            if (this.f26805h.length() >= 5) {
                                MLog.m3170d(" add setFistLaunchEvent over.");
                                return;
                            }
                            m3526a(HelperUtils.subStr(list.get(i2), 128), false);
                        }
                    }
                    m3520c(f26800g);
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.m3365aq(C6572j.f26662ak, 0, "\\|");
    }
}
