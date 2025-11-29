package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gp extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2171a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2172b;

    public gp(int i2, boolean z) {
        this.f2171a = i2;
        this.f2172b = z;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.event.count", this.f2171a);
        a2.put("fl.event.set.complete", this.f2172b);
        return a2;
    }
}
