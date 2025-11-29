package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.eg */
/* loaded from: classes6.dex */
public abstract class AbstractC1358eg implements AbstractC1465hg {
    public int OooO00o = 1;

    @Override // com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public JSONObject mo939a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.frame.version", this.OooO00o);
        return jSONObject;
    }
}
