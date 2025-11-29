package com.io.liquidlink.p067b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.b.b */
public class C2061b {

    /* renamed from: a */
    private Boolean f1432a;

    /* renamed from: b */
    private Boolean f1433b;

    /* renamed from: c */
    private Boolean f1434c;

    /* renamed from: d */
    private Boolean f1435d;

    /* renamed from: e */
    private Long f1436e;

    /* renamed from: f */
    private String f1437f;

    /* renamed from: g */
    private List f1438g = new ArrayList();

    /* renamed from: b */
    public static C2061b m1749b(String str) {
        C2061b bVar = new C2061b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("wakeupStatsEnabled")) {
                bVar.mo33369a(Boolean.valueOf(jSONObject.optBoolean("wakeupStatsEnabled", true)));
            }
            if (jSONObject.has("aliveStatsEnabled")) {
                bVar.mo33375c(Boolean.valueOf(jSONObject.optBoolean("aliveStatsEnabled", true)));
            }
            if (jSONObject.has("registerStatsEnabled")) {
                bVar.mo33372b(Boolean.valueOf(jSONObject.optBoolean("registerStatsEnabled", true)));
            }
            if (jSONObject.has("eventStatsEnabled")) {
                bVar.mo33375c(Boolean.valueOf(jSONObject.optBoolean("eventStatsEnabled", true)));
            }
            if (jSONObject.has("reportPeriod")) {
                bVar.mo33370a(Long.valueOf(jSONObject.optLong("reportPeriod")));
            }
            if (jSONObject.has("installId")) {
                bVar.mo33371a(jSONObject.optString("installId"));
            }
        } catch (JSONException unused) {
        }
        return bVar;
    }

    /* renamed from: d */
    private boolean m1750d(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: a */
    public Boolean mo33366a() {
        return this.f1432a;
    }

    /* renamed from: a */
    public void mo33367a(AbstractC2060a aVar) {
        this.f1438g.add(aVar);
    }

    /* renamed from: a */
    public void mo33368a(C2061b bVar) {
        this.f1432a = bVar.mo33366a();
        this.f1433b = bVar.mo33376d();
        this.f1434c = bVar.mo33374c();
        this.f1435d = bVar.mo33376d();
        this.f1436e = bVar.mo33380g();
        this.f1437f = bVar.mo33381h();
    }

    /* renamed from: a */
    public void mo33369a(Boolean bool) {
        this.f1432a = bool;
    }

    /* renamed from: a */
    public void mo33370a(Long l) {
        this.f1436e = l;
    }

    /* renamed from: a */
    public void mo33371a(String str) {
        this.f1437f = str;
    }

    /* renamed from: b */
    public void mo33372b(Boolean bool) {
        this.f1434c = bool;
    }

    /* renamed from: b */
    public boolean mo33373b() {
        return m1750d(this.f1432a);
    }

    /* renamed from: c */
    public Boolean mo33374c() {
        return this.f1434c;
    }

    /* renamed from: c */
    public void mo33375c(Boolean bool) {
        this.f1435d = bool;
    }

    /* renamed from: d */
    public Boolean mo33376d() {
        return this.f1435d;
    }

    /* renamed from: e */
    public boolean mo33377e() {
        return m1750d(this.f1435d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2061b.class != obj.getClass()) {
            return false;
        }
        C2061b bVar = (C2061b) obj;
        Boolean bool = this.f1432a;
        if (bool == null ? bVar.f1432a != null : !bool.equals(bVar.f1432a)) {
            return false;
        }
        Boolean bool2 = this.f1433b;
        if (bool2 == null ? bVar.f1433b != null : !bool2.equals(bVar.f1433b)) {
            return false;
        }
        Boolean bool3 = this.f1434c;
        if (bool3 == null ? bVar.f1434c != null : !bool3.equals(bVar.f1434c)) {
            return false;
        }
        Boolean bool4 = this.f1435d;
        if (bool4 == null ? bVar.f1435d != null : !bool4.equals(bVar.f1435d)) {
            return false;
        }
        Long l = this.f1436e;
        if (l == null ? bVar.f1436e != null : !l.equals(bVar.f1436e)) {
            return false;
        }
        String str = this.f1437f;
        String str2 = bVar.f1437f;
        return str != null ? str.equals(str2) : str2 == null;
    }

    /* renamed from: f */
    public boolean mo33379f() {
        return m1750d(this.f1434c);
    }

    /* renamed from: g */
    public Long mo33380g() {
        return this.f1436e;
    }

    /* renamed from: h */
    public String mo33381h() {
        return this.f1437f;
    }

    public int hashCode() {
        Boolean bool = this.f1432a;
        int i = 0;
        int hashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Boolean bool2 = this.f1433b;
        int hashCode2 = (hashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.f1434c;
        int hashCode3 = (hashCode2 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.f1435d;
        int hashCode4 = (hashCode3 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Long l = this.f1436e;
        int hashCode5 = (hashCode4 + (l != null ? l.hashCode() : 0)) * 31;
        String str = this.f1437f;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode5 + i;
    }

    /* renamed from: i */
    public void mo33383i() {
        for (AbstractC2060a aVar : this.f1438g) {
            aVar.mo33365a(this);
        }
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wakeupStatsEnabled", this.f1432a);
            jSONObject.put("registerStatsEnabled", this.f1434c);
            jSONObject.put("eventStatsEnabled", this.f1435d);
            jSONObject.put("reportPeriod", this.f1436e);
            jSONObject.put("installId", this.f1437f);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }
}
