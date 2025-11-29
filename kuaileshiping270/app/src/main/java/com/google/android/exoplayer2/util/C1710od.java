package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.od */
/* loaded from: classes6.dex */
public final class C1710od extends AbstractC1358eg {
    public final String OooO0O0;
    public final String OooO0OO;

    public C1710od(String str, String str2) {
        this.OooO0O0 = str == null ? "" : str;
        this.OooO0OO = str2 == null ? "" : str2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        if (!TextUtils.isEmpty(this.OooO0O0)) {
            a.put("fl.language", this.OooO0O0);
        }
        if (!TextUtils.isEmpty(this.OooO0OO)) {
            a.put("fl.country", this.OooO0OO);
        }
        return a;
    }
}
