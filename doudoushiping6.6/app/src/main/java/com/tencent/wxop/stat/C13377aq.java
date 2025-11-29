package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13409q;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.AbstractC13417e;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.aq */
/* loaded from: classes5.dex */
public class C13377aq {

    /* renamed from: f */
    private static volatile long f46791f;

    /* renamed from: a */
    private AbstractC13417e f46792a;

    /* renamed from: b */
    private StatReportStrategy f46793b;

    /* renamed from: c */
    private boolean f46794c;

    /* renamed from: d */
    private Context f46795d;

    /* renamed from: e */
    private long f46796e = System.currentTimeMillis();

    public C13377aq(AbstractC13417e eVar) {
        this.f46793b = null;
        this.f46794c = false;
        this.f46795d = null;
        this.f46792a = eVar;
        this.f46793b = StatConfig.getStatSendStrategy();
        this.f46794c = eVar.m26175f();
        this.f46795d = eVar.m26176e();
    }

    /* renamed from: a */
    private void m26333a(AbstractC13426h hVar) {
        Context context;
        context = StatServiceImpl.f46741t;
        C13427i.m26159b(context).m26162a(this.f46792a, hVar);
    }

    /* renamed from: b */
    private void m26332b() {
        StatLogger statLogger;
        StatLogger statLogger2;
        Context context;
        StatLogger statLogger3;
        StatLogger statLogger4;
        Context context2;
        if (this.f46792a.m26177d() != null && this.f46792a.m26177d().isSendImmediately()) {
            this.f46793b = StatReportStrategy.INSTANT;
        }
        if (StatConfig.f46700j) {
            context2 = StatServiceImpl.f46741t;
            if (C13360a.m26352a(context2).m26345e()) {
                this.f46793b = StatReportStrategy.INSTANT;
            }
        }
        if (StatConfig.isDebugEnable()) {
            statLogger4 = StatServiceImpl.f46738q;
            statLogger4.m26285i("strategy=" + this.f46793b.name());
        }
        switch (C13367ag.f46769a[this.f46793b.ordinal()]) {
            case 1:
                m26330c();
                return;
            case 2:
                C13381au.m26324a(this.f46795d).m26316a(this.f46792a, (AbstractC13426h) null, this.f46794c, false);
                if (StatConfig.isDebugEnable()) {
                    statLogger2 = StatServiceImpl.f46738q;
                    statLogger2.m26285i("PERIOD currTime=" + this.f46796e + ",nextPeriodSendTs=" + StatServiceImpl.f46724c + ",difftime=" + (StatServiceImpl.f46724c - this.f46796e));
                }
                if (StatServiceImpl.f46724c == 0) {
                    StatServiceImpl.f46724c = C13409q.m26204a(this.f46795d, "last_period_ts", 0L);
                    if (this.f46796e > StatServiceImpl.f46724c) {
                        StatServiceImpl.m26362e(this.f46795d);
                    }
                    long sendPeriodMinutes = this.f46796e + (StatConfig.getSendPeriodMinutes() * 60 * 1000);
                    if (StatServiceImpl.f46724c > sendPeriodMinutes) {
                        StatServiceImpl.f46724c = sendPeriodMinutes;
                    }
                    C13411d.m26187a(this.f46795d).m26188a();
                }
                if (StatConfig.isDebugEnable()) {
                    statLogger = StatServiceImpl.f46738q;
                    statLogger.m26285i("PERIOD currTime=" + this.f46796e + ",nextPeriodSendTs=" + StatServiceImpl.f46724c + ",difftime=" + (StatServiceImpl.f46724c - this.f46796e));
                }
                if (this.f46796e > StatServiceImpl.f46724c) {
                    StatServiceImpl.m26362e(this.f46795d);
                    return;
                }
                return;
            case 3:
            case 4:
                C13381au.m26324a(this.f46795d).m26316a(this.f46792a, (AbstractC13426h) null, this.f46794c, false);
                return;
            case 5:
                C13381au.m26324a(this.f46795d).m26316a(this.f46792a, (AbstractC13426h) new C13378ar(this), this.f46794c, true);
                return;
            case 6:
                context = StatServiceImpl.f46741t;
                if (C13360a.m26352a(context).m26347c() == 1) {
                    m26330c();
                    return;
                } else {
                    C13381au.m26324a(this.f46795d).m26316a(this.f46792a, (AbstractC13426h) null, this.f46794c, false);
                    return;
                }
            case 7:
                if (C13404l.m26236e(this.f46795d)) {
                    m26333a(new C13379as(this));
                    return;
                }
                return;
            default:
                statLogger3 = StatServiceImpl.f46738q;
                statLogger3.error("Invalid stat strategy:" + StatConfig.getStatSendStrategy());
                return;
        }
    }

    /* renamed from: c */
    private void m26330c() {
        if (C13381au.m26308b().f46803a <= 0 || !StatConfig.f46702l) {
            m26333a(new C13380at(this));
            return;
        }
        C13381au.m26308b().m26316a(this.f46792a, (AbstractC13426h) null, this.f46794c, true);
        C13381au.m26308b().m26326a(-1);
    }

    /* renamed from: d */
    private boolean m26328d() {
        long j;
        Map map;
        Map map2;
        Map map3;
        StatLogger statLogger;
        Map map4;
        StatLogger statLogger2;
        long j2;
        if (StatConfig.f46698h <= 0) {
            return false;
        }
        long j3 = this.f46796e;
        j = StatServiceImpl.f46729h;
        if (j3 > j) {
            map4 = StatServiceImpl.f46728g;
            map4.clear();
            long unused = StatServiceImpl.f46729h = this.f46796e + StatConfig.f46699i;
            if (StatConfig.isDebugEnable()) {
                statLogger2 = StatServiceImpl.f46738q;
                StringBuilder sb = new StringBuilder("clear methodsCalledLimitMap, nextLimitCallClearTime=");
                j2 = StatServiceImpl.f46729h;
                sb.append(j2);
                statLogger2.m26285i(sb.toString());
            }
        }
        Integer valueOf = Integer.valueOf(this.f46792a.mo26172a().m26184a());
        map = StatServiceImpl.f46728g;
        Integer num = (Integer) map.get(valueOf);
        if (num != null) {
            map3 = StatServiceImpl.f46728g;
            map3.put(valueOf, Integer.valueOf(num.intValue() + 1));
            if (num.intValue() <= StatConfig.f46698h) {
                return false;
            }
            if (StatConfig.isDebugEnable()) {
                statLogger = StatServiceImpl.f46738q;
                statLogger.m26287e("event " + this.f46792a.m26174g() + " was discard, cause of called limit, current:" + num + ", limit:" + StatConfig.f46698h + ", period:" + StatConfig.f46699i + " ms");
            }
            return true;
        }
        map2 = StatServiceImpl.f46728g;
        map2.put(valueOf, 1);
        return false;
    }

    /* renamed from: a */
    public void m26335a() {
        StatLogger statLogger;
        StatLogger statLogger2;
        if (!m26328d()) {
            if (StatConfig.f46703m > 0 && this.f46796e >= f46791f) {
                StatServiceImpl.flushDataToDB(this.f46795d);
                f46791f = this.f46796e + StatConfig.f46704n;
                if (StatConfig.isDebugEnable()) {
                    statLogger2 = StatServiceImpl.f46738q;
                    statLogger2.m26285i("nextFlushTime=" + f46791f);
                }
            }
            if (C13360a.m26352a(this.f46795d).m26344f()) {
                if (StatConfig.isDebugEnable()) {
                    statLogger = StatServiceImpl.f46738q;
                    statLogger.m26285i("sendFailedCount=" + StatServiceImpl.f46722a);
                }
                if (!StatServiceImpl.m26381a()) {
                    m26332b();
                    return;
                }
                C13381au.m26324a(this.f46795d).m26316a(this.f46792a, (AbstractC13426h) null, this.f46794c, false);
                if (this.f46796e - StatServiceImpl.f46723b > 1800000) {
                    StatServiceImpl.m26364d(this.f46795d);
                    return;
                }
                return;
            }
            C13381au.m26324a(this.f46795d).m26316a(this.f46792a, (AbstractC13426h) null, this.f46794c, false);
        }
    }
}
