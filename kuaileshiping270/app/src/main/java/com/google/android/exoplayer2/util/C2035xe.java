package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.xe */
/* loaded from: classes6.dex */
public final class C2035xe extends AbstractC1358eg {
    public final int OooO0O0;
    public final int OooO0OO;

    public C2035xe(int i, int i2) {
        this.OooO0OO = i < 0 ? EnumC1928ug.UNKNOWN.OooO0Oo : i;
        this.OooO0O0 = i2 < 0 ? EnumC1928ug.UNKNOWN.OooO0Oo : i2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.app.current.state", this.OooO0O0);
        a.put("fl.app.previous.state", this.OooO0OO);
        return a;
    }
}
