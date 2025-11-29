package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jh extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final long f2256a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2257b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2258c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2259d;

    public jh(long j, long j2, long j3, int i2) {
        this.f2256a = j;
        this.f2257b = j2;
        this.f2258c = j3;
        this.f2259d = i2;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.session.id", this.f2256a);
        a2.put("fl.session.elapsed.start.time", this.f2257b);
        long j = this.f2258c;
        if (j >= this.f2257b) {
            a2.put("fl.session.elapsed.end.time", j);
        }
        a2.put("fl.session.id.current.state", this.f2259d);
        return a2;
    }
}
