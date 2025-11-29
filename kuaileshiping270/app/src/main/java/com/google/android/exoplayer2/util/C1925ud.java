package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.ud */
/* loaded from: classes6.dex */
public final class C1925ud extends AbstractC1358eg {
    public final EnumC1886t9 OooO0O0;
    public final long OooO0OO;
    public final long OooO0Oo;
    public final EnumC1849s9 OooO0o;
    public final long OooO0o0;
    public final boolean OooO0oO;

    public C1925ud(C1778q9 q9Var) {
        this.OooO0O0 = q9Var.OooO00o;
        this.OooO0OO = q9Var.OooO0O0;
        this.OooO0Oo = q9Var.OooO0OO;
        this.OooO0o0 = q9Var.OooO0Oo;
        this.OooO0o = q9Var.OooO0o0;
        this.OooO0oO = q9Var.OooO0o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.session.timestamp", this.OooO0OO);
        a.put("fl.initial.timestamp", this.OooO0Oo);
        a.put("fl.continue.session.millis", this.OooO0o0);
        a.put("fl.session.state", this.OooO0O0.OooO0Oo);
        a.put("fl.session.event", this.OooO0o.name());
        a.put("fl.session.manual", this.OooO0oO);
        return a;
    }
}
