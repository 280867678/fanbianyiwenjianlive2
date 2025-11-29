package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gv */
/* loaded from: classes.dex */
public final class C1315gv extends AbstractC1393jm {

    /* renamed from: a */
    public final int f2996a;

    /* renamed from: b */
    public final String f2997b;

    /* renamed from: c */
    public final String f2998c;

    /* renamed from: d */
    public final String f2999d;

    /* renamed from: e */
    public final String f3000e;

    /* renamed from: f */
    public final String f3001f;

    /* renamed from: g */
    public final String f3002g;

    /* renamed from: h */
    public final int f3003h;

    public C1315gv(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        this.f3110o = 2;
        this.f2996a = i < 0 ? -1 : i;
        this.f2997b = str;
        this.f2998c = str2;
        this.f2999d = str3;
        this.f3000e = str4;
        this.f3001f = str5;
        this.f3002g = str6;
        this.f3003h = i2;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.network.status", this.f2996a);
        String str = this.f2997b;
        if (str != null) {
            a.put("fl.cellular.name", str);
            a.put("fl.cellular.operator", this.f2998c);
            a.put("fl.cellular.sim.operator", this.f2999d);
            a.put("fl.cellular.sim.id", this.f3000e);
            a.put("fl.cellular.sim.name", this.f3001f);
            a.put("fl.cellular.band", this.f3002g);
            a.put("fl.cellular.signal.strength", this.f3003h);
        }
        return a;
    }
}
