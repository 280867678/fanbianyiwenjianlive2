package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.wd */
/* loaded from: classes6.dex */
public final class C1998wd extends AbstractC1358eg {
    public final String OooO0O0;
    public final String OooO0OO;

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.session.property.param.name", this.OooO0O0);
        a.put("fl.session.property.param.value", this.OooO0OO);
        return a;
    }
}
