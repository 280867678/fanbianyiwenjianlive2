package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.te */
/* loaded from: classes6.dex */
public final class C1891te extends AbstractC1358eg {
    public final String OooO0O0;
    public final String OooO0OO;
    public final String OooO0Oo;
    public final int OooO0o;
    public final String OooO0o0;

    public C1891te(@NonNull String str, String str2, @NonNull String str3, @NonNull String str4) {
        this.OooO0O0 = str;
        this.OooO0OO = str2 == null ? "" : str2;
        this.OooO0Oo = str3;
        this.OooO0o0 = str4;
        this.OooO0o = 3;
    }

    public static void OooO00o(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (str2 != null) {
            jSONObject.put(str, str2);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        OooO00o(a, "fl.app.version", this.OooO0O0);
        OooO00o(a, "fl.app.version.override", this.OooO0OO);
        OooO00o(a, "fl.app.version.code", this.OooO0Oo);
        OooO00o(a, "fl.bundle.id", this.OooO0o0);
        a.put("fl.build.environment", this.OooO0o);
        return a;
    }
}
