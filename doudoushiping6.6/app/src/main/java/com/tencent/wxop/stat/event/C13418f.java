package com.tencent.wxop.stat.event;

import android.content.Context;
import com.tencent.wxop.stat.StatGameUser;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.f */
/* loaded from: classes5.dex */
public class C13418f extends AbstractC13417e {

    /* renamed from: a */
    private StatGameUser f46957a;

    public C13418f(Context context, int i, StatGameUser statGameUser, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        super(context, i, statSpecifyReportedInfo);
        this.f46957a = null;
        this.f46957a = statGameUser.clone();
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public EventType mo26172a() {
        return EventType.MTA_GAME_USER;
    }

    @Override // com.tencent.wxop.stat.event.AbstractC13417e
    /* renamed from: a */
    public boolean mo26171a(JSONObject jSONObject) {
        StatGameUser statGameUser = this.f46957a;
        if (statGameUser == null) {
            return false;
        }
        C13410r.m26195a(jSONObject, "wod", statGameUser.getWorldName());
        C13410r.m26195a(jSONObject, "gid", this.f46957a.getAccount());
        C13410r.m26195a(jSONObject, "lev", this.f46957a.getLevel());
        return true;
    }
}
