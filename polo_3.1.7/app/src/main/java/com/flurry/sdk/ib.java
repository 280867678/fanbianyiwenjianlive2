package com.flurry.sdk;

import android.support.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ib extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2221a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2222b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2223c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2224d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2225e;

    public ib(@NonNull String str, String str2, @NonNull String str3, @NonNull String str4) {
        this.f2221a = str;
        this.f2222b = str2 == null ? "" : str2;
        this.f2223c = str3;
        this.f2224d = str4;
        this.f2225e = 3;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a(a2, "fl.app.version", this.f2221a);
        a(a2, "fl.app.version.override", this.f2222b);
        a(a2, "fl.app.version.code", this.f2223c);
        a(a2, "fl.bundle.id", this.f2224d);
        a2.put("fl.build.environment", this.f2225e);
        return a2;
    }

    public static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 != null) {
            jSONObject.put(str, str2);
        }
    }
}
