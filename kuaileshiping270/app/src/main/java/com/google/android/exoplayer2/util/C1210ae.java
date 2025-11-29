package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.ae */
/* loaded from: classes6.dex */
public final class C1210ae extends AbstractC1358eg {
    public final String OooO0O0;

    public C1210ae(String str) {
        this.OooO0O0 = str == null ? "" : str;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        if (!TextUtils.isEmpty(this.OooO0O0)) {
            a.put("fl.timezone.value", this.OooO0O0);
        }
        return a;
    }
}
