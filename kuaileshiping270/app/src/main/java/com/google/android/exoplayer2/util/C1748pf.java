package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.pf */
/* loaded from: classes6.dex */
public final class C1748pf extends AbstractC1358eg {
    public final String OooO0O0;
    public final boolean OooO0OO;

    public C1748pf(@NonNull String str, boolean z) {
        this.OooO0O0 = str;
        this.OooO0OO = z;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        if (!TextUtils.isEmpty(this.OooO0O0)) {
            a.put("fl.notification.key", this.OooO0O0);
        }
        a.put("fl.notification.enabled", this.OooO0OO);
        return a;
    }
}
