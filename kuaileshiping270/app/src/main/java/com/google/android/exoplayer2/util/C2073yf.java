package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.yf */
/* loaded from: classes6.dex */
public final class C2073yf extends AbstractC1358eg {
    public final Map<EnumC1205a9, String> OooO0O0;
    public final boolean OooO0OO;

    public C2073yf(@NonNull Map<EnumC1205a9, String> map, boolean z) {
        this.OooO0O0 = new HashMap(map);
        this.OooO0OO = z;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<EnumC1205a9, String> entry : this.OooO0O0.entrySet()) {
            jSONObject.put(entry.getKey().name(), entry.getValue());
        }
        a.put("fl.reported.id", jSONObject);
        a.put("fl.ad.tracking", this.OooO0OO);
        return a;
    }
}
