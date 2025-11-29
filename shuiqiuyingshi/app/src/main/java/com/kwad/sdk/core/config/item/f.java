package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f extends b<a> {

    /* loaded from: classes6.dex */
    public static final class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public String f3176a = "";

        /* renamed from: b  reason: collision with root package name */
        public String f3177b = "";
    }

    public f() {
        super("idMapping", new a());
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences.Editor editor) {
        String a2;
        String str;
        if (b() == null || b().toJson() == null) {
            a2 = a();
            str = "";
        } else {
            a2 = a();
            str = b().toJson().toString();
        }
        editor.putString(a2, str);
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(SharedPreferences sharedPreferences) {
        a b2 = b();
        if (b2 == null) {
            b2 = new a();
        }
        String string = sharedPreferences.getString(a(), "");
        if (!TextUtils.isEmpty(string)) {
            try {
                b2.parseJson(new JSONObject(string));
            } catch (JSONException e) {
                com.kwad.sdk.core.d.b.b(e);
            }
        }
        a((f) b2);
    }

    @Override // com.kwad.sdk.core.config.item.b
    public final void a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(a());
        if (optJSONObject == null) {
            return;
        }
        a aVar = new a();
        aVar.parseJson(optJSONObject);
        a((f) aVar);
    }

    public final String d() {
        a b2 = b();
        return (b2 == null || TextUtils.isEmpty(b2.f3176a)) ? "" : b2.f3176a;
    }

    public final String e() {
        a b2 = b();
        return (b2 == null || TextUtils.isEmpty(b2.f3177b)) ? "" : b2.f3177b;
    }
}
