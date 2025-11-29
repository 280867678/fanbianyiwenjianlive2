package com.tencent.smtt.sdk.p128a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.c */
/* loaded from: classes9.dex */
public class C8547c {

    /* renamed from: a */
    private String f3669a;

    /* renamed from: b */
    private String f3670b;

    /* renamed from: c */
    private Integer f3671c;

    /* renamed from: d */
    private String f3672d;

    /* renamed from: e */
    private String f3673e;

    /* renamed from: f */
    private Integer f3674f;

    /* renamed from: g */
    private Integer f3675g;

    /* renamed from: h */
    private List<Integer> f3676h;

    /* renamed from: a */
    public String m875a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f3669a)) {
                jSONObject2.put("PP", this.f3669a);
            }
            if (!TextUtils.isEmpty(this.f3670b)) {
                jSONObject2.put("PPVN", this.f3670b);
            }
            if (this.f3671c != null) {
                jSONObject2.put("ADRV", this.f3671c);
            }
            if (!TextUtils.isEmpty(this.f3672d)) {
                jSONObject2.put("MODEL", this.f3672d);
            }
            if (!TextUtils.isEmpty(this.f3673e)) {
                jSONObject2.put("NAME", this.f3673e);
            }
            if (this.f3674f != null) {
                jSONObject2.put("SDKVC", this.f3674f);
            }
            if (this.f3675g != null) {
                jSONObject2.put("COMPVC", this.f3675g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f3676h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f3676h.size(); i++) {
                    jSONArray.put(this.f3676h.get(i));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public void m874a(Integer num) {
        this.f3671c = num;
    }

    /* renamed from: a */
    public void m873a(String str) {
        this.f3669a = str;
    }

    /* renamed from: a */
    public void m872a(List<Integer> list) {
        this.f3676h = list;
    }

    /* renamed from: b */
    public void m871b(String str) {
        this.f3670b = str;
    }

    /* renamed from: c */
    public void m870c(String str) {
        this.f3672d = str;
    }
}
