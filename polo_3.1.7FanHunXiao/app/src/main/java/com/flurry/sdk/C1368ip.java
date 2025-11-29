package com.flurry.sdk;

import android.support.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.ip */
/* loaded from: classes.dex */
public final class C1368ip extends AbstractC1393jm {

    /* renamed from: a */
    public int f3064a;

    /* renamed from: b */
    public String f3065b;

    public C1368ip(int i, @NonNull String str) {
        this.f3064a = 0;
        this.f3065b = "Unknown";
        this.f3064a = i;
        this.f3065b = str;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.flush.frame.code", this.f3064a);
        a.put("fl.flush.frame.reason", this.f3065b);
        return a;
    }
}
