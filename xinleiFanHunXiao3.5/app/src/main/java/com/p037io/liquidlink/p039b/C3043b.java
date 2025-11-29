package com.p037io.liquidlink.p039b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.b.b */
/* loaded from: classes7.dex */
public class C3043b {

    /* renamed from: a */
    private Boolean f1254a;

    /* renamed from: b */
    private Boolean f1255b;

    /* renamed from: c */
    private Boolean f1256c;

    /* renamed from: d */
    private Boolean f1257d;

    /* renamed from: e */
    private Long f1258e;

    /* renamed from: f */
    private String f1259f;

    /* renamed from: g */
    private List f1260g = new ArrayList();

    /* renamed from: b */
    public static C3043b m1482b(String str) {
        C3043b bVar = new C3043b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("wakeupStatsEnabled")) {
                bVar.m1487a(Boolean.valueOf(jSONObject.optBoolean("wakeupStatsEnabled", true)));
            }
            if (jSONObject.has("aliveStatsEnabled")) {
                bVar.m1480c(Boolean.valueOf(jSONObject.optBoolean("aliveStatsEnabled", true)));
            }
            if (jSONObject.has("registerStatsEnabled")) {
                bVar.m1483b(Boolean.valueOf(jSONObject.optBoolean("registerStatsEnabled", true)));
            }
            if (jSONObject.has("eventStatsEnabled")) {
                bVar.m1480c(Boolean.valueOf(jSONObject.optBoolean("eventStatsEnabled", true)));
            }
            if (jSONObject.has("reportPeriod")) {
                bVar.m1486a(Long.valueOf(jSONObject.optLong("reportPeriod")));
            }
            if (jSONObject.has("installId")) {
                bVar.m1485a(jSONObject.optString("installId"));
            }
        } catch (JSONException unused) {
        }
        return bVar;
    }

    /* renamed from: d */
    private boolean m1478d(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: a */
    public Boolean m1490a() {
        return this.f1254a;
    }

    /* renamed from: a */
    public void m1489a(AbstractC3042a aVar) {
        this.f1260g.add(aVar);
    }

    /* renamed from: a */
    public void m1488a(C3043b bVar) {
        this.f1254a = bVar.m1490a();
        this.f1255b = bVar.m1479d();
        this.f1256c = bVar.m1481c();
        this.f1257d = bVar.m1479d();
        this.f1258e = bVar.m1475g();
        this.f1259f = bVar.m1474h();
    }

    /* renamed from: a */
    public void m1487a(Boolean bool) {
        this.f1254a = bool;
    }

    /* renamed from: a */
    public void m1486a(Long l) {
        this.f1258e = l;
    }

    /* renamed from: a */
    public void m1485a(String str) {
        this.f1259f = str;
    }

    /* renamed from: b */
    public void m1483b(Boolean bool) {
        this.f1256c = bool;
    }

    /* renamed from: b */
    public boolean m1484b() {
        return m1478d(this.f1254a);
    }

    /* renamed from: c */
    public Boolean m1481c() {
        return this.f1256c;
    }

    /* renamed from: c */
    public void m1480c(Boolean bool) {
        this.f1257d = bool;
    }

    /* renamed from: d */
    public Boolean m1479d() {
        return this.f1257d;
    }

    /* renamed from: e */
    public boolean m1477e() {
        return m1478d(this.f1257d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3043b.class != obj.getClass()) {
            return false;
        }
        C3043b bVar = (C3043b) obj;
        Boolean bool = this.f1254a;
        if (bool == null ? bVar.f1254a != null : !bool.equals(bVar.f1254a)) {
            return false;
        }
        Boolean bool2 = this.f1255b;
        if (bool2 == null ? bVar.f1255b != null : !bool2.equals(bVar.f1255b)) {
            return false;
        }
        Boolean bool3 = this.f1256c;
        if (bool3 == null ? bVar.f1256c != null : !bool3.equals(bVar.f1256c)) {
            return false;
        }
        Boolean bool4 = this.f1257d;
        if (bool4 == null ? bVar.f1257d != null : !bool4.equals(bVar.f1257d)) {
            return false;
        }
        Long l = this.f1258e;
        if (l == null ? bVar.f1258e != null : !l.equals(bVar.f1258e)) {
            return false;
        }
        String str = this.f1259f;
        String str2 = bVar.f1259f;
        return str != null ? str.equals(str2) : str2 == null;
    }

    /* renamed from: f */
    public boolean m1476f() {
        return m1478d(this.f1256c);
    }

    /* renamed from: g */
    public Long m1475g() {
        return this.f1258e;
    }

    /* renamed from: h */
    public String m1474h() {
        return this.f1259f;
    }

    public int hashCode() {
        Boolean bool = this.f1254a;
        int i = 0;
        int hashCode = (bool != null ? bool.hashCode() : 0) * 31;
        Boolean bool2 = this.f1255b;
        int hashCode2 = (hashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.f1256c;
        int hashCode3 = (hashCode2 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.f1257d;
        int hashCode4 = (hashCode3 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Long l = this.f1258e;
        int hashCode5 = (hashCode4 + (l != null ? l.hashCode() : 0)) * 31;
        String str = this.f1259f;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode5 + i;
    }

    /* renamed from: i */
    public void m1473i() {
        for (AbstractC3042a aVar : this.f1260g) {
            aVar.mo1395a(this);
        }
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wakeupStatsEnabled", this.f1254a);
            jSONObject.put("registerStatsEnabled", this.f1256c);
            jSONObject.put("eventStatsEnabled", this.f1257d);
            jSONObject.put("reportPeriod", this.f1258e);
            jSONObject.put("installId", this.f1259f);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }
}
