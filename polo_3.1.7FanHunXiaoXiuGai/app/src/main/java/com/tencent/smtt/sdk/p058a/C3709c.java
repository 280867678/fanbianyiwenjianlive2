package com.tencent.smtt.sdk.p058a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.c */
/* loaded from: classes2.dex */
public class C3709c {

    /* renamed from: a */
    public String f11074a;

    /* renamed from: b */
    public String f11075b;

    /* renamed from: c */
    public Integer f11076c;

    /* renamed from: d */
    public String f11077d;

    /* renamed from: e */
    public String f11078e;

    /* renamed from: f */
    public Integer f11079f;

    /* renamed from: g */
    public Integer f11080g;

    /* renamed from: h */
    public List<Integer> f11081h;

    /* renamed from: a */
    public String m11815a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f11074a)) {
                jSONObject2.put("PP", this.f11074a);
            }
            if (!TextUtils.isEmpty(this.f11075b)) {
                jSONObject2.put("PPVN", this.f11075b);
            }
            if (this.f11076c != null) {
                jSONObject2.put("ADRV", this.f11076c);
            }
            if (!TextUtils.isEmpty(this.f11077d)) {
                jSONObject2.put("MODEL", this.f11077d);
            }
            if (!TextUtils.isEmpty(this.f11078e)) {
                jSONObject2.put("NAME", this.f11078e);
            }
            if (this.f11079f != null) {
                jSONObject2.put("SDKVC", this.f11079f);
            }
            if (this.f11080g != null) {
                jSONObject2.put("COMPVC", this.f11080g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f11081h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f11081h.size(); i++) {
                    jSONArray.put(this.f11081h.get(i));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public void m11814a(Integer num) {
        this.f11076c = num;
    }

    /* renamed from: a */
    public void m11813a(String str) {
        this.f11074a = str;
    }

    /* renamed from: a */
    public void m11812a(List<Integer> list) {
        this.f11081h = list;
    }

    /* renamed from: b */
    public void m11811b(String str) {
        this.f11075b = str;
    }

    /* renamed from: c */
    public void m11810c(String str) {
        this.f11077d = str;
    }
}
