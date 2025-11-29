package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class j extends b<String> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f3180a = false;

    public j(String str, String str2) {
        super(str, str2);
    }

    public j(String str, String str2, boolean z) {
        this(str, str2);
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences.Editor editor) {
        if (this.f3180a) {
            editor.putString(a(), b());
        }
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences sharedPreferences) {
        if (this.f3180a) {
            a((j) sharedPreferences.getString(a(), c()));
        }
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        a((j) ((jSONObject == null || (optJSONObject = jSONObject.optJSONObject(a())) == null) ? c() : optJSONObject.toString()));
    }

    @Override // com.kwad.sdk.core.config.item.b
    /* renamed from: d */
    public final String b() {
        return (String) super.b();
    }
}
