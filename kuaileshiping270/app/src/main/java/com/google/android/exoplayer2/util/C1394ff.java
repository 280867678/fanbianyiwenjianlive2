package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.ff */
/* loaded from: classes6.dex */
public final class C1394ff extends AbstractC1358eg {
    public final boolean OooO0O0 = true;
    public final String OooO0OO;

    public C1394ff(@NonNull String str) {
        this.OooO0OO = str;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.background.enabled", this.OooO0O0);
        a.put("fl.sdk.version.code", this.OooO0OO);
        return a;
    }
}
