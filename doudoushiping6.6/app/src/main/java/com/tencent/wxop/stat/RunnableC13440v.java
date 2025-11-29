package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13415c;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.v */
/* loaded from: classes5.dex */
public final class RunnableC13440v implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f47004a;

    /* renamed from: b */
    final /* synthetic */ C13415c f47005b;

    /* renamed from: c */
    final /* synthetic */ Context f47006c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13440v(String str, C13415c cVar, Context context) {
        this.f47004a = str;
        this.f47005b = cVar;
        this.f47006c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Map map;
        Map map2;
        StatLogger statLogger2;
        Map map3;
        StatLogger statLogger3;
        StatLogger statLogger4;
        StatLogger statLogger5;
        try {
            if (StatServiceImpl.m26374a(this.f47004a)) {
                statLogger5 = StatServiceImpl.f46738q;
                statLogger5.error("The event_id of StatService.trackCustomBeginEvent() can not be null or empty.");
                return;
            }
            if (StatConfig.isDebugEnable()) {
                statLogger4 = StatServiceImpl.f46738q;
                statLogger4.m26285i("add begin key:" + this.f47005b.toString());
            }
            map = StatServiceImpl.f46726e;
            if (map.containsKey(this.f47005b)) {
                statLogger3 = StatServiceImpl.f46738q;
                statLogger3.error("Duplicate CustomEvent key: " + this.f47005b.toString() + ", trackCustomBeginEvent() repeated?");
                return;
            }
            map2 = StatServiceImpl.f46726e;
            if (map2.size() <= StatConfig.getMaxParallelTimmingEvents()) {
                map3 = StatServiceImpl.f46726e;
                map3.put(this.f47005b, Long.valueOf(System.currentTimeMillis()));
                return;
            }
            statLogger2 = StatServiceImpl.f46738q;
            statLogger2.error("The number of timedEvent exceeds the maximum value " + Integer.toString(StatConfig.getMaxParallelTimmingEvents()));
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f47006c, th);
        }
    }
}
