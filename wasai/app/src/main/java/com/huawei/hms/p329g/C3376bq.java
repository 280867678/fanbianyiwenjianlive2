package com.huawei.hms.p329g;

import android.text.TextUtils;
import com.amap.api.fence.GeoFence;
import com.huawei.hms.p329g.C3355az;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.bq */
/* loaded from: classes.dex */
public class C3376bq implements AbstractC3378bs {

    /* renamed from: a */
    private String f15919a;

    /* renamed from: b */
    private String f15920b;

    /* renamed from: c */
    private String f15921c;

    /* renamed from: d */
    private String f15922d;

    /* renamed from: e */
    private String f15923e;

    /* renamed from: f */
    private String f15924f;

    @Override // com.huawei.hms.p329g.AbstractC3378bs
    /* renamed from: a */
    public JSONObject mo8454a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f15919a);
        jSONObject.put("eventtime", this.f15922d);
        jSONObject.put(GeoFence.BUNDLE_KEY_FENCESTATUS, this.f15920b);
        jSONObject.put("event_session_name", this.f15923e);
        jSONObject.put("first_session_event", this.f15924f);
        if (TextUtils.isEmpty(this.f15921c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f15921c));
        return jSONObject;
    }

    /* renamed from: a */
    public void m8469a(String str) {
        this.f15919a = str;
    }

    /* renamed from: a */
    public void m8468a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f15920b = jSONObject.optString(GeoFence.BUNDLE_KEY_FENCESTATUS);
            this.f15921c = jSONObject.optString("properties");
            this.f15921c = C3355az.m8605a().m8604a(C3355az.EnumC3357a.AES).mo8588a(C3393n.m8387a().m8384c(), this.f15921c);
            this.f15919a = jSONObject.optString("type");
            this.f15922d = jSONObject.optString("eventtime");
            this.f15923e = jSONObject.optString("event_session_name");
            this.f15924f = jSONObject.optString("first_session_event");
        }
    }

    /* renamed from: b */
    public String m8467b() {
        return this.f15919a;
    }

    /* renamed from: b */
    public void m8466b(String str) {
        this.f15920b = str;
    }

    /* renamed from: c */
    public String m8465c() {
        return this.f15922d;
    }

    /* renamed from: c */
    public void m8464c(String str) {
        this.f15921c = str;
    }

    /* renamed from: d */
    public JSONObject m8463d() {
        JSONObject a = mo8454a();
        a.put("properties", C3355az.m8605a().m8604a(C3355az.EnumC3357a.AES).mo8584b(C3393n.m8387a().m8384c(), this.f15921c));
        return a;
    }

    /* renamed from: d */
    public void m8462d(String str) {
        this.f15922d = str;
    }

    /* renamed from: e */
    public void m8461e(String str) {
        this.f15923e = str;
    }

    /* renamed from: f */
    public void m8460f(String str) {
        this.f15924f = str;
    }
}
