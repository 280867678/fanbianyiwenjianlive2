package com.pm.liquidlink.a;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONObject;

public class b implements Serializable {
    private String a;
    private String b;
    private String c;

    public b() {
        String str = "";
        this.a = str;
        this.b = str;
        this.c = str;
    }

    public static b d(String str) {
        b bVar = new b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        str = "market";
        if (jSONObject.has(str)) {
            bVar.a(jSONObject.optString(str));
        }
        str = "channelCode";
        if (jSONObject.has(str)) {
            bVar.b(jSONObject.optString(str));
        }
        str = "bind";
        if (jSONObject.has(str)) {
            bVar.c(jSONObject.optString(str));
        }
        return bVar;
    }

    public String a() {
        return this.b;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        return this.c;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.c = str;
    }
}
