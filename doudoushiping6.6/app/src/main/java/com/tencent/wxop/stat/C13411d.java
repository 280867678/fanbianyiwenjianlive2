package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.StatLogger;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.tencent.wxop.stat.d */
/* loaded from: classes5.dex */
public class C13411d {

    /* renamed from: b */
    private static volatile C13411d f46929b;

    /* renamed from: a */
    private Timer f46930a;

    /* renamed from: c */
    private Context f46931c;

    private C13411d(Context context) {
        this.f46930a = null;
        this.f46931c = null;
        this.f46931c = context.getApplicationContext();
        this.f46930a = new Timer(false);
    }

    /* renamed from: a */
    public static C13411d m26187a(Context context) {
        if (f46929b == null) {
            synchronized (C13411d.class) {
                if (f46929b == null) {
                    f46929b = new C13411d(context);
                }
            }
        }
        return f46929b;
    }

    /* renamed from: a */
    public void m26188a() {
        if (StatConfig.getStatSendStrategy() == StatReportStrategy.PERIOD) {
            long sendPeriodMinutes = StatConfig.getSendPeriodMinutes() * 60 * 1000;
            if (StatConfig.isDebugEnable()) {
                C13404l.m26245b().m26285i("setupPeriodTimer delay:" + sendPeriodMinutes);
            }
            m26185a(new C13412e(this), sendPeriodMinutes);
        }
    }

    /* renamed from: a */
    public void m26185a(TimerTask timerTask, long j) {
        if (this.f46930a != null) {
            if (StatConfig.isDebugEnable()) {
                StatLogger b = C13404l.m26245b();
                b.m26285i("setupPeriodTimer schedule delay:" + j);
            }
            this.f46930a.schedule(timerTask, j);
        } else if (StatConfig.isDebugEnable()) {
            C13404l.m26245b().m26283w("setupPeriodTimer schedule timer == null");
        }
    }
}
