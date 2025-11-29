package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.w */
/* loaded from: classes5.dex */
public final class RunnableC13441w implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f47007a;

    /* renamed from: b */
    final /* synthetic */ Context f47008b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f47009c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13441w(String str, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f47007a = str;
        this.f47008b = context;
        this.f47009c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Map map;
        Map map2;
        Map map3;
        String str;
        Map map4;
        String str2;
        StatLogger statLogger2;
        String str3;
        StatLogger statLogger3;
        try {
            map = StatServiceImpl.f46736o;
            synchronized (map) {
                map2 = StatServiceImpl.f46736o;
                if (map2.size() >= StatConfig.getMaxParallelTimmingEvents()) {
                    statLogger3 = StatServiceImpl.f46738q;
                    statLogger3.error("The number of page events exceeds the maximum value " + Integer.toString(StatConfig.getMaxParallelTimmingEvents()));
                    return;
                }
                String unused = StatServiceImpl.f46734m = this.f47007a;
                map3 = StatServiceImpl.f46736o;
                str = StatServiceImpl.f46734m;
                if (map3.containsKey(str)) {
                    statLogger2 = StatServiceImpl.f46738q;
                    StringBuilder sb = new StringBuilder("Duplicate PageID : ");
                    str3 = StatServiceImpl.f46734m;
                    sb.append(str3);
                    sb.append(", onResume() repeated?");
                    statLogger2.m26287e(sb.toString());
                    return;
                }
                map4 = StatServiceImpl.f46736o;
                str2 = StatServiceImpl.f46734m;
                map4.put(str2, Long.valueOf(System.currentTimeMillis()));
                StatServiceImpl.m26375a(this.f47008b, true, this.f47009c);
            }
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f47008b, th);
        }
    }
}
