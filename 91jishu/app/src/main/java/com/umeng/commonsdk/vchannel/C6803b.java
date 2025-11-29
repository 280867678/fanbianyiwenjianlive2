package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.vchannel.b */
/* loaded from: classes.dex */
public class C6803b {

    /* renamed from: b */
    private String f28269b;

    /* renamed from: a */
    private String f28268a = "_$unknown";

    /* renamed from: c */
    private long f28270c = 0;

    /* renamed from: d */
    private long f28271d = 0;

    /* renamed from: e */
    private String f28272e = C6802a.f28267j;

    /* renamed from: f */
    private Map<String, Object> f28273f = null;

    public C6803b(Context context) {
        this.f28269b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    /* renamed from: a */
    public String m2804a() {
        return this.f28268a;
    }

    /* renamed from: a */
    public void m2803a(long j) {
        this.f28270c = j;
    }

    /* renamed from: a */
    public void m2802a(String str) {
        this.f28268a = str;
    }

    /* renamed from: a */
    public void m2801a(Map<String, Object> map) {
        this.f28273f = map;
    }

    /* renamed from: b */
    public long m2800b() {
        return this.f28270c;
    }

    /* renamed from: c */
    public Map<String, Object> m2799c() {
        return this.f28273f;
    }

    /* renamed from: d */
    public JSONObject m2798d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f28268a);
            jSONObject.put("pn", this.f28269b);
            jSONObject.put("ds", this.f28271d);
            jSONObject.put("ts", this.f28270c);
            Map<String, Object> map = this.f28273f;
            if (map != null && map.size() > 0) {
                for (String str : this.f28273f.keySet()) {
                    jSONObject.put(str, this.f28273f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f28272e, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ekv", jSONArray2);
            return jSONObject3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("[");
        sb.append("id:" + this.f28268a + ",");
        sb.append("pn:" + this.f28269b + ",");
        sb.append("ts:" + this.f28270c + ",");
        Map<String, Object> map = this.f28273f;
        if (map != null && map.size() > 0) {
            for (String str : this.f28273f.keySet()) {
                sb.append(this.f28273f.get(str) == null ? str + ": null," : str + ": " + obj.toString() + ",");
            }
        }
        sb.append("ds:" + this.f28271d + "]");
        return sb.toString();
    }
}
