package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13422j;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ah */
/* loaded from: classes5.dex */
public final class RunnableC13368ah implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46770a;

    /* renamed from: b */
    final /* synthetic */ String f46771b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46772c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13368ah(Context context, String str, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46770a = context;
        this.f46771b = str;
        this.f46772c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Map map;
        Map map2;
        Long l;
        StatLogger statLogger2;
        String str;
        String str2;
        StatLogger statLogger3;
        try {
            StatServiceImpl.flushDataToDB(this.f46770a);
            map = StatServiceImpl.f46736o;
            synchronized (map) {
                map2 = StatServiceImpl.f46736o;
                l = (Long) map2.remove(this.f46771b);
            }
            if (l != null) {
                Long valueOf = Long.valueOf((System.currentTimeMillis() - l.longValue()) / 1000);
                if (valueOf.longValue() <= 0) {
                    valueOf = 1L;
                }
                Long l2 = valueOf;
                str = StatServiceImpl.f46735n;
                if (str != null && str.equals(this.f46771b)) {
                    str = C16737c.f52603s;
                }
                C13422j jVar = new C13422j(this.f46770a, str, this.f46771b, StatServiceImpl.m26375a(this.f46770a, false, this.f46772c), l2, this.f46772c);
                String str3 = this.f46771b;
                str2 = StatServiceImpl.f46734m;
                if (!str3.equals(str2)) {
                    statLogger3 = StatServiceImpl.f46738q;
                    statLogger3.warn("Invalid invocation since previous onResume on diff page.");
                }
                new C13377aq(jVar).m26335a();
                String unused = StatServiceImpl.f46735n = this.f46771b;
                return;
            }
            statLogger2 = StatServiceImpl.f46738q;
            statLogger2.m26287e("Starttime for PageID:" + this.f46771b + " not found, lost onResume()?");
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46770a, th);
        }
    }
}
