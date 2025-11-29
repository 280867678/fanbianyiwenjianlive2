package com.xiaomi.p449b.p450a;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.b.a.b */
/* loaded from: classes2.dex */
public class C6192b extends C6194d {

    /* renamed from: a */
    public String f23758a;

    /* renamed from: b */
    public int f23759b;

    /* renamed from: c */
    public long f23760c;

    /* renamed from: d */
    public String f23761d;

    @Override // com.xiaomi.p449b.p450a.C6194d
    /* renamed from: a */
    public JSONObject mo3135a() {
        try {
            JSONObject a = super.mo3135a();
            if (a == null) {
                return null;
            }
            a.put("eventId", this.f23758a);
            a.put("eventType", this.f23759b);
            a.put("eventTime", this.f23760c);
            a.put("eventContent", this.f23761d == null ? "" : this.f23761d);
            return a;
        } catch (JSONException e) {
            AbstractC6188c.m3170a(e);
            return null;
        }
    }

    @Override // com.xiaomi.p449b.p450a.C6194d
    /* renamed from: b */
    public String mo3133b() {
        return super.mo3133b();
    }
}
