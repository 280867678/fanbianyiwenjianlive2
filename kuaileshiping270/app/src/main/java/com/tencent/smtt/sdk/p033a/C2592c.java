package com.tencent.smtt.sdk.p033a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.c */
/* loaded from: classes4.dex */
public class C2592c {

    /* renamed from: a */
    public String f1639a;

    /* renamed from: b */
    public String f1640b;

    /* renamed from: c */
    public Integer f1641c;

    /* renamed from: d */
    public String f1642d;

    /* renamed from: e */
    public String f1643e;

    /* renamed from: f */
    public Integer f1644f;

    /* renamed from: g */
    public Integer f1645g;

    /* renamed from: h */
    public List<Integer> f1646h;

    /* renamed from: a */
    public String m714a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f1639a)) {
                jSONObject2.put("PP", this.f1639a);
            }
            if (!TextUtils.isEmpty(this.f1640b)) {
                jSONObject2.put("PPVN", this.f1640b);
            }
            if (this.f1641c != null) {
                jSONObject2.put("ADRV", this.f1641c);
            }
            if (!TextUtils.isEmpty(this.f1642d)) {
                jSONObject2.put("MODEL", this.f1642d);
            }
            if (!TextUtils.isEmpty(this.f1643e)) {
                jSONObject2.put("NAME", this.f1643e);
            }
            if (this.f1644f != null) {
                jSONObject2.put("SDKVC", this.f1644f);
            }
            if (this.f1645g != null) {
                jSONObject2.put("COMPVC", this.f1645g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f1646h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f1646h.size(); i++) {
                    jSONArray.put(this.f1646h.get(i));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public void m713a(Integer num) {
        this.f1641c = num;
    }

    /* renamed from: a */
    public void m712a(String str) {
        this.f1639a = str;
    }

    /* renamed from: a */
    public void m711a(List<Integer> list) {
        this.f1646h = list;
    }

    /* renamed from: b */
    public void m710b(Integer num) {
        this.f1644f = num;
    }

    /* renamed from: b */
    public void m709b(String str) {
        this.f1640b = str;
    }

    /* renamed from: c */
    public void m708c(Integer num) {
        this.f1645g = num;
    }

    /* renamed from: c */
    public void m707c(String str) {
        this.f1642d = str;
    }

    /* renamed from: d */
    public void m706d(String str) {
        this.f1643e = str;
    }
}
