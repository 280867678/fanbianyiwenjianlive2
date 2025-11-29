package com.io.liquidlink.a;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f512a;

    /* renamed from: b  reason: collision with root package name */
    private String f513b;
    private int c;

    public static String a(c cVar) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (cVar == null) {
            i = 0;
        } else {
            try {
                jSONObject.put("pbText", cVar.f512a);
                jSONObject.put("pbHtml", cVar.f513b);
                i = cVar.c;
            } catch (JSONException unused) {
            }
        }
        jSONObject.put("pbType", i);
        return jSONObject.toString();
    }

    public static c c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        c cVar = new c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("pbText")) {
                cVar.a(jSONObject.optString("pbText"));
            }
            if (jSONObject.has("pbHtml")) {
                cVar.b(jSONObject.optString("pbHtml"));
            }
            if (jSONObject.has("pbType")) {
                cVar.a(jSONObject.optInt("pbType"));
            }
            return cVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String a() {
        return this.f512a;
    }

    public void a(int i) {
        this.c = i;
    }

    public void a(String str) {
        this.f512a = str;
    }

    public String b() {
        return this.f513b;
    }

    public void b(int i) {
        this.c = i | this.c;
    }

    public void b(String str) {
        this.f513b = str;
    }

    public int c() {
        return this.c;
    }

    public boolean c(int i) {
        return (i & this.c) != 0;
    }
}
