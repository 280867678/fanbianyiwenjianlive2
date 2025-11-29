package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.C13360a;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.i */
/* loaded from: classes5.dex */
public class C13421i extends AbstractC13417e {

    /* renamed from: a */
    private static String f46962a;

    /* renamed from: m */
    private String f46963m;

    /* renamed from: n */
    private String f46964n = null;

    public C13421i(Context context, int i, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46963m = null;
        this.f46963m = C13360a.m26352a(context).m26349b();
        if (f46962a == null) {
            f46962a = C13404l.m26232g(context);
        }
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.NETWORK_MONITOR;
    }

    /* renamed from: a */
    public void m26173a(String str) {
        this.f46964n = str;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        C13410r.m26195a(jSONObject, "op", f46962a);
        C13410r.m26195a(jSONObject, "cn", this.f46963m);
        jSONObject.put("sp", this.f46964n);
        return true;
    }
}
