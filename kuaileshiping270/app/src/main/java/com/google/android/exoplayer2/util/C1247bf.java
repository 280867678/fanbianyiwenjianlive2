package com.google.android.exoplayer2.util;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.bf */
/* loaded from: classes6.dex */
public final class C1247bf extends AbstractC1358eg {
    public boolean OooO0O0;
    public Map<String, String> OooO0OO;

    public C1247bf(boolean z, Map<String, String> map) {
        this.OooO0O0 = z;
        this.OooO0OO = map;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.consent.isGdprScope", this.OooO0O0);
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map = this.OooO0OO;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        a.put("fl.consent.strings", jSONObject);
        return a;
    }
}
