package com.tencent.wxop.stat.event;

import android.content.Context;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.wxop.stat.C13360a;
import com.tencent.wxop.stat.StatAppMonitor;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.g */
/* loaded from: classes5.dex */
public class C13419g extends AbstractC13417e {

    /* renamed from: m */
    private static String f46958m;

    /* renamed from: n */
    private static String f46959n;

    /* renamed from: a */
    private StatAppMonitor f46960a;

    public C13419g(Context context, int i, StatAppMonitor statAppMonitor, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46960a = null;
        this.f46960a = statAppMonitor.clone();
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.MONITOR_STAT;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        StatAppMonitor statAppMonitor = this.f46960a;
        if (statAppMonitor == null) {
            return false;
        }
        jSONObject.put("na", statAppMonitor.getInterfaceName());
        jSONObject.put("rq", this.f46960a.getReqSize());
        jSONObject.put("rp", this.f46960a.getRespSize());
        jSONObject.put("rt", this.f46960a.getResultType());
        jSONObject.put("tm", this.f46960a.getMillisecondsConsume());
        jSONObject.put("rc", this.f46960a.getReturnCode());
        jSONObject.put("sp", this.f46960a.getSampling());
        if (f46959n == null) {
            f46959n = C13404l.m26226l(this.f46956l);
        }
        C13410r.m26195a(jSONObject, C2773a.f5673k, f46959n);
        if (f46958m == null) {
            f46958m = C13404l.m26232g(this.f46956l);
        }
        C13410r.m26195a(jSONObject, "op", f46958m);
        jSONObject.put("cn", C13360a.m26352a(this.f46956l).m26349b());
        return true;
    }
}
