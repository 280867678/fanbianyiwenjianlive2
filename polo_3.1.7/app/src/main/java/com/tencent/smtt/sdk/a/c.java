package com.tencent.smtt.sdk.a;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f6997a;

    /* renamed from: b  reason: collision with root package name */
    public String f6998b;

    /* renamed from: c  reason: collision with root package name */
    public Integer f6999c;

    /* renamed from: d  reason: collision with root package name */
    public String f7000d;

    /* renamed from: e  reason: collision with root package name */
    public String f7001e;

    /* renamed from: f  reason: collision with root package name */
    public Integer f7002f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f7003g;

    /* renamed from: h  reason: collision with root package name */
    public List<Integer> f7004h;

    public String a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f6997a)) {
                jSONObject2.put("PP", this.f6997a);
            }
            if (!TextUtils.isEmpty(this.f6998b)) {
                jSONObject2.put("PPVN", this.f6998b);
            }
            if (this.f6999c != null) {
                jSONObject2.put("ADRV", this.f6999c);
            }
            if (!TextUtils.isEmpty(this.f7000d)) {
                jSONObject2.put("MODEL", this.f7000d);
            }
            if (!TextUtils.isEmpty(this.f7001e)) {
                jSONObject2.put("NAME", this.f7001e);
            }
            if (this.f7002f != null) {
                jSONObject2.put("SDKVC", this.f7002f);
            }
            if (this.f7003g != null) {
                jSONObject2.put("COMPVC", this.f7003g);
            }
            jSONObject.put("terminal_params", jSONObject2);
            if (this.f7004h != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < this.f7004h.size(); i2++) {
                    jSONArray.put(this.f7004h.get(i2));
                }
                jSONObject.put("ids", jSONArray);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    public void a(Integer num) {
        this.f6999c = num;
    }

    public void a(String str) {
        this.f6997a = str;
    }

    public void a(List<Integer> list) {
        this.f7004h = list;
    }

    public void b(String str) {
        this.f6998b = str;
    }

    public void c(String str) {
        this.f7000d = str;
    }
}
