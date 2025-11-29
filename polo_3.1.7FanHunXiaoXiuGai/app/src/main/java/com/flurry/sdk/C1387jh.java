package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.jh */
/* loaded from: classes.dex */
public final class C1387jh extends AbstractC1393jm {

    /* renamed from: a */
    public final long f3083a;

    /* renamed from: b */
    public final long f3084b;

    /* renamed from: c */
    public final long f3085c;

    /* renamed from: d */
    public final int f3086d;

    public C1387jh(long j, long j2, long j3, int i) {
        this.f3083a = j;
        this.f3084b = j2;
        this.f3085c = j3;
        this.f3086d = i;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.session.id", this.f3083a);
        a.put("fl.session.elapsed.start.time", this.f3084b);
        long j = this.f3085c;
        if (j >= this.f3084b) {
            a.put("fl.session.elapsed.end.time", j);
        }
        a.put("fl.session.id.current.state", this.f3086d);
        return a;
    }
}
