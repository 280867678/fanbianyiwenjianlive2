package cn.jiguang.common.app.entity;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.common.app.entity.a */
/* loaded from: classes.dex */
public class C1160a {

    /* renamed from: a */
    public String f6013a;

    /* renamed from: b */
    public long f6014b;

    /* renamed from: c */
    public int f6015c;

    /* renamed from: d */
    public List<Long> f6016d = new ArrayList();

    /* renamed from: e */
    public List<String> f6017e = new ArrayList();

    /* renamed from: f */
    public List<Long> f6018f = new ArrayList();

    /* renamed from: a */
    public static C1160a m19668a(String str) {
        C1160a aVar = new C1160a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.f6013a = jSONObject.optString("pkg");
            aVar.f6015c = jSONObject.optInt("launch_cnt");
            aVar.f6014b = jSONObject.optLong("active_duration");
            aVar.f6016d = m19664c(jSONObject.optString("active_time"));
            aVar.f6018f = m19664c(jSONObject.optString("traffic_usage"));
            aVar.f6017e = m19665b(jSONObject.optString("page_name"));
        } catch (Throwable unused) {
        }
        return aVar;
    }

    /* renamed from: a */
    private static CharSequence m19669a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }

    /* renamed from: a */
    private static String m19667a(Collection<?> collection, String str) {
        StringBuilder sb = new StringBuilder();
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            sb.append(str);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static List<String> m19665b(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        Collections.addAll(arrayList, str.split(ContainerUtils.FIELD_DELIMITER));
        return arrayList;
    }

    /* renamed from: c */
    private static List<Long> m19664c(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : str.split(ContainerUtils.FIELD_DELIMITER)) {
            arrayList.add(Long.valueOf(Long.parseLong(str2)));
        }
        return arrayList;
    }

    /* renamed from: a */
    public JSONObject m19670a(int i) {
        try {
            return new JSONObject().put("pkg", m19669a(this.f6013a, i)).put("active_time", m19667a(this.f6016d, ContainerUtils.FIELD_DELIMITER)).put("active_duration", this.f6014b).put("launch_cnt", this.f6015c).put("page_name", m19667a(this.f6017e, ContainerUtils.FIELD_DELIMITER)).put("traffic_usage", m19667a(this.f6018f, ContainerUtils.FIELD_DELIMITER));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public JSONObject m19666b(int i) {
        try {
            if (this.f6014b == 0 && this.f6016d.isEmpty() && this.f6017e.isEmpty()) {
                return null;
            }
            JSONObject put = new JSONObject().put("pkg", m19669a(this.f6013a, i));
            if (this.f6014b > 0) {
                put.put("active_duration", this.f6014b);
            }
            if (this.f6016d.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (Long l : this.f6016d) {
                    long longValue = l.longValue();
                    if (longValue > 0) {
                        jSONArray.put(longValue);
                    }
                }
                put.put("active_time", jSONArray);
            }
            if (this.f6017e.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str : this.f6017e) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray2.put(str);
                    }
                }
                put.put("page_name", jSONArray2);
            }
            return put;
        } catch (Throwable unused) {
            return null;
        }
    }
}
