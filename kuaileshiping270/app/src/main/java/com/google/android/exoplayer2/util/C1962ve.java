package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.ve */
/* loaded from: classes6.dex */
public final class C1962ve extends AbstractC1358eg {
    public final int OooO0O0;

    public C1962ve(int i) {
        this.OooO0O0 = i < 0 ? 0 : i;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.app.orientation", this.OooO0O0);
        return a;
    }
}
