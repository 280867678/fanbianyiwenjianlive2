package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.rf */
/* loaded from: classes6.dex */
public final class C1819rf extends AbstractC1358eg {
    public final String OooO0O0;
    public final Map<String, String> OooO0OO;

    public C1819rf(@NonNull String str, Map<String, String> map) {
        this.OooO0O0 = str;
        this.OooO0OO = map == null ? new HashMap<>() : map;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        JSONObject OooO00o = C1815rb.OooO00o(this.OooO0OO);
        a.put("fl.origin.attribute.name", this.OooO0O0);
        a.put("fl.origin.attribute.parameters", OooO00o);
        return a;
    }
}
