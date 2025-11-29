package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gf extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final Long f2127a;

    public gf(Long l) {
        this.f2127a = l;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        if (this.f2127a.longValue() != Long.MIN_VALUE) {
            a2.put("fl.demo.birthdate", this.f2127a);
        }
        return a2;
    }
}
