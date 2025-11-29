package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.ze */
/* loaded from: classes6.dex */
public final class C2109ze extends AbstractC1358eg {
    public final boolean OooO0O0;

    public C2109ze(boolean z) {
        this.OooO0O0 = z;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.ccpa.optout", this.OooO0O0);
        return a;
    }
}
