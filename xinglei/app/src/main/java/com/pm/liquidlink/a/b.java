package com.pm.liquidlink.a;

import android.text.TextUtils;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class b implements Serializable {
    private String a = "";
    private String b = "";
    private String c = "";

    public static b d(String str) {
        b bVar = new b();
        if (TextUtils.isEmpty(str)) {
            return bVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("market")) {
            bVar.a(jSONObject.optString("market"));
        }
        if (jSONObject.has("channelCode")) {
            bVar.b(jSONObject.optString("channelCode"));
        }
        if (jSONObject.has("bind")) {
            bVar.c(jSONObject.optString("bind"));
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
