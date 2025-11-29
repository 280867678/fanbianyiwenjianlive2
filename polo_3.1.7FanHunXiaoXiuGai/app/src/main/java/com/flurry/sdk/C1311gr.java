package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gr */
/* loaded from: classes.dex */
public final class C1311gr extends AbstractC1393jm {

    /* renamed from: a */
    public final int f2993a;

    public C1311gr(int i) {
        this.f2993a = i;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        int i = this.f2993a;
        if (i != Integer.MIN_VALUE) {
            a.put("fl.demo.gender", i);
        }
        return a;
    }
}
