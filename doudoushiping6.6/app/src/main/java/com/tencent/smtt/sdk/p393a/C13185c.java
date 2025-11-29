package com.tencent.smtt.sdk.p393a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.a.c */
/* loaded from: classes3.dex */
public class C13185c {

    /* renamed from: a */
    private String f46126a;

    /* renamed from: b */
    private String f46127b;

    /* renamed from: c */
    private Integer f46128c;

    /* renamed from: d */
    private String f46129d;

    /* renamed from: e */
    private String f46130e;

    /* renamed from: f */
    private Integer f46131f;

    /* renamed from: g */
    private Integer f46132g;

    /* renamed from: h */
    private List<Integer> f46133h;

    /* renamed from: a */
    public String m27076a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f46126a)) {
                jSONObject2.put("PP", this.f46126a);
            }
            if (!TextUtils.isEmpty(this.f46127b)) {
                jSONObject2.put("PPVN", this.f46127b);
            }
            if (this.f46128c != null) {
                jSONObject2.put("ADRV", this.f46128c);
            }
            if (!TextUtils.isEmpty(this.f46129d)) {
                jSONObject2.put("MODEL", this.f46129d);
            }
            if (!TextUtils.isEmpty(this.f46130e)) {
                jSONObject2.put("NAME", this.f46130e);
            }
            if (this.f46131f != null) {
                jSONObject2.put("SDKVC", this.f46131f);
            }
            if (this.f46132g != null) {
                jSONObject2.put("COMPVC", this.f46132g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f46133h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.f46133h.size(); i++) {
                    jSONArray.put(this.f46133h.get(i));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public void m27075a(Integer num) {
        this.f46128c = num;
    }

    /* renamed from: a */
    public void m27074a(String str) {
        this.f46126a = str;
    }

    /* renamed from: a */
    public void m27073a(List<Integer> list) {
        this.f46133h = list;
    }

    /* renamed from: b */
    public void m27072b(String str) {
        this.f46127b = str;
    }

    /* renamed from: c */
    public void m27071c(String str) {
        this.f46129d = str;
    }
}
