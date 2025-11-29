package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.jb */
/* loaded from: classes.dex */
public final class C1381jb extends AbstractC1393jm {

    /* renamed from: a */
    public final boolean f3078a;

    public C1381jb(boolean z) {
        this.f3078a = z;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.report.previous.success", this.f3078a);
        return a;
    }
}
