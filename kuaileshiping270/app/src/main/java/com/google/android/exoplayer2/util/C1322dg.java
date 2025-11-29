package com.google.android.exoplayer2.util;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.dg */
/* loaded from: classes6.dex */
public final class C1322dg extends AbstractC1358eg {
    public final int OooO0O0;
    public final long OooO0OO;
    public final String OooO0Oo;
    public final OooO00o OooO0o;
    public final List<String> OooO0o0;

    /* renamed from: com.google.android.exoplayer2.util.dg$OooO00o */
    /* loaded from: classes6.dex */
    public enum OooO00o {
        Set(1),
        Add(2),
        Remove(3),
        Clear(4),
        Assign(5),
        Flag(6),
        Unknown(0);
        
        public final int OooO0Oo;

        OooO00o(int i) {
            this.OooO0Oo = i;
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.user.property.id", this.OooO0O0);
        a.put("fl.user.property.uptime", this.OooO0OO);
        a.put("fl.user.property.key", this.OooO0Oo);
        List<String> list = this.OooO0o0;
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                jSONArray.put(str);
            }
        }
        a.put("fl.user.property.values", jSONArray);
        a.put("fl.user.property.call.type", this.OooO0o.OooO0Oo);
        return a;
    }
}
