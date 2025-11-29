package com.flurry.sdk;

import android.support.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ip extends jm {

    /* renamed from: a  reason: collision with root package name */
    public int f2237a;

    /* renamed from: b  reason: collision with root package name */
    public String f2238b;

    public ip(int i2, @NonNull String str) {
        this.f2237a = 0;
        this.f2238b = "Unknown";
        this.f2237a = i2;
        this.f2238b = str;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.flush.frame.code", this.f2237a);
        a2.put("fl.flush.frame.reason", this.f2238b);
        return a2;
    }
}
