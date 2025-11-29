package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.p381uc.crashsdk.export.LogType;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6553o;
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
public class C6564s {

    /* renamed from: a */
    private static final String f24637a = "fs_lc_tl_uapp";

    /* renamed from: f */
    private static final String f24638f = "-1";

    /* renamed from: g */
    private static Context f24639g;

    /* renamed from: b */
    private final int f24640b;

    /* renamed from: c */
    private final int f24641c;

    /* renamed from: d */
    private final int f24642d;

    /* renamed from: e */
    private final int f24643e;

    /* renamed from: h */
    private JSONObject f24644h;

    /* renamed from: com.umeng.analytics.pro.s$a */
    /* loaded from: classes.dex */
    private static class C6566a {

        /* renamed from: a */
        private static final C6564s f24645a = new C6564s();

        private C6566a() {
        }
    }

    private C6564s() {
        this.f24640b = 128;
        this.f24641c = LogType.UNEXP;
        this.f24642d = 1024;
        this.f24643e = 10;
        this.f24644h = null;
        if (0 == 0) {
            try {
                m28730b(f24639g);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static C6564s m28724a(Context context) {
        if (f24639g == null && context != null) {
            f24639g = context.getApplicationContext();
        }
        return C6566a.f24645a;
    }

    /* renamed from: a */
    private JSONObject m28725a(Map<String, Object> map) {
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
                                    MLog.m29102e("The param has not support type. please check !");
                                }
                                jSONObject.put(subStr, value);
                            }
                            jSONObject.put(subStr, jSONArray);
                        }
                    }
                } catch (Exception e) {
                    MLog.m29106e(e);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m28726a() {
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f24639g, "track_list", "");
            if (TextUtils.isEmpty(imprintProperty)) {
                return;
            }
            String[] split = imprintProperty.split("!");
            JSONObject jSONObject = new JSONObject();
            int i = 0;
            if (this.f24644h != null) {
                for (String str : split) {
                    String subStr = HelperUtils.subStr(str, 128);
                    if (this.f24644h.has(subStr)) {
                        jSONObject.put(subStr, this.f24644h.get(subStr));
                    }
                }
            }
            this.f24644h = new JSONObject();
            if (split.length >= 10) {
                while (i < 10) {
                    m28727a(split[i], jSONObject);
                    i++;
                }
            } else {
                while (i < split.length) {
                    m28727a(split[i], jSONObject);
                    i++;
                }
            }
            m28733c(f24639g);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m28727a(String str, JSONObject jSONObject) {
        String subStr = HelperUtils.subStr(str, 128);
        m28728a(subStr, jSONObject.has(subStr) ? ((Boolean) jSONObject.get(subStr)).booleanValue() : false);
    }

    /* renamed from: a */
    private void m28728a(String str, boolean z) {
        try {
            if (C6520d.f24307Y.equals(str) || C6520d.f24305W.equals(str) || "id".equals(str) || "ts".equals(str) || this.f24644h.has(str)) {
                return;
            }
            this.f24644h.put(str, z);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private boolean m28729a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.m29102e("key is " + str + ", please check key, illegal");
        return false;
    }

    /* renamed from: b */
    private void m28730b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f24637a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f24644h = new JSONObject(string);
            }
            m28726a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private boolean m28731b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.m29102e("value is " + str + ", please check value, illegal");
        return false;
    }

    /* renamed from: b */
    private boolean m28732b(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m28729a(entry.getKey())) {
                            UMLog.m28902aq(C6545j.f24515h, 0, "\\|");
                            return false;
                        } else if (entry.getValue() == null) {
                            UMLog.m28902aq(C6545j.f24516i, 0, "\\|");
                            return false;
                        } else if (entry.getValue() instanceof String) {
                            if (C6520d.f24314aE.equals(entry.getKey())) {
                                if (!m28734c(entry.getValue().toString())) {
                                    UMLog.m28902aq(C6545j.f24479P, 0, "\\|");
                                    return false;
                                }
                            } else if ("_$!url".equals(entry.getKey())) {
                                if (!m28734c(entry.getValue().toString())) {
                                    UMLog.m28902aq("url参数长度超过限制。|参数url长度不能超过1024字符。", 0, "\\|");
                                    return false;
                                }
                            } else if (!m28731b(entry.getValue().toString())) {
                                UMLog.m28902aq(C6545j.f24517j, 0, "\\|");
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
        UMLog.m28902aq(C6545j.f24514g, 0, "\\|");
        return false;
    }

    /* renamed from: c */
    private void m28733c(Context context) {
        try {
            if (this.f24644h == null) {
                return;
            }
            PreferenceWrapper.getDefault(f24639g).edit().putString(f24637a, this.f24644h.toString()).commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private boolean m28734c(String str) {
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
    public void mo23837a(String str, String str2, long j, int i, String str3) {
        try {
            if (m28729a(str) && m28731b(str2)) {
                if (Arrays.asList(C6520d.f24316aG).contains(str)) {
                    MLog.m29102e("key is " + str + ", please check key, illegal");
                    UMLog.m28902aq(C6545j.f24520m, 0, "\\|");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", currentTimeMillis);
                if (j > 0) {
                    jSONObject.put(C6520d.f24305W, j);
                }
                jSONObject.put("__t", C6541i.f24444a);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put(str, str2);
                }
                String mo23869d = UMUtils.isMainProgress(f24639g) ? C6574y.m28778a().mo23869d(UMGlobalContext.getAppContext(f24639g)) : C6574y.m28778a().mo23862a(UMGlobalContext.getAppContext(f24639g), currentTimeMillis);
                if (TextUtils.isEmpty(mo23869d)) {
                    mo23869d = f24638f;
                }
                jSONObject.put("__i", mo23869d);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(C6520d.f24338au, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put("ds", 0);
                jSONObject.put("pn", UMGlobalContext.getInstance(f24639g).getProcessName(f24639g));
                m28726a();
                JSONObject jSONObject3 = this.f24644h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f24644h.get(str)).booleanValue()) {
                    jSONObject.put(C6520d.f24307Y, 1);
                    this.f24644h.put(str, true);
                    m28733c(f24639g);
                }
                Context context = f24639g;
                UMWorkDispatch.sendEvent(context, C6553o.C6555a.f24592a, CoreProtocol.getInstance(context), jSONObject);
                return;
            }
            UMLog.m28902aq(C6545j.f24519l, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void mo23838a(String str, Map<String, Object> map, long j, String str2, boolean z) {
        Context context;
        int i;
        JSONArray jSONArray;
        String key;
        try {
            if (!m28729a(str)) {
                UMLog.m28902aq(C6545j.f24513f, 0, "\\|");
            } else if (m28732b(map)) {
                if (map.size() > 100) {
                    MLog.m29102e("map size is " + map.size() + ", please check");
                } else if (Arrays.asList(C6520d.f24316aG).contains(str)) {
                    MLog.m29102e("key is " + str + ", please check key, illegal");
                    UMLog.m28902aq(C6545j.f24509b, 0, "\\|");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", str);
                    jSONObject.put("ts", System.currentTimeMillis());
                    if (j > 0) {
                        jSONObject.put(C6520d.f24305W, j);
                    }
                    jSONObject.put("__t", C6541i.f24444a);
                    ULog.m29138i("befort ekv map, event is " + jSONObject.toString());
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (Arrays.asList(C6520d.f24316aG).contains(entry.getKey())) {
                            UMLog.m28902aq(C6545j.f24512e, 0, "\\|");
                            return;
                        }
                        Object value = entry.getValue();
                        if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof Float) && !(value instanceof Double)) {
                            if (!value.getClass().isArray()) {
                                MLog.m29102e("please check key or value, illegal type!");
                                return;
                            }
                            if (value instanceof int[]) {
                                int[] iArr = (int[]) value;
                                if (iArr.length > 10) {
                                    MLog.m29102e("please check key or value, size overlength!");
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
                                    MLog.m29102e("please check key or value, size overlength!");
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
                                    MLog.m29102e("please check key or value, size overlength!");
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
                                    MLog.m29102e("please check key or value, size overlength!");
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
                                    MLog.m29102e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (short s : sArr) {
                                    jSONArray.put((int) s);
                                }
                                key = entry.getKey();
                            } else if (!(value instanceof String[])) {
                                MLog.m29102e("please check key or value, illegal type!");
                                return;
                            } else {
                                String[] strArr = (String[]) value;
                                if (strArr.length > 10) {
                                    MLog.m29102e("please check key or value, size overlength!");
                                    return;
                                }
                                jSONArray = new JSONArray();
                                for (int i3 = 0; i3 < strArr.length; i3++) {
                                    if (strArr[i3] == null) {
                                        MLog.m29102e("please check array, null item!");
                                        return;
                                    } else if (!m28731b(strArr[i3])) {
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
                    String mo23869d = UMUtils.isMainProgress(f24639g) ? C6574y.m28778a().mo23869d(UMGlobalContext.getAppContext(f24639g)) : C6574y.m28778a().mo23862a(UMGlobalContext.getAppContext(f24639g), jSONObject.getLong("ts"));
                    if (TextUtils.isEmpty(mo23869d)) {
                        mo23869d = f24638f;
                    }
                    jSONObject.put("__i", mo23869d);
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str2);
                            if (jSONObject2.length() > 0) {
                                jSONObject.put(C6520d.f24338au, jSONObject2);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    jSONObject.put("ds", 0);
                    jSONObject.put("pn", UMGlobalContext.getInstance(f24639g).getProcessName(f24639g));
                    m28726a();
                    JSONObject jSONObject3 = this.f24644h;
                    if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f24644h.get(str)).booleanValue()) {
                        jSONObject.put(C6520d.f24307Y, 1);
                        this.f24644h.put(str, true);
                        m28733c(f24639g);
                    }
                    ULog.m29138i("----->>>>>ekv event json is " + jSONObject.toString());
                    if (!z) {
                        context = f24639g;
                        i = C6553o.C6555a.f24592a;
                    } else {
                        context = f24639g;
                        i = C6553o.C6555a.f24605n;
                    }
                    UMWorkDispatch.sendEvent(context, i, CoreProtocol.getInstance(context), jSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void mo23839a(String str, Map<String, Object> map, String str2) {
        try {
            if (!m28729a(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(C6520d.f24305W, 0);
            jSONObject.put("__t", C6541i.f24445b);
            ULog.m29138i("befort gkv map, event is " + jSONObject.toString());
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            for (int i = 0; i < 10 && it.hasNext(); i++) {
                Map.Entry<String, Object> next = it.next();
                if (!C6520d.f24307Y.equals(next.getKey()) && !C6520d.f24305W.equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                    Object value = next.getValue();
                    if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                        jSONObject.put(next.getKey(), value);
                    }
                }
            }
            String mo23869d = C6574y.m28778a().mo23869d(UMGlobalContext.getAppContext(f24639g));
            if (TextUtils.isEmpty(mo23869d)) {
                mo23869d = f24638f;
            }
            jSONObject.put("__i", mo23869d);
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    if (jSONObject2.length() > 0) {
                        jSONObject.put(C6520d.f24338au, jSONObject2);
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("ds", 0);
            jSONObject.put("pn", UMGlobalContext.getInstance(f24639g).getProcessName(f24639g));
            ULog.m29138i("----->>>>>gkv event json is " + jSONObject.toString());
            Context context = f24639g;
            UMWorkDispatch.sendEvent(context, C6553o.C6555a.f24593b, CoreProtocol.getInstance(context), jSONObject);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void mo23840a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    m28726a();
                    JSONObject jSONObject = this.f24644h;
                    if (jSONObject == null) {
                        this.f24644h = new JSONObject();
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            JSONObject jSONObject2 = this.f24644h;
                            if (jSONObject2 == null) {
                                this.f24644h = new JSONObject();
                            } else if (jSONObject2.length() >= 5) {
                                break;
                            }
                            String str = list.get(i);
                            if (!TextUtils.isEmpty(str)) {
                                m28728a(HelperUtils.subStr(str, 128), false);
                            }
                        }
                    } else if (jSONObject.length() >= 5) {
                        MLog.m29096d("already setFistLaunchEvent, igone.");
                        return;
                    } else {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            if (this.f24644h.length() >= 5) {
                                MLog.m29096d(" add setFistLaunchEvent over.");
                                return;
                            }
                            m28728a(HelperUtils.subStr(list.get(i2), 128), false);
                        }
                    }
                    m28733c(f24639g);
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.m28902aq(C6545j.f24501ak, 0, "\\|");
    }
}
