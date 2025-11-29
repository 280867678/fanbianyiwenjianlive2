package com.tencent.smtt.sdk.p128a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.c */
/* loaded from: classes12.dex */
public class C8541c {

    /* renamed from: a */
    private String f3671a;

    /* renamed from: b */
    private String f3672b;

    /* renamed from: c */
    private Integer f3673c;

    /* renamed from: d */
    private String f3674d;

    /* renamed from: e */
    private String f3675e;

    /* renamed from: f */
    private Integer f3676f;

    /* renamed from: g */
    private Integer f3677g;

    /* renamed from: h */
    private List<Integer> f3678h;

    /* renamed from: a */
    public String m1002a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f3671a)) {
                jSONObject2.put("PP", this.f3671a);
            }
            if (!TextUtils.isEmpty(this.f3672b)) {
                jSONObject2.put("PPVN", this.f3672b);
            }
            if (this.f3673c != null) {
                jSONObject2.put("ADRV", this.f3673c);
            }
            if (!TextUtils.isEmpty(this.f3674d)) {
                jSONObject2.put("MODEL", this.f3674d);
            }
            if (!TextUtils.isEmpty(this.f3675e)) {
                jSONObject2.put("NAME", this.f3675e);
            }
            if (this.f3676f != null) {
                jSONObject2.put("SDKVC", this.f3676f);
            }
            if (this.f3677g != null) {
                jSONObject2.put("COMPVC", this.f3677g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f3678h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f3678h.size(); i++) {
                    jSONArray.put(this.f3678h.get(i));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public void m1001a(Integer num) {
        this.f3673c = num;
    }

    /* renamed from: a */
    public void m1000a(String str) {
        this.f3671a = str;
    }

    /* renamed from: a */
    public void m999a(List<Integer> list) {
        this.f3678h = list;
    }

    /* renamed from: b */
    public void m998b(String str) {
        this.f3672b = str;
    }

    /* renamed from: c */
    public void m997c(String str) {
        this.f3674d = str;
    }
}
