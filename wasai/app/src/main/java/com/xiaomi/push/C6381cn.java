package com.xiaomi.push;

import org.json.JSONObject;

/* renamed from: com.xiaomi.push.cn */
/* loaded from: classes2.dex */
public class C6381cn {

    /* renamed from: a */
    private int f24172a;

    /* renamed from: a */
    private long f24173a;

    /* renamed from: a */
    private String f24174a;

    /* renamed from: b */
    private long f24175b;

    /* renamed from: c */
    private long f24176c;

    public C6381cn() {
        this(0, 0L, 0L, null);
    }

    public C6381cn(int i, long j, long j2, Exception exc) {
        this.f24172a = i;
        this.f24173a = j;
        this.f24176c = j2;
        this.f24175b = System.currentTimeMillis();
        if (exc != null) {
            this.f24174a = exc.getClass().getSimpleName();
        }
    }

    /* renamed from: a */
    public int m2394a() {
        return this.f24172a;
    }

    /* renamed from: a */
    public C6381cn m2392a(JSONObject jSONObject) {
        this.f24173a = jSONObject.getLong("cost");
        this.f24176c = jSONObject.getLong("size");
        this.f24175b = jSONObject.getLong("ts");
        this.f24172a = jSONObject.getInt("wt");
        this.f24174a = jSONObject.optString("expt");
        return this;
    }

    /* renamed from: a */
    public JSONObject m2393a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f24173a);
        jSONObject.put("size", this.f24176c);
        jSONObject.put("ts", this.f24175b);
        jSONObject.put("wt", this.f24172a);
        jSONObject.put("expt", this.f24174a);
        return jSONObject;
    }
}
