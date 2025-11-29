package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.if  reason: invalid class name */
/* loaded from: classes.dex */
public final class Cif extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2228a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2229b;

    public Cif(int i2, int i3) {
        this.f2229b = i2 < 0 ? p.UNKNOWN.f2336d : i2;
        this.f2228a = i3 < 0 ? p.UNKNOWN.f2336d : i3;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.app.current.state", this.f2228a);
        a2.put("fl.app.previous.state", this.f2229b);
        return a2;
    }
}
