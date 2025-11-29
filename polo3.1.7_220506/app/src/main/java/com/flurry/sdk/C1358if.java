package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.if */
/* loaded from: classes.dex */
public final class C1358if extends AbstractC1393jm {

    /* renamed from: a */
    public final int f3055a;

    /* renamed from: b */
    public final int f3056b;

    public C1358if(int i, int i2) {
        this.f3056b = i < 0 ? EnumC1417p.UNKNOWN.f3204d : i;
        this.f3055a = i2 < 0 ? EnumC1417p.UNKNOWN.f3204d : i2;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.app.current.state", this.f3055a);
        a.put("fl.app.previous.state", this.f3056b);
        return a;
    }
}
