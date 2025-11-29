package com.p037io.liquidlink.p038a;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.a.c */
/* loaded from: classes7.dex */
public class C3040c {

    /* renamed from: a */
    private String f1248a;

    /* renamed from: b */
    private String f1249b;

    /* renamed from: c */
    private int f1250c;

    /* renamed from: a */
    public static String m1510a(C3040c cVar) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (cVar == null) {
            i = 0;
        } else {
            try {
                jSONObject.put("pbText", cVar.f1248a);
                jSONObject.put("pbHtml", cVar.f1249b);
                i = cVar.f1250c;
            } catch (JSONException unused) {
            }
        }
        jSONObject.put("pbType", i);
        return jSONObject.toString();
    }

    /* renamed from: c */
    public static C3040c m1503c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C3040c cVar = new C3040c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("pbText")) {
                cVar.m1509a(jSONObject.optString("pbText"));
            }
            if (jSONObject.has("pbHtml")) {
                cVar.m1506b(jSONObject.optString("pbHtml"));
            }
            if (jSONObject.has("pbType")) {
                cVar.m1511a(jSONObject.optInt("pbType"));
            }
            return cVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m1512a() {
        return this.f1248a;
    }

    /* renamed from: a */
    public void m1511a(int i) {
        this.f1250c = i;
    }

    /* renamed from: a */
    public void m1509a(String str) {
        this.f1248a = str;
    }

    /* renamed from: b */
    public String m1508b() {
        return this.f1249b;
    }

    /* renamed from: b */
    public void m1507b(int i) {
        this.f1250c = i | this.f1250c;
    }

    /* renamed from: b */
    public void m1506b(String str) {
        this.f1249b = str;
    }

    /* renamed from: c */
    public int m1505c() {
        return this.f1250c;
    }

    /* renamed from: c */
    public boolean m1504c(int i) {
        return (i & this.f1250c) != 0;
    }
}
