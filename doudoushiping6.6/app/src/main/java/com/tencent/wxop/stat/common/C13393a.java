package com.tencent.wxop.stat.common;

import com.umeng.commonsdk.proguard.C16041ao;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.common.a */
/* loaded from: classes5.dex */
public class C13393a {

    /* renamed from: a */
    private String f46847a;

    /* renamed from: b */
    private String f46848b;

    /* renamed from: c */
    private String f46849c;

    /* renamed from: d */
    private String f46850d;

    /* renamed from: e */
    private int f46851e;

    /* renamed from: f */
    private int f46852f;

    /* renamed from: g */
    private long f46853g;

    public C13393a() {
        this.f46847a = null;
        this.f46848b = null;
        this.f46849c = null;
        this.f46850d = "0";
        this.f46852f = 0;
        this.f46853g = 0L;
    }

    public C13393a(String str, String str2, int i) {
        this.f46847a = null;
        this.f46848b = null;
        this.f46849c = null;
        this.f46850d = "0";
        this.f46852f = 0;
        this.f46853g = 0L;
        this.f46847a = str;
        this.f46848b = str2;
        this.f46851e = i;
    }

    /* renamed from: a */
    JSONObject m26282a() {
        JSONObject jSONObject = new JSONObject();
        try {
            C13410r.m26195a(jSONObject, "ui", this.f46847a);
            C13410r.m26195a(jSONObject, C16041ao.f49898z, this.f46848b);
            C13410r.m26195a(jSONObject, "mid", this.f46850d);
            C13410r.m26195a(jSONObject, "aid", this.f46849c);
            jSONObject.put("ts", this.f46853g);
            jSONObject.put("ver", this.f46852f);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public void m26281a(int i) {
        this.f46851e = i;
    }

    /* renamed from: b */
    public String m26280b() {
        return this.f46847a;
    }

    /* renamed from: c */
    public String m26279c() {
        return this.f46848b;
    }

    /* renamed from: d */
    public int m26278d() {
        return this.f46851e;
    }

    public String toString() {
        return m26282a().toString();
    }
}
