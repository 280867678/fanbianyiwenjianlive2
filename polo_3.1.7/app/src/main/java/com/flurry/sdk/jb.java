package com.flurry.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jb extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2251a;

    public jb(boolean z) {
        this.f2251a = z;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.report.previous.success", this.f2251a);
        return a2;
    }
}
