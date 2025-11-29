package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.vchannel.b */
/* loaded from: classes2.dex */
public class C7145b {

    /* renamed from: b */
    private String f29027b;

    /* renamed from: a */
    private String f29026a = "_$unknown";

    /* renamed from: c */
    private long f29028c = 0;

    /* renamed from: d */
    private long f29029d = 0;

    /* renamed from: e */
    private String f29030e = C7144a.f29025j;

    /* renamed from: f */
    private Map<String, Object> f29031f = null;

    public C7145b(Context context) {
        this.f29027b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    /* renamed from: a */
    public String m2933a() {
        return this.f29026a;
    }

    /* renamed from: a */
    public void m2932a(long j) {
        this.f29028c = j;
    }

    /* renamed from: a */
    public void m2931a(String str) {
        this.f29026a = str;
    }

    /* renamed from: a */
    public void m2930a(Map<String, Object> map) {
        this.f29031f = map;
    }

    /* renamed from: b */
    public long m2929b() {
        return this.f29028c;
    }

    /* renamed from: c */
    public Map<String, Object> m2928c() {
        return this.f29031f;
    }

    /* renamed from: d */
    public JSONObject m2927d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f29026a);
            jSONObject.put("pn", this.f29027b);
            jSONObject.put("ds", this.f29029d);
            jSONObject.put("ts", this.f29028c);
            Map<String, Object> map = this.f29031f;
            if (map != null && map.size() > 0) {
                for (String str : this.f29031f.keySet()) {
                    jSONObject.put(str, this.f29031f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f29030e, jSONArray);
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
        sb.append("id:" + this.f29026a + ",");
        sb.append("pn:" + this.f29027b + ",");
        sb.append("ts:" + this.f29028c + ",");
        Map<String, Object> map = this.f29031f;
        if (map != null && map.size() > 0) {
            for (String str : this.f29031f.keySet()) {
                sb.append(this.f29031f.get(str) == null ? str + ": null," : str + ": " + obj.toString() + ",");
            }
        }
        sb.append("ds:" + this.f29029d + "]");
        return sb.toString();
    }
}
