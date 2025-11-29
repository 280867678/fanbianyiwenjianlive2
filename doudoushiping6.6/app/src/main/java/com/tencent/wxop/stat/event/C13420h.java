package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatConfig;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.h */
/* loaded from: classes5.dex */
public class C13420h extends AbstractC13417e {

    /* renamed from: a */
    public static final StatSpecifyReportedInfo f46961a;

    static {
        StatSpecifyReportedInfo statSpecifyReportedInfo = new StatSpecifyReportedInfo();
        f46961a = statSpecifyReportedInfo;
        statSpecifyReportedInfo.setAppKey("A9VH9B8L4GX4");
    }

    public C13420h(Context context) {
        super(context, 0, f46961a);
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.NETWORK_DETECTOR;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        C13410r.m26195a(jSONObject, "actky", StatConfig.getAppKey(this.f46956l));
        return true;
    }
}
