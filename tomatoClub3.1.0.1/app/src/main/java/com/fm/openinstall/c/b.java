package com.fm.openinstall.c;

import android.support.v4.app.NotificationCompat;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {
    private c a;
    private int b;
    private String c;
    private String d;
    private String e;

    public b() {
    }

    public b(c cVar, int i) {
        this.a = cVar;
        this.b = i;
    }

    public static b d(String str) {
        String str2;
        b bVar = new b();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("config") && !jSONObject.isNull("config")) {
            bVar.c(jSONObject.optString("config"));
        }
        int optInt = jSONObject.optInt("code", -2);
        if (optInt == 0) {
            bVar.a(c.SUCCESS);
            bVar.a(0);
            if (jSONObject.has("body") && !jSONObject.isNull("body")) {
                bVar.b(jSONObject.optString("body"));
            }
            if (jSONObject.has(NotificationCompat.CATEGORY_MESSAGE) && !jSONObject.isNull(NotificationCompat.CATEGORY_MESSAGE)) {
                str2 = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            }
            return bVar;
        }
        bVar.a(c.ERROR);
        bVar.a(-2);
        str2 = optInt + " : " + jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
        bVar.a(str2);
        return bVar;
    }

    public c a() {
        return this.a;
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(c cVar) {
        this.a = cVar;
    }

    public void a(String str) {
        this.d = str;
    }

    public int b() {
        return this.b;
    }

    public void b(String str) {
        this.c = str;
    }

    public String c() {
        return this.d;
    }

    public void c(String str) {
        this.e = str;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.e;
    }
}
