package com.xiaomi.p445b.p446a;

import com.umeng.socialize.p421e.p425d.C16323b;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.b.a.c */
/* loaded from: classes3.dex */
public class C16667c extends C16668d {

    /* renamed from: d */
    private static final long f52407d = -1;

    /* renamed from: a */
    public int f52408a;

    /* renamed from: b */
    public long f52409b = -1;

    /* renamed from: c */
    public long f52410c = -1;

    /* renamed from: a */
    public static C16667c m21985a() {
        return new C16667c();
    }

    @Override // com.xiaomi.p445b.p446a.C16668d
    /* renamed from: b */
    public JSONObject mo21983b() {
        try {
            JSONObject b = super.mo21983b();
            if (b == null) {
                return null;
            }
            b.put(C16323b.f50960t, this.f52408a);
            b.put("perfCounts", this.f52409b);
            b.put("perfLatencies", this.f52410c);
            return b;
        } catch (JSONException e) {
            AbstractC16662c.m22020a(e);
            return null;
        }
    }

    @Override // com.xiaomi.p445b.p446a.C16668d
    /* renamed from: c */
    public String mo21981c() {
        return super.mo21981c();
    }
}
