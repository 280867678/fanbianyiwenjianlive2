package com.flurry.sdk;

import android.support.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class in extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2235a = true;

    /* renamed from: b  reason: collision with root package name */
    public final String f2236b;

    public in(@NonNull String str) {
        this.f2236b = str;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.background.enabled", this.f2235a);
        a2.put("fl.sdk.version.code", this.f2236b);
        return a2;
    }
}
