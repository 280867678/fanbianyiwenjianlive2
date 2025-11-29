package com.flurry.sdk;

import android.support.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.ib */
/* loaded from: classes.dex */
public final class C1354ib extends AbstractC1393jm {

    /* renamed from: a */
    public final String f3048a;

    /* renamed from: b */
    public final String f3049b;

    /* renamed from: c */
    public final String f3050c;

    /* renamed from: d */
    public final String f3051d;

    /* renamed from: e */
    public final int f3052e;

    public C1354ib(@NonNull String str, String str2, @NonNull String str3, @NonNull String str4) {
        this.f3048a = str;
        this.f3049b = str2 == null ? "" : str2;
        this.f3050c = str3;
        this.f3051d = str4;
        this.f3052e = 3;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        m19346a(a, "fl.app.version", this.f3048a);
        m19346a(a, "fl.app.version.override", this.f3049b);
        m19346a(a, "fl.app.version.code", this.f3050c);
        m19346a(a, "fl.bundle.id", this.f3051d);
        a.put("fl.build.environment", this.f3052e);
        return a;
    }

    /* renamed from: a */
    public static void m19346a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 != null) {
            jSONObject.put(str, str2);
        }
    }
}
