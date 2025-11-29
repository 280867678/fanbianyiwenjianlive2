package com.xiaomi.push;

import org.json.JSONObject;

/* renamed from: com.xiaomi.push.bt */
/* loaded from: classes5.dex */
public class C16833bt {

    /* renamed from: a */
    private int f52829a;

    /* renamed from: b */
    private long f52830b;

    /* renamed from: c */
    private long f52831c;

    /* renamed from: d */
    private String f52832d;

    /* renamed from: e */
    private long f52833e;

    public C16833bt() {
        this(0, 0L, 0L, null);
    }

    public C16833bt(int i, long j, long j2, Exception exc) {
        this.f52829a = i;
        this.f52830b = j;
        this.f52833e = j2;
        this.f52831c = System.currentTimeMillis();
        if (exc != null) {
            this.f52832d = exc.getClass().getSimpleName();
        }
    }

    /* renamed from: a */
    public int m21270a() {
        return this.f52829a;
    }

    /* renamed from: a */
    public C16833bt m21269a(JSONObject jSONObject) {
        this.f52830b = jSONObject.getLong("cost");
        this.f52833e = jSONObject.getLong("size");
        this.f52831c = jSONObject.getLong("ts");
        this.f52829a = jSONObject.getInt("wt");
        this.f52832d = jSONObject.optString("expt");
        return this;
    }

    /* renamed from: b */
    public JSONObject m21268b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f52830b);
        jSONObject.put("size", this.f52833e);
        jSONObject.put("ts", this.f52831c);
        jSONObject.put("wt", this.f52829a);
        jSONObject.put("expt", this.f52832d);
        return jSONObject;
    }
}
