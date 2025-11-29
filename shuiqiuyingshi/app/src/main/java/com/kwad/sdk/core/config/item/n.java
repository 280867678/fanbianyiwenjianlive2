package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n extends a<String> {
    public n(String str, String str2) {
        super(str, str2);
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences.Editor editor) {
        editor.putString(a(), b());
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences sharedPreferences) {
        a((n) sharedPreferences.getString(a(), c()));
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(JSONObject jSONObject) {
        String optString = jSONObject != null ? jSONObject.optString(a(), c()) : null;
        if (TextUtils.isEmpty(optString)) {
            a((n) c());
        } else {
            a((n) optString);
        }
    }

    @Override // com.kwad.sdk.core.config.item.b
    /* renamed from: d */
    public final String b() {
        return (String) super.b();
    }
}
