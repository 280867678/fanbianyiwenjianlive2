package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13414b;
import com.tencent.wxop.stat.event.C13415c;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.x */
/* loaded from: classes5.dex */
public final class RunnableC13442x implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f47010a;

    /* renamed from: b */
    final /* synthetic */ C13415c f47011b;

    /* renamed from: c */
    final /* synthetic */ Context f47012c;

    /* renamed from: d */
    final /* synthetic */ StatSpecifyReportedInfo f47013d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13442x(String str, C13415c cVar, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f47010a = str;
        this.f47011b = cVar;
        this.f47012c = context;
        this.f47013d = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Map map;
        StatLogger statLogger2;
        StatLogger statLogger3;
        try {
            if (StatServiceImpl.m26374a(this.f47010a)) {
                statLogger3 = StatServiceImpl.f46738q;
                statLogger3.error("The event_id of StatService.trackCustomEndEvent() can not be null or empty.");
                return;
            }
            map = StatServiceImpl.f46726e;
            Long l = (Long) map.remove(this.f47011b);
            if (l != null) {
                C13414b bVar = new C13414b(this.f47012c, StatServiceImpl.m26375a(this.f47012c, false, this.f47013d), this.f47011b.f46938a, this.f47013d);
                bVar.m26182b().f46939b = this.f47011b.f46939b;
                Long valueOf = Long.valueOf((System.currentTimeMillis() - l.longValue()) / 1000);
                bVar.m26183a(Long.valueOf(valueOf.longValue() == 0 ? 1L : valueOf.longValue()).longValue());
                new C13377aq(bVar).m26335a();
                return;
            }
            statLogger2 = StatServiceImpl.f46738q;
            statLogger2.error("No start time found for custom event: " + this.f47011b.toString() + ", lost trackCustomBeginEvent()?");
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f47012c, th);
        }
    }
}
