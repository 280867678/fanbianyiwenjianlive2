package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.vchannel.b */
/* loaded from: classes.dex */
public class C6776b {

    /* renamed from: b */
    private String f25420b;

    /* renamed from: a */
    private String f25419a = "_$unknown";

    /* renamed from: c */
    private long f25421c = 0;

    /* renamed from: d */
    private long f25422d = 0;

    /* renamed from: e */
    private String f25423e = C6775a.f25418j;

    /* renamed from: f */
    private Map<String, Object> f25424f = null;

    public C6776b(Context context) {
        this.f25420b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    /* renamed from: a */
    public String mo24283a() {
        return this.f25419a;
    }

    /* renamed from: a */
    public void mo24284a(long j) {
        this.f25421c = j;
    }

    /* renamed from: a */
    public void mo24285a(String str) {
        this.f25419a = str;
    }

    /* renamed from: a */
    public void mo24286a(Map<String, Object> map) {
        this.f25424f = map;
    }

    /* renamed from: b */
    public long mo24287b() {
        return this.f25421c;
    }

    /* renamed from: c */
    public Map<String, Object> mo24288c() {
        return this.f25424f;
    }

    /* renamed from: d */
    public JSONObject mo24289d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f25419a);
            jSONObject.put("pn", this.f25420b);
            jSONObject.put("ds", this.f25422d);
            jSONObject.put("ts", this.f25421c);
            Map<String, Object> map = this.f25424f;
            if (map != null && map.size() > 0) {
                for (String str : this.f25424f.keySet()) {
                    jSONObject.put(str, this.f25424f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f25423e, jSONArray);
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
        sb.append("id:" + this.f25419a + ",");
        sb.append("pn:" + this.f25420b + ",");
        sb.append("ts:" + this.f25421c + ",");
        Map<String, Object> map = this.f25424f;
        if (map != null && map.size() > 0) {
            for (String str : this.f25424f.keySet()) {
                sb.append(this.f25424f.get(str) == null ? str + ": null," : str + ": " + obj.toString() + ",");
            }
        }
        sb.append("ds:" + this.f25422d + "]");
        return sb.toString();
    }
}
