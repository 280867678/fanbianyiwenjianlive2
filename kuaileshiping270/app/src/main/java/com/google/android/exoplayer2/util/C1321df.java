package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.df */
/* loaded from: classes6.dex */
public final class C1321df extends AbstractC1358eg {
    public final Map<String, String> OooO0O0;

    public C1321df(@NonNull Map<String, String> map) {
        this.OooO0O0 = new HashMap(map);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.device.properties", C1815rb.OooO00o(this.OooO0O0));
        return a;
    }
}
