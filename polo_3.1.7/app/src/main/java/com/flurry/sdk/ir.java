package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ir extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final long f2239a;

    public ir(long j) {
        this.f2239a = j;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.frame.log.counter", this.f2239a);
        return a2;
    }
}
