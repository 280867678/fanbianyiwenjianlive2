package com.google.android.exoplayer2.util;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.ag */
/* loaded from: classes6.dex */
public final class C1212ag extends AbstractC1358eg {
    public final long OooO0O0;
    public final long OooO0OO;
    public final long OooO0Oo;
    public final int OooO0o0;

    public C1212ag(long j, long j2, long j3, int i) {
        this.OooO0O0 = j;
        this.OooO0OO = j2;
        this.OooO0Oo = j3;
        this.OooO0o0 = i;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.session.id", this.OooO0O0);
        a.put("fl.session.elapsed.start.time", this.OooO0OO);
        long j = this.OooO0Oo;
        if (j >= this.OooO0OO) {
            a.put("fl.session.elapsed.end.time", j);
        }
        a.put("fl.session.id.current.state", this.OooO0o0);
        return a;
    }
}
