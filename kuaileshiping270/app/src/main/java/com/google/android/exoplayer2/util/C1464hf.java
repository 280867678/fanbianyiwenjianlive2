package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.hf */
/* loaded from: classes6.dex */
public final class C1464hf extends AbstractC1358eg {
    public int OooO0O0;
    public String OooO0OO;

    public C1464hf(int i, @NonNull String str) {
        this.OooO0O0 = 0;
        this.OooO0OO = "Unknown";
        this.OooO0O0 = i;
        this.OooO0OO = str;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.flush.frame.code", this.OooO0O0);
        a.put("fl.flush.frame.reason", this.OooO0OO);
        return a;
    }
}
