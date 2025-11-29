package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.CoreProtocolImpl;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.o */
/* loaded from: classes.dex */
public class EventTracker {

    /* renamed from: a */
    private static final String f3819a = "fs_lc_tl_uapp";

    /* renamed from: f */
    private static final String f3820f = "-1";

    /* renamed from: g */
    private static Context f3821g;

    /* renamed from: b */
    private final int f3822b;

    /* renamed from: c */
    private final int f3823c;

    /* renamed from: d */
    private final int f3824d;

    /* renamed from: e */
    private final int f3825e;

    /* renamed from: h */
    private JSONObject f3826h;

    /* compiled from: EventTracker.java */
    /* renamed from: com.umeng.analytics.pro.o$a */
    /* loaded from: classes.dex */
    public static class C0642a {

        /* renamed from: a */
        private static final EventTracker f3827a = new EventTracker();

        private C0642a() {
        }
    }

    /* renamed from: a */
    public static EventTracker m11110a(Context context) {
        if (f3821g == null && context != null) {
            f3821g = context.getApplicationContext();
        }
        return C0642a.f3827a;
    }

    /* renamed from: b */
    private void m11101b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f3819a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f3826h = new JSONObject(string);
            }
            m11111a();
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    private void m11098c(Context context) {
        try {
            if (this.f3826h != null) {
                PreferenceWrapper.getDefault(f3821g).edit().putString(f3819a, this.f3826h.toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    private EventTracker() {
        this.f3822b = RecyclerView.AbstractC0155d0.FLAG_IGNORE;
        this.f3823c = 256;
        this.f3824d = 1024;
        this.f3825e = 10;
        this.f3826h = null;
        if (0 == 0) {
            try {
                m11101b(f3821g);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    private boolean m11097c(String str) {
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
    public void m11108a(String str, String str2, long j, int i, String str3) {
        String str4;
        try {
            if (m11109a(str) && m11100b(str2)) {
                if (Arrays.asList(UContent.f3498aD).contains(str)) {
                    MLog.m10364e("key is " + str + ", please check key, illegal");
                    UMLog.m10994aq(UMLogAnalytics.f3733m, 0, "\\|");
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", currentTimeMillis);
                if (j > 0) {
                    jSONObject.put(UContent.f3489V, j);
                }
                jSONObject.put("__t", UMStoreManager.f3626a);
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put(str, str2);
                if (UMGlobalContext.getInstance().isMainProcess(f3821g)) {
                    str4 = SessionIdManager.m11068a().m11057d(UMGlobalContext.getAppContext(f3821g));
                } else {
                    str4 = SessionIdManager.m11068a().m11064a(UMGlobalContext.getAppContext(f3821g), currentTimeMillis);
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = f3820f;
                }
                jSONObject.put("__i", str4);
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(UContent.f3517ar, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put(UContent.f3502ac, 0);
                jSONObject.put(UContent.f3503ad, UMGlobalContext.getInstance().getProcessName(f3821g));
                m11111a();
                JSONObject jSONObject3 = this.f3826h;
                if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f3826h.get(str)).booleanValue()) {
                    jSONObject.put(UContent.f3491X, 1);
                    this.f3826h.put(str, true);
                    m11098c(f3821g);
                }
                Context context = f3821g;
                UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3779a, CoreProtocol.getInstance(context), jSONObject);
                return;
            }
            UMLog.m10994aq(UMLogAnalytics.f3732l, 0, "\\|");
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    private boolean m11100b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.m10364e("value is " + str + ", please check value, illegal");
        return false;
    }

    /* renamed from: b */
    private boolean m11099b(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m11109a(entry.getKey())) {
                            UMLog.m10994aq(UMLogAnalytics.f3728h, 0, "\\|");
                            return false;
                        } else if (entry.getValue() == null) {
                            UMLog.m10994aq(UMLogAnalytics.f3729i, 0, "\\|");
                            return false;
                        } else if (entry.getValue() instanceof String) {
                            if (UContent.f3496aB.equals(entry.getKey())) {
                                if (!m11097c(entry.getValue().toString())) {
                                    UMLog.m10994aq(UMLogAnalytics.f3661P, 0, "\\|");
                                    return false;
                                }
                            } else if (!m11100b(entry.getValue().toString())) {
                                UMLog.m10994aq(UMLogAnalytics.f3730j, 0, "\\|");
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
        UMLog.m10994aq(UMLogAnalytics.f3727g, 0, "\\|");
        return false;
    }

    /* renamed from: a */
    public void m11107a(String str, Map<String, Object> map, long j, String str2) {
        String str3;
        try {
            if (!m11109a(str)) {
                UMLog.m10994aq(UMLogAnalytics.f3726f, 0, "\\|");
            } else if (m11099b(map)) {
                if (map.size() > 100) {
                    MLog.m10364e("map size is " + map.size() + ", please check");
                } else if (Arrays.asList(UContent.f3498aD).contains(str)) {
                    MLog.m10364e("key is " + str + ", please check key, illegal");
                    UMLog.m10994aq(UMLogAnalytics.f3722b, 0, "\\|");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", str);
                    jSONObject.put("ts", System.currentTimeMillis());
                    if (j > 0) {
                        jSONObject.put(UContent.f3489V, j);
                    }
                    jSONObject.put("__t", UMStoreManager.f3626a);
                    ULog.m10328i("befort ekv map, event is " + jSONObject.toString());
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!Arrays.asList(UContent.f3498aD).contains(entry.getKey())) {
                            Object value = entry.getValue();
                            if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof Float) && !(value instanceof Double)) {
                                if (!value.getClass().isArray()) {
                                    MLog.m10364e("please check key or value, illegal type!");
                                    return;
                                } else if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    if (iArr.length > 10) {
                                        MLog.m10364e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray = new JSONArray();
                                    for (int i : iArr) {
                                        jSONArray.put(i);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray);
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    if (dArr.length > 10) {
                                        MLog.m10364e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray2 = new JSONArray();
                                    for (double d : dArr) {
                                        jSONArray2.put(d);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray2);
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    if (jArr.length > 10) {
                                        MLog.m10364e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray3 = new JSONArray();
                                    for (long j2 : jArr) {
                                        jSONArray3.put(j2);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray3);
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    if (fArr.length > 10) {
                                        MLog.m10364e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray4 = new JSONArray();
                                    for (float f : fArr) {
                                        jSONArray4.put(f);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray4);
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    if (sArr.length > 10) {
                                        MLog.m10364e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray5 = new JSONArray();
                                    for (short s : sArr) {
                                        jSONArray5.put((int) s);
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray5);
                                } else if (value instanceof String[]) {
                                    String[] strArr = (String[]) value;
                                    if (strArr.length > 10) {
                                        MLog.m10364e("please check key or value, size overlength!");
                                        return;
                                    }
                                    JSONArray jSONArray6 = new JSONArray();
                                    for (int i2 = 0; i2 < strArr.length; i2++) {
                                        if (strArr[i2] == null) {
                                            MLog.m10364e("please check array, null item!");
                                            return;
                                        } else if (m11100b(strArr[i2])) {
                                            jSONArray6.put(strArr[i2]);
                                        } else {
                                            return;
                                        }
                                    }
                                    jSONObject.put(entry.getKey(), jSONArray6);
                                } else {
                                    MLog.m10364e("please check key or value, illegal type!");
                                    return;
                                }
                            }
                            jSONObject.put(entry.getKey(), value);
                        } else {
                            UMLog.m10994aq(UMLogAnalytics.f3725e, 0, "\\|");
                            return;
                        }
                    }
                    if (UMGlobalContext.getInstance().isMainProcess(f3821g)) {
                        str3 = SessionIdManager.m11068a().m11057d(UMGlobalContext.getAppContext(f3821g));
                    } else {
                        str3 = SessionIdManager.m11068a().m11064a(UMGlobalContext.getAppContext(f3821g), jSONObject.getLong("ts"));
                    }
                    if (TextUtils.isEmpty(str3)) {
                        str3 = f3820f;
                    }
                    jSONObject.put("__i", str3);
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str2);
                            if (jSONObject2.length() > 0) {
                                jSONObject.put(UContent.f3517ar, jSONObject2);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    jSONObject.put(UContent.f3502ac, 0);
                    jSONObject.put(UContent.f3503ad, UMGlobalContext.getInstance().getProcessName(f3821g));
                    m11111a();
                    JSONObject jSONObject3 = this.f3826h;
                    if (jSONObject3 != null && jSONObject3.has(str) && !((Boolean) this.f3826h.get(str)).booleanValue()) {
                        jSONObject.put(UContent.f3491X, 1);
                        this.f3826h.put(str, true);
                        m11098c(f3821g);
                    }
                    ULog.m10328i("----->>>>>ekv event json is " + jSONObject.toString());
                    Context context = f3821g;
                    UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3779a, CoreProtocol.getInstance(context), jSONObject);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m11106a(String str, Map<String, Object> map, String str2) {
        try {
            if (m11109a(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put(UContent.f3489V, 0);
                jSONObject.put("__t", UMStoreManager.f3627b);
                ULog.m10328i("befort gkv map, event is " + jSONObject.toString());
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                for (int i = 0; i < 10 && it.hasNext(); i++) {
                    Map.Entry<String, Object> next = it.next();
                    if (!UContent.f3491X.equals(next.getKey()) && !UContent.f3489V.equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                        Object value = next.getValue();
                        if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                            jSONObject.put(next.getKey(), value);
                        }
                    }
                }
                String d = SessionIdManager.m11068a().m11057d(UMGlobalContext.getAppContext(f3821g));
                if (TextUtils.isEmpty(d)) {
                    d = f3820f;
                }
                jSONObject.put("__i", d);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(UContent.f3517ar, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                jSONObject.put(UContent.f3502ac, 0);
                jSONObject.put(UContent.f3503ad, UMGlobalContext.getInstance().getProcessName(f3821g));
                ULog.m10328i("----->>>>>gkv event json is " + jSONObject.toString());
                Context context = f3821g;
                UMWorkDispatch.sendEvent(context, CoreProtocolImpl.C0635a.f3780b, CoreProtocol.getInstance(context), jSONObject);
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    private void m11111a() {
        try {
            String imprintProperty = UMEnvelopeBuild.imprintProperty(f3821g, "track_list", "");
            if (!TextUtils.isEmpty(imprintProperty)) {
                String[] split = imprintProperty.split("!");
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                if (this.f3826h != null) {
                    for (String str : split) {
                        String subStr = HelperUtils.subStr(str, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                        if (this.f3826h.has(subStr)) {
                            jSONObject.put(subStr, this.f3826h.get(subStr));
                        }
                    }
                }
                this.f3826h = new JSONObject();
                if (split.length >= 10) {
                    while (i < 10) {
                        m11105a(split[i], jSONObject);
                        i++;
                    }
                } else {
                    while (i < split.length) {
                        m11105a(split[i], jSONObject);
                        i++;
                    }
                }
                m11098c(f3821g);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m11105a(String str, JSONObject jSONObject) {
        String subStr = HelperUtils.subStr(str, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        if (jSONObject.has(subStr)) {
            m11104a(subStr, ((Boolean) jSONObject.get(subStr)).booleanValue());
        } else {
            m11104a(subStr, false);
        }
    }

    /* renamed from: a */
    private void m11104a(String str, boolean z) {
        try {
            if (!UContent.f3491X.equals(str) && !UContent.f3489V.equals(str) && !"id".equals(str) && !"ts".equals(str) && !this.f3826h.has(str)) {
                this.f3826h.put(str, z);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m11103a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    m11111a();
                    JSONObject jSONObject = this.f3826h;
                    if (jSONObject == null) {
                        this.f3826h = new JSONObject();
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            JSONObject jSONObject2 = this.f3826h;
                            if (jSONObject2 != null) {
                                if (jSONObject2.length() >= 5) {
                                    break;
                                }
                            } else {
                                this.f3826h = new JSONObject();
                            }
                            String str = list.get(i);
                            if (!TextUtils.isEmpty(str)) {
                                m11104a(HelperUtils.subStr(str, RecyclerView.AbstractC0155d0.FLAG_IGNORE), false);
                            }
                        }
                        m11098c(f3821g);
                        return;
                    } else if (jSONObject.length() >= 5) {
                        MLog.m10370d("already setFistLaunchEvent, igone.");
                        return;
                    } else {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            if (this.f3826h.length() >= 5) {
                                MLog.m10370d(" add setFistLaunchEvent over.");
                                return;
                            } else {
                                m11104a(HelperUtils.subStr(list.get(i2), RecyclerView.AbstractC0155d0.FLAG_IGNORE), false);
                            }
                        }
                        m11098c(f3821g);
                        return;
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.m10994aq(UMLogAnalytics.f3706ak, 0, "\\|");
    }

    /* renamed from: a */
    private JSONObject m11102a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (key != null) {
                        String subStr = HelperUtils.subStr(key, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                        Object value = entry.getValue();
                        if (value != null) {
                            int i = 0;
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    JSONArray jSONArray = new JSONArray();
                                    while (i < iArr.length) {
                                        jSONArray.put(iArr[i]);
                                        i++;
                                    }
                                    jSONObject.put(subStr, jSONArray);
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    JSONArray jSONArray2 = new JSONArray();
                                    while (i < dArr.length) {
                                        jSONArray2.put(dArr[i]);
                                        i++;
                                    }
                                    jSONObject.put(subStr, jSONArray2);
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    JSONArray jSONArray3 = new JSONArray();
                                    while (i < jArr.length) {
                                        jSONArray3.put(jArr[i]);
                                        i++;
                                    }
                                    jSONObject.put(subStr, jSONArray3);
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    JSONArray jSONArray4 = new JSONArray();
                                    while (i < fArr.length) {
                                        jSONArray4.put(fArr[i]);
                                        i++;
                                    }
                                    jSONObject.put(subStr, jSONArray4);
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    JSONArray jSONArray5 = new JSONArray();
                                    while (i < sArr.length) {
                                        jSONArray5.put((int) sArr[i]);
                                        i++;
                                    }
                                    jSONObject.put(subStr, jSONArray5);
                                }
                            } else if (value instanceof List) {
                                List list = (List) value;
                                JSONArray jSONArray6 = new JSONArray();
                                while (i < list.size()) {
                                    Object obj = list.get(i);
                                    if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                                        jSONArray6.put(list.get(i));
                                    }
                                    i++;
                                }
                                if (jSONArray6.length() > 0) {
                                    jSONObject.put(subStr, jSONArray6);
                                }
                            } else if (value instanceof String) {
                                jSONObject.put(subStr, HelperUtils.subStr(value.toString(), 256));
                            } else {
                                if (!(value instanceof Long) && !(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Short)) {
                                    MLog.m10364e("The param has not support type. please check !");
                                }
                                jSONObject.put(subStr, value);
                            }
                        }
                    }
                } catch (Exception e) {
                    MLog.m10360e(e);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private boolean m11109a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.m10364e("key is " + str + ", please check key, illegal");
        return false;
    }
}
