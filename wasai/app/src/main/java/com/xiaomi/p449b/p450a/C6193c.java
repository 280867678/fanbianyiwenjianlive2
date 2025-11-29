package com.xiaomi.p449b.p450a;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.b.a.c */
/* loaded from: classes2.dex */
public class C6193c extends C6194d {

    /* renamed from: a */
    public int f23762a;

    /* renamed from: b */
    public long f23763b = -1;

    /* renamed from: c */
    public long f23764c = -1;

    /* renamed from: c */
    public static C6193c m3136c() {
        return new C6193c();
    }

    @Override // com.xiaomi.p449b.p450a.C6194d
    /* renamed from: a */
    public JSONObject mo3135a() {
        try {
            JSONObject a = super.mo3135a();
            if (a == null) {
                return null;
            }
            a.put(JThirdPlatFormInterface.KEY_CODE, this.f23762a);
            a.put("perfCounts", this.f23763b);
            a.put("perfLatencies", this.f23764c);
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
