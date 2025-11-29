package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.jf */
/* loaded from: classes6.dex */
public final class C1533jf extends AbstractC1358eg {
    public final long OooO0O0;

    public C1533jf(long j) {
        this.OooO0O0 = j;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.frame.log.counter", this.OooO0O0);
        return a;
    }
}
