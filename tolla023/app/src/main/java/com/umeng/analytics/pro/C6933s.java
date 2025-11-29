package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6922o;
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
/* loaded from: classes2.dex */
public class C6933s {

    /* renamed from: a */
    private static final String f27556a = "fs_lc_tl_uapp";

    /* renamed from: f */
    private static final String f27557f = "-1";

    /* renamed from: g */
    private static Context f27558g;

    /* renamed from: b */
    private final int f27559b;

    /* renamed from: c */
    private final int f27560c;

    /* renamed from: d */
    private final int f27561d;

    /* renamed from: e */
    private final int f27562e;

    /* renamed from: h */
    private JSONObject f27563h;

    /* renamed from: com.umeng.analytics.pro.s$a */
    /* loaded from: classes2.dex */
    private static class C6935a {

        /* renamed from: a */
        private static final C6933s f27564a = new C6933s();

        private C6935a() {
        }
    }

    private C6933s() {
        this.f27559b = 128;
        this.f27560c = LogType.UNEXP;
        this.f27561d = 1024;
        this.f27562e = 10;
        this.f27563h = null;
        if (0 == 0) {
            try {
                m3652b(f27558g);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static C6933s m3661a(Context context) {
        if (f27558g == null && context != null) {
            f27558g = context.getApplicationContext();
        }
        return C6935a.f27564a;
    }

    /* renamed from: a */
    private JSONObject m3653a(Map<String, Object> map) {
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
                                    MLog.m3293e("The param has not support type. please check !");
                                }
                                jSONObject.put(subStr, value);
                            }
                            jSONObject.put(subStr, jSONArray);
                        }
                    }
                } catch (Exception e) {
                    MLog.m3289e(e);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m3662a() {
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f27558g, "track_list", "");
            if (TextUtils.isEmpty(imprintProperty)) {
                return;
            }
            String[] split = imprintProperty.split("!");
            JSONObject jSONObject = new JSONObject();
            int i = 0;
            if (this.f27563h != null) {
                for (String str : split) {
                    String subStr = HelperUtils.subStr(str, 128);
                    if (this.f27563h.has(subStr)) {
                        jSONObject.put(subStr, this.f27563h.get(subStr));
                    }
                }
            }
            this.f27563h = new JSONObject();
            if (split.length >= 10) {
                while (i < 10) {
                    m3656a(split[i], jSONObject);
                    i++;
                }
            } else {
                while (i < split.length) {
                    m3656a(split[i], jSONObject);
                    i++;
                }
            }
            m3649c(f27558g);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m3656a(String str, JSONObject jSONObject) {
        String subStr = HelperUtils.subStr(str, 128);
        m3655a(subStr, jSONObject.has(subStr) ? ((Boolean) jSONObject.get(subStr)).booleanValue() : false);
    }

    /* renamed from: a */
    private void m3655a(String str, boolean z) {
        try {
            if (C6889d.f27226Y.equals(str) || C6889d.f27224W.equals(str) || "id".equals(str) || "ts".equals(str) || this.f27563h.has(str)) {
                return;
            }
            this.f27563h.put(str, z);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private boolean m3660a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.m3293e("key is " + str + ", please check key, illegal");
        return false;
    }

    /* renamed from: b */
    private void m3652b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f27556a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f27563h = new JSONObject(string);
            }
            m3662a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private boolean m3651b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.m3293e("value is " + str + ", please check value, illegal");
        return false;
    }

    /* renamed from: b */
    private boolean m3650b(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m3660a(entry.getKey())) {
                            UMLog.m3494aq(C6914j.f27434h, 0, "\\|");
                            return false;
                        } else if (entry.getValue() == null) {
                            UMLog.m3494aq(C6914j.f27435i, 0, "\\|");
                            return false;
                        } else if (entry.getValue() instanceof String) {
                            if (C6889d.f27233aE.equals(entry.getKey())) {
                                if (!m3648c(entry.getValue().toString())) {
                                    UMLog.m3494aq(C6914j.f27398P, 0, "\\|");
                                    return false;
                                }
                            } else if ("_$!url".equals(entry.getKey())) {
                                if (!m3648c(entry.getValue().toString())) {
                                    UMLog.m3494aq("url参数长度超过限制。|参数url长度不能超过1024字符。", 0, "\\|");
                                    return false;
                                }
                            } else if (!m3651b(entry.getValue().toString())) {
                                UMLog.m3494aq(C6914j.f27436j, 0, "\\|");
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
        UMLog.m3494aq(C6914j.f27433g, 0, "\\|");
        return false;
    }

    /* renamed from: c */
    private void m3649c(Context context) {
        try {
            if (this.f27563h == null) {
                return;
            }
            PreferenceWrapper.getDefault(f27558g).edit().putString(f27556a, this.f27563h.toString()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m3648c(String str) {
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
    public void m3659a(String str, String str2, long j, int i, String str3) {
        try {
            if (m3660a(str) && m3651b(str2)) {
                if (Arrays.asList(C6889d.f27235aG).contains(str)) {
                    MLog.m3293e("key is " + str + ", please check key, illegal");
                    UMLog.m3494aq(C6914j.f27439m, 0, "\\|");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", currentTimeMillis);
                if (j > 0) {
                    jSONObject.put(C6889d.f27224W, j);
                }
                jSONObject.put("__t", C6910i.f27363a);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
                String m3605d = UMUtils.isMainProgress(f27558g) ? C6943y.m3616a().m3605d(UMGlobalContext.getAppContext(f27558g)) : C6943y.m3616a().m3612a(UMGlobalContext.getAppContext(f27558g), currentTimeMillis);
                if (TextUtils.isEmpty(m3605d)) {
                    m3605d = f27557f;
                }
                jSONObject.put("__i", m3605d);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C6889d.f27257au, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f27558g).getProcessName(f27558g));
                m3662a();
                JSONObject jSONObject3 = this.f27563h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f27563h.get(str)).booleanValue()) {
                    jSONObject.put(C6889d.f27226Y, 1);
                    this.f27563h.put(str, true);
                    m3649c(f27558g);
                }
                Context context = f27558g;
                UMWorkDispatch.sendEvent(context, C6922o.C6924a.f27511a, CoreProtocol.getInstance(context), jSONObject);
                return;
            }
            UMLog.m3494aq(C6914j.f27438l, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3658a(String str, Map<String, Object> map, long j, String str2, boolean z) {
        Context context;
        int i;
        JSONArray jSONArray;
        String key;
        try {
            if (!m3660a(str)) {
                UMLog.m3494aq(C6914j.f27432f, 0, "\\|");
            } else if (m3650b(map)) {
                if (map.size() > 100) {
                    MLog.m3293e("map size is " + map.size() + ", please check");
                } else if (Arrays.asList(C6889d.f27235aG).contains(str)) {
                    MLog.m3293e("key is " + str + ", please check key, illegal");
                    UMLog.m3494aq(C6914j.f27428b, 0, "\\|");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", str);
                    jSONObject.put("ts", System.currentTimeMillis());
                    if (j > 0) {
                        jSONObject.put(C6889d.f27224W, j);
                    }
                    jSONObject.put("__t", C6910i.f27363a);
                    ULog.m3257i("befort ekv map, event is " + jSONObject.toString());
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (Arrays.asList(C6889d.f27235aG).contains(entry.getKey())) {
                            UMLog.m3494aq(C6914j.f27431e, 0, "\\|");
                            return;
                        }
                        Object value = entry.getValue();
                        if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof Float) && !(value instanceof Double)) {
                            if (!value.getClass().isArray()) {
                                MLog.m3293e("please check key or value, illegal type!");
                                return;
                            }
                            if (value instanceof int[]) {
                                int[] iArr = (int[]) value;
                                if (iArr.length > 10) {
                                    MLog.m3293e("please check key or value, size overlength!");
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
                                    MLog.m3293e("please check key or value, size overlength!");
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
                                    MLog.m3293e("please check key or value, size overlength!");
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
                                    MLog.m3293e("please check key or value, size overlength!");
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
                                    MLog.m3293e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (short s : sArr) {
                                    jSONArray.put((int) s);
                                }
                                key = entry.getKey();
                            } else if (!(value instanceof String[])) {
                                MLog.m3293e("please check key or value, illegal type!");
                                return;
                            } else {
                                String[] strArr = (String[]) value;
                                if (strArr.length > 10) {
                                    MLog.m3293e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (int i3 = 0; i3 < strArr.length; i3++) {
                                    if (strArr[i3] == null) {
                                        MLog.m3293e("please check array, null item!");
                                        return;
                                    } else if (!m3651b(strArr[i3])) {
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
                    String m3605d = UMUtils.isMainProgress(f27558g) ? C6943y.m3616a().m3605d(UMGlobalContext.getAppContext(f27558g)) : C6943y.m3616a().m3612a(UMGlobalContext.getAppContext(f27558g), jSONObject.getLong("ts"));
                    if (TextUtils.isEmpty(m3605d)) {
                        m3605d = f27557f;
                    }
                    jSONObject.put("__i", m3605d);
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str2);
                            if (jSONObject2.length() > 0) {
                                jSONObject.put(C6889d.f27257au, jSONObject2);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    jSONObject.put("ds", 0);
                    jSONObject.put("pn", UMGlobalContext.getInstance(f27558g).getProcessName(f27558g));
                    m3662a();
                    JSONObject jSONObject3 = this.f27563h;
                    if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f27563h.get(str)).booleanValue()) {
                        jSONObject.put(C6889d.f27226Y, 1);
                        this.f27563h.put(str, true);
                        m3649c(f27558g);
                    }
                    ULog.m3257i("----->>>>>ekv event json is " + jSONObject.toString());
                    if (!z) {
                        context = f27558g;
                        i = C6922o.C6924a.f27511a;
                    } else {
                        context = f27558g;
                        i = C6922o.C6924a.f27524n;
                    }
                    UMWorkDispatch.sendEvent(context, i, CoreProtocol.getInstance(context), jSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3657a(String str, Map<String, Object> map, String str2) {
        try {
            if (!m3660a(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(C6889d.f27224W, 0);
            jSONObject.put("__t", C6910i.f27364b);
            ULog.m3257i("befort gkv map, event is " + jSONObject.toString());
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            for (int i = 0; i < 10 && it.hasNext(); i++) {
                Map.Entry<String, Object> next = it.next();
                if (!C6889d.f27226Y.equals(next.getKey()) && !C6889d.f27224W.equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                    Object value = next.getValue();
                    if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                        jSONObject.put(next.getKey(), value);
                    }
                }
            }
            String m3605d = C6943y.m3616a().m3605d(UMGlobalContext.getAppContext(f27558g));
            if (TextUtils.isEmpty(m3605d)) {
                m3605d = f27557f;
            }
            jSONObject.put("__i", m3605d);
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    if (jSONObject2.length() > 0) {
                        jSONObject.put(C6889d.f27257au, jSONObject2);
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("ds", 0);
            jSONObject.put("pn", UMGlobalContext.getInstance(f27558g).getProcessName(f27558g));
            ULog.m3257i("----->>>>>gkv event json is " + jSONObject.toString());
            Context context = f27558g;
            UMWorkDispatch.sendEvent(context, C6922o.C6924a.f27512b, CoreProtocol.getInstance(context), jSONObject);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m3654a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    m3662a();
                    JSONObject jSONObject = this.f27563h;
                    if (jSONObject == null) {
                        this.f27563h = new JSONObject();
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            JSONObject jSONObject2 = this.f27563h;
                            if (jSONObject2 == null) {
                                this.f27563h = new JSONObject();
                            } else if (jSONObject2.length() >= 5) {
                                break;
                            }
                            String str = list.get(i);
                            if (!TextUtils.isEmpty(str)) {
                                m3655a(HelperUtils.subStr(str, 128), false);
                            }
                        }
                    } else if (jSONObject.length() >= 5) {
                        MLog.m3299d("already setFistLaunchEvent, igone.");
                        return;
                    } else {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            if (this.f27563h.length() >= 5) {
                                MLog.m3299d(" add setFistLaunchEvent over.");
                                return;
                            }
                            m3655a(HelperUtils.subStr(list.get(i2), 128), false);
                        }
                    }
                    m3649c(f27558g);
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.m3494aq(C6914j.f27420ak, 0, "\\|");
    }
}
