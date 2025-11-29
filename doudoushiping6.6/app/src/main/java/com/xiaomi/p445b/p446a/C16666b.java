package com.xiaomi.p445b.p446a;

import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.b.a.b */
/* loaded from: classes3.dex */
public class C16666b extends C16668d {

    /* renamed from: a */
    public String f52403a;

    /* renamed from: b */
    public int f52404b;

    /* renamed from: c */
    public long f52405c;

    /* renamed from: d */
    public String f52406d;

    /* renamed from: a */
    public static C16666b m21986a() {
        return new C16666b();
    }

    @Override // com.xiaomi.p445b.p446a.C16668d
    /* renamed from: b */
    public JSONObject mo21983b() {
        try {
            JSONObject b = super.mo21983b();
            if (b == null) {
                return null;
            }
            b.put(AopConstants.APP_EVENT_KEY, this.f52403a);
            b.put("eventType", this.f52404b);
            b.put("eventTime", this.f52405c);
            b.put("eventContent", this.f52406d == null ? "" : this.f52406d);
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
