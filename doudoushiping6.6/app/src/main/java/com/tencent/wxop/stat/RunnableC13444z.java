package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13414b;
import com.tencent.wxop.stat.event.C13415c;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.z */
/* loaded from: classes5.dex */
public final class RunnableC13444z implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f47017a;

    /* renamed from: b */
    final /* synthetic */ C13415c f47018b;

    /* renamed from: c */
    final /* synthetic */ Context f47019c;

    /* renamed from: d */
    final /* synthetic */ StatSpecifyReportedInfo f47020d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13444z(String str, C13415c cVar, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f47017a = str;
        this.f47018b = cVar;
        this.f47019c = context;
        this.f47020d = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Map map;
        StatLogger statLogger2;
        StatLogger statLogger3;
        try {
            if (StatServiceImpl.m26374a(this.f47017a)) {
                statLogger3 = StatServiceImpl.f46738q;
                statLogger3.error("The event_id of StatService.trackCustomEndEvent() can not be null or empty.");
                return;
            }
            map = StatServiceImpl.f46726e;
            Long l = (Long) map.remove(this.f47018b);
            if (l != null) {
                C13414b bVar = new C13414b(this.f47019c, StatServiceImpl.m26375a(this.f47019c, false, this.f47020d), this.f47018b.f46938a, this.f47020d);
                bVar.m26182b().f46940c = this.f47018b.f46940c;
                Long valueOf = Long.valueOf((System.currentTimeMillis() - l.longValue()) / 1000);
                bVar.m26183a(Long.valueOf(valueOf.longValue() <= 0 ? 1L : valueOf.longValue()).longValue());
                new C13377aq(bVar).m26335a();
                return;
            }
            statLogger2 = StatServiceImpl.f46738q;
            statLogger2.warn("No start time found for custom event: " + this.f47018b.toString() + ", lost trackCustomBeginKVEvent()?");
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f47019c, th);
        }
    }
}
