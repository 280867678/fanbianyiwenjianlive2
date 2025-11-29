package com.pm.liquidlink.p088b;

import android.support.p002v4.app.NotificationCompat;
import org.json.JSONObject;

/* renamed from: com.pm.liquidlink.b.b */
public class C2712b {

    /* renamed from: a */
    private EnumC2713c f1790a;

    /* renamed from: b */
    private int f1791b;

    /* renamed from: c */
    private String f1792c;

    /* renamed from: d */
    private String f1793d;

    /* renamed from: e */
    private String f1794e;

    public C2712b() {
    }

    public C2712b(EnumC2713c cVar, int i) {
        this.f1790a = cVar;
        this.f1791b = i;
    }

    /* renamed from: a */
    public static C2712b m2078a(String str) {
        String str2;
        C2712b bVar = new C2712b();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("config") && !jSONObject.isNull("config")) {
            bVar.mo39774d(jSONObject.optString("config"));
        }
        int optInt = jSONObject.optInt("code", -2);
        if (optInt == 0) {
            bVar.mo39768a(EnumC2713c.SUCCESS);
            bVar.mo39767a(0);
            if (jSONObject.has("body") && !jSONObject.isNull("body")) {
                bVar.mo39772c(jSONObject.optString("body"));
            }
            if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE) && !jSONObject.isNull(NotificationCompat.CATEGORY_MESSAGE)) {
                str2 = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            }
            return bVar;
        }
        bVar.mo39768a(EnumC2713c.ERROR);
        bVar.mo39767a(-2);
        str2 = optInt + " : " + jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
        bVar.mo39770b(str2);
        return bVar;
    }

    /* renamed from: a */
    public EnumC2713c mo39766a() {
        return this.f1790a;
    }

    /* renamed from: a */
    public void mo39767a(int i) {
        this.f1791b = i;
    }

    /* renamed from: a */
    public void mo39768a(EnumC2713c cVar) {
        this.f1790a = cVar;
    }

    /* renamed from: b */
    public int mo39769b() {
        return this.f1791b;
    }

    /* renamed from: b */
    public void mo39770b(String str) {
        this.f1793d = str;
    }

    /* renamed from: c */
    public String mo39771c() {
        return this.f1793d;
    }

    /* renamed from: c */
    public void mo39772c(String str) {
        this.f1792c = str;
    }

    /* renamed from: d */
    public String mo39773d() {
        return this.f1792c;
    }

    /* renamed from: d */
    public void mo39774d(String str) {
        this.f1794e = str;
    }

    /* renamed from: e */
    public String mo39775e() {
        return this.f1794e;
    }

    public String toString() {
        return "{" + "\"type\":" + this.f1790a + ",\"code\":" + this.f1791b + ",\"body\":\"" + this.f1792c + '\"' + ",\"errMsg\":\"" + this.f1793d + '\"' + ",\"config\":\"" + this.f1794e + '\"' + '}';
    }
}
