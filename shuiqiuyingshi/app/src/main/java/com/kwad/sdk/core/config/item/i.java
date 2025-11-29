package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i extends a<Integer> {
    public i(String str, Integer num) {
        super(str, num);
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences.Editor editor) {
        editor.putInt(a(), b().intValue());
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences sharedPreferences) {
        a((i) Integer.valueOf(sharedPreferences.getInt(a(), c().intValue())));
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(JSONObject jSONObject) {
        a((i) (jSONObject != null ? Integer.valueOf(jSONObject.optInt(a(), c().intValue())) : c()));
    }

    public final boolean d() {
        return b().intValue() == 1;
    }

    @Override // com.kwad.sdk.core.config.item.b
    /* renamed from: e */
    public final Integer b() {
        return (Integer) super.b();
    }
}
