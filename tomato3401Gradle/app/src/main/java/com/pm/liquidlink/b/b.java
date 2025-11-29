package com.pm.liquidlink.b;

import android.support.v4.app.NotificationCompat;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private c f636a;

    /* renamed from: b  reason: collision with root package name */
    private int f637b;
    private String c;
    private String d;
    private String e;

    public b() {
    }

    public b(c cVar, int i) {
        this.f636a = cVar;
        this.f637b = i;
    }

    public static b a(String str) {
        String str2;
        b bVar = new b();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("config") && !jSONObject.isNull("config")) {
            bVar.d(jSONObject.optString("config"));
        }
        int optInt = jSONObject.optInt("code", -2);
        if (optInt == 0) {
            bVar.a(c.SUCCESS);
            bVar.a(0);
            if (jSONObject.has("body") && !jSONObject.isNull("body")) {
                bVar.c(jSONObject.optString("body"));
            }
            if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE) && !jSONObject.isNull(NotificationCompat.CATEGORY_MESSAGE)) {
                str2 = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            }
            return bVar;
        }
        bVar.a(c.ERROR);
        bVar.a(-2);
        str2 = optInt + " : " + jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
        bVar.b(str2);
        return bVar;
    }

    public c a() {
        return this.f636a;
    }

    public void a(int i) {
        this.f637b = i;
    }

    public void a(c cVar) {
        this.f636a = cVar;
    }

    public int b() {
        return this.f637b;
    }

    public void b(String str) {
        this.d = str;
    }

    public String c() {
        return this.d;
    }

    public void c(String str) {
        this.c = str;
    }

    public String d() {
        return this.c;
    }

    public void d(String str) {
        this.e = str;
    }

    public String e() {
        return this.e;
    }

    public String toString() {
        return "{\"type\":" + this.f636a + ",\"code\":" + this.f637b + ",\"body\":\"" + this.c + "\",\"errMsg\":\"" + this.d + "\",\"config\":\"" + this.e + "\"}";
    }
}
