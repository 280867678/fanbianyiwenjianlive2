package cn.jiguang.p101bg;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bg.d */
/* loaded from: classes.dex */
public class C1061d {

    /* renamed from: a */
    final C1065g f5663a;

    /* renamed from: b */
    int f5664b;

    /* renamed from: c */
    long f5665c;

    /* renamed from: d */
    long f5666d;

    /* renamed from: e */
    int f5667e;

    public C1061d(C1065g gVar) {
        this.f5663a = gVar;
    }

    /* renamed from: a */
    public static C1061d m20206a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C1061d dVar = new C1061d(new C1065g(jSONObject.getString("ip"), jSONObject.getInt("port")));
            dVar.f5664b = jSONObject.optInt("status");
            dVar.f5665c = jSONObject.optLong("fetch_time");
            dVar.f5666d = jSONObject.optLong("cost");
            dVar.f5667e = jSONObject.optInt("prefer");
            return dVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m20207a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ip", this.f5663a.f5672a);
            jSONObject.put("port", this.f5663a.f5673b);
            jSONObject.put("status", this.f5664b);
            jSONObject.put("fetch_time", this.f5665c);
            jSONObject.put("cost", this.f5666d);
            jSONObject.put("prefer", this.f5667e);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061d)) {
            return false;
        }
        C1061d dVar = (C1061d) obj;
        if (this.f5664b != dVar.f5664b || this.f5665c != dVar.f5665c || this.f5666d != dVar.f5666d || this.f5667e != dVar.f5667e) {
            return false;
        }
        C1065g gVar = this.f5663a;
        return gVar != null ? gVar.equals(dVar.f5663a) : dVar.f5663a == null;
    }

    public int hashCode() {
        C1065g gVar = this.f5663a;
        int hashCode = gVar != null ? gVar.hashCode() : 0;
        long j = this.f5665c;
        long j2 = this.f5666d;
        return (((((((hashCode * 31) + this.f5664b) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f5667e;
    }

    public String toString() {
        return "IpInfo{ipPort=" + this.f5663a + ", status=" + this.f5664b + ", fetchTime=" + this.f5665c + ", cost=" + this.f5666d + ", prefer=" + this.f5667e + '}';
    }
}
