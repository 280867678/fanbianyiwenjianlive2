package com.tencent.smtt.sdk.p106a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.c */
public class C4646c {

    /* renamed from: a */
    private String f2419a;

    /* renamed from: b */
    private String f2420b;

    /* renamed from: c */
    private Integer f2421c;

    /* renamed from: d */
    private String f2422d;

    /* renamed from: e */
    private String f2423e;

    /* renamed from: f */
    private Integer f2424f;

    /* renamed from: g */
    private Integer f2425g;

    /* renamed from: h */
    private List<Integer> f2426h;

    /* renamed from: a */
    public String mo52273a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f2419a)) {
                jSONObject2.put("PP", this.f2419a);
            }
            if (!TextUtils.isEmpty(this.f2420b)) {
                jSONObject2.put("PPVN", this.f2420b);
            }
            if (this.f2421c != null) {
                jSONObject2.put("ADRV", this.f2421c);
            }
            if (!TextUtils.isEmpty(this.f2422d)) {
                jSONObject2.put("MODEL", this.f2422d);
            }
            if (!TextUtils.isEmpty(this.f2423e)) {
                jSONObject2.put("NAME", this.f2423e);
            }
            if (this.f2424f != null) {
                jSONObject2.put("SDKVC", this.f2424f);
            }
            if (this.f2425g != null) {
                jSONObject2.put("COMPVC", this.f2425g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f2426h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f2426h.size(); i++) {
                    jSONArray.put(this.f2426h.get(i));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public void mo52274a(Integer num) {
        this.f2421c = num;
    }

    /* renamed from: a */
    public void mo52275a(String str) {
        this.f2419a = str;
    }

    /* renamed from: a */
    public void mo52276a(List<Integer> list) {
        this.f2426h = list;
    }

    /* renamed from: b */
    public void mo52277b(String str) {
        this.f2420b = str;
    }

    /* renamed from: c */
    public void mo52278c(String str) {
        this.f2422d = str;
    }
}
