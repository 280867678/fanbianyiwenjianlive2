package com.io.liquidlink.p066a;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.a.c */
public class C2058c {

    /* renamed from: a */
    private String f1426a;

    /* renamed from: b */
    private String f1427b;

    /* renamed from: c */
    private int f1428c;

    /* renamed from: a */
    public static String m1732a(C2058c cVar) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (cVar == null) {
            i = 0;
        } else {
            jSONObject.put("pbText", cVar.f1426a);
            jSONObject.put("pbHtml", cVar.f1427b);
            i = cVar.f1428c;
        }
        try {
            jSONObject.put("pbType", i);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: c */
    public static C2058c m1733c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C2058c cVar = new C2058c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("pbText")) {
                cVar.mo33355a(jSONObject.optString("pbText"));
            }
            if (jSONObject.has("pbHtml")) {
                cVar.mo33358b(jSONObject.optString("pbHtml"));
            }
            if (jSONObject.has("pbType")) {
                cVar.mo33354a(jSONObject.optInt("pbType"));
            }
            return cVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String mo33353a() {
        return this.f1426a;
    }

    /* renamed from: a */
    public void mo33354a(int i) {
        this.f1428c = i;
    }

    /* renamed from: a */
    public void mo33355a(String str) {
        this.f1426a = str;
    }

    /* renamed from: b */
    public String mo33356b() {
        return this.f1427b;
    }

    /* renamed from: b */
    public void mo33357b(int i) {
        this.f1428c = i | this.f1428c;
    }

    /* renamed from: b */
    public void mo33358b(String str) {
        this.f1427b = str;
    }

    /* renamed from: c */
    public int mo33359c() {
        return this.f1428c;
    }

    /* renamed from: c */
    public boolean mo33360c(int i) {
        return (i & this.f1428c) != 0;
    }
}
