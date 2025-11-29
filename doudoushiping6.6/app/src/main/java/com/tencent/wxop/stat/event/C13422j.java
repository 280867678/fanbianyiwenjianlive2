package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.j */
/* loaded from: classes5.dex */
public class C13422j extends AbstractC13417e {

    /* renamed from: a */
    Long f46965a;

    /* renamed from: m */
    String f46966m;

    /* renamed from: n */
    String f46967n;

    public C13422j(Context context, String str, String str2, int i, Long l, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46965a = null;
        this.f46967n = str;
        this.f46966m = str2;
        this.f46965a = l;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.PAGE_VIEW;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        C13410r.m26195a(jSONObject, "pi", this.f46966m);
        C13410r.m26195a(jSONObject, "rf", this.f46967n);
        Long l = this.f46965a;
        if (l == null) {
            return true;
        }
        jSONObject.put("du", l);
        return true;
    }
}
