package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.qd */
/* loaded from: classes6.dex */
public final class C1782qd extends AbstractC1358eg {
    public final int OooO;
    public final int OooO0O0;
    public final String OooO0OO;
    public final String OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;
    public final String OooO0oO;
    public final String OooO0oo;

    public C1782qd(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        this.OooO00o = 2;
        this.OooO0O0 = i < 0 ? -1 : i;
        this.OooO0OO = str;
        this.OooO0Oo = str2;
        this.OooO0o0 = str3;
        this.OooO0o = str4;
        this.OooO0oO = str5;
        this.OooO0oo = str6;
        this.OooO = i2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.network.status", this.OooO0O0);
        String str = this.OooO0OO;
        if (str != null) {
            a.put("fl.cellular.name", str);
            a.put("fl.cellular.operator", this.OooO0Oo);
            a.put("fl.cellular.sim.operator", this.OooO0o0);
            a.put("fl.cellular.sim.id", this.OooO0o);
            a.put("fl.cellular.sim.name", this.OooO0oO);
            a.put("fl.cellular.band", this.OooO0oo);
            a.put("fl.cellular.signal.strength", this.OooO);
        }
        return a;
    }
}
