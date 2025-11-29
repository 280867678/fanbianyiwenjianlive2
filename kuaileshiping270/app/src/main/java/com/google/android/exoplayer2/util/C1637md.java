package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.md */
/* loaded from: classes6.dex */
public final class C1637md extends AbstractC1358eg {
    public final int OooO0O0;
    public final boolean OooO0OO;

    public C1637md(int i, boolean z) {
        this.OooO0O0 = i;
        this.OooO0OO = z;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.event.count", this.OooO0O0);
        a.put("fl.event.set.complete", this.OooO0OO);
        return a;
    }
}
