package com.fm.openinstall.b;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {
    private String a;
    private String b;
    private int c;

    public static String a(a aVar) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (aVar == null) {
            i = 0;
        } else {
            try {
                jSONObject.put("pbText", aVar.a);
                jSONObject.put("pbHtml", aVar.b);
                i = aVar.c;
            } catch (JSONException unused) {
            }
        }
        jSONObject.put("pbType", i);
        return jSONObject.toString();
    }

    public static a c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("pbText")) {
                aVar.a(jSONObject.optString("pbText"));
            }
            if (jSONObject.has("pbHtml")) {
                aVar.b(jSONObject.optString("pbHtml"));
            }
            if (jSONObject.has("pbType")) {
                aVar.a(jSONObject.optInt("pbType"));
            }
            return aVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String a() {
        return this.a;
    }

    public void a(int i) {
        this.c = i;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        return this.b;
    }

    public void b(int i) {
        this.c = i | this.c;
    }

    public void b(String str) {
        this.b = str;
    }

    public int c() {
        return this.c;
    }

    public boolean c(int i) {
        return (i & this.c) != 0;
    }
}
