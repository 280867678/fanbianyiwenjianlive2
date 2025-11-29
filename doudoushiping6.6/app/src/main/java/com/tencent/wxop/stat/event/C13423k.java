package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13394b;
import com.tencent.wxop.stat.common.C13404l;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.k */
/* loaded from: classes5.dex */
public class C13423k extends AbstractC13417e {

    /* renamed from: a */
    private C13394b f46968a;

    /* renamed from: m */
    private JSONObject f46969m;

    public C13423k(Context context, int i, JSONObject jSONObject, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46969m = null;
        this.f46968a = new C13394b(context);
        this.f46969m = jSONObject;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.SESSION_ENV;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        if (this.f46950e != null) {
            jSONObject.put("ut", this.f46950e.m26278d());
        }
        JSONObject jSONObject2 = this.f46969m;
        if (jSONObject2 != null) {
            jSONObject.put("cfg", jSONObject2);
        }
        if (C13404l.m26215w(this.f46956l)) {
            jSONObject.put("ncts", 1);
        }
        this.f46968a.m26275a(jSONObject, (Thread) null);
        return true;
    }
}
