package com.p037io.liquidlink.p038a;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.io.liquidlink.a.c */
/* loaded from: classes6.dex */
public class C3042c {

    /* renamed from: a */
    private String f1248a;

    /* renamed from: b */
    private String f1249b;

    /* renamed from: c */
    private int f1250c;

    /* renamed from: a */
    public static String m1637a(C3042c cVar) {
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
    public static C3042c m1630c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C3042c cVar = new C3042c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("pbText")) {
                cVar.m1636a(jSONObject.optString("pbText"));
            }
            if (jSONObject.has("pbHtml")) {
                cVar.m1633b(jSONObject.optString("pbHtml"));
            }
            if (jSONObject.has("pbType")) {
                cVar.m1638a(jSONObject.optInt("pbType"));
            }
            return cVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m1639a() {
        return this.f1248a;
    }

    /* renamed from: a */
    public void m1638a(int i) {
        this.f1250c = i;
    }

    /* renamed from: a */
    public void m1636a(String str) {
        this.f1248a = str;
    }

    /* renamed from: b */
    public String m1635b() {
        return this.f1249b;
    }

    /* renamed from: b */
    public void m1634b(int i) {
        this.f1250c = i | this.f1250c;
    }

    /* renamed from: b */
    public void m1633b(String str) {
        this.f1249b = str;
    }

    /* renamed from: c */
    public int m1632c() {
        return this.f1250c;
    }

    /* renamed from: c */
    public boolean m1631c(int i) {
        return (i & this.f1250c) != 0;
    }
}
