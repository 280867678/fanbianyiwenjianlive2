package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatAccount;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.a */
/* loaded from: classes5.dex */
public class C13413a extends AbstractC13417e {

    /* renamed from: a */
    private StatAccount f46935a;

    public C13413a(Context context, int i, StatAccount statAccount, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46935a = null;
        this.f46935a = statAccount;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.ADDITION;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        C13410r.m26195a(jSONObject, "qq", this.f46935a.getAccount());
        jSONObject.put("acc", this.f46935a.toJsonString());
        return true;
    }
}
