package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gp */
/* loaded from: classes.dex */
public final class C1309gp extends AbstractC1393jm {

    /* renamed from: a */
    public final int f2991a;

    /* renamed from: b */
    public final boolean f2992b;

    public C1309gp(int i, boolean z) {
        this.f2991a = i;
        this.f2992b = z;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.event.count", this.f2991a);
        a.put("fl.event.set.complete", this.f2992b);
        return a;
    }
}
