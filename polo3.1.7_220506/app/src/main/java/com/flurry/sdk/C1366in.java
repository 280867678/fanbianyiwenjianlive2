package com.flurry.sdk;

import android.support.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.in */
/* loaded from: classes.dex */
public final class C1366in extends AbstractC1393jm {

    /* renamed from: a */
    public final boolean f3062a = true;

    /* renamed from: b */
    public final String f3063b;

    public C1366in(@NonNull String str) {
        this.f3063b = str;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.background.enabled", this.f3062a);
        a.put("fl.sdk.version.code", this.f3063b);
        return a;
    }
}
