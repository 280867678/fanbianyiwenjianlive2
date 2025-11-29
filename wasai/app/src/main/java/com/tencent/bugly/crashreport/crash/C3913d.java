package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3972y;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.d */
/* loaded from: classes.dex */
public final class C3913d {

    /* renamed from: a */
    private static C3913d f18301a;

    /* renamed from: b */
    private C3891a f18302b;

    /* renamed from: c */
    private C3888a f18303c;

    /* renamed from: d */
    private C3908b f18304d;

    /* renamed from: e */
    private Context f18305e;

    /* renamed from: a */
    static /* synthetic */ void m6097a(C3913d dVar) {
        C3971x.m5866c("[ExtraCrashManager] Trying to notify Bugly agents.", new Object[0]);
        try {
            Class<?> cls = Class.forName("com.tencent.bugly.agent.GameAgent");
            String str = "com.tencent.bugly";
            dVar.f18303c.getClass();
            if (!"".equals("")) {
                str = str + ".";
            }
            C3975z.m5831a(cls, "sdkPackageName", str, null);
            C3971x.m5866c("[ExtraCrashManager] Bugly game agent has been notified.", new Object[0]);
        } catch (Throwable unused) {
            C3971x.m5871a("[ExtraCrashManager] no game agent", new Object[0]);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m6096a(C3913d dVar, Thread thread, int i, String str, String str2, String str3, Map map) {
        String str4;
        String str5;
        if (thread == null) {
            thread = Thread.currentThread();
        }
        switch (i) {
            case 4:
                str4 = "Unity";
                break;
            case 5:
            case 6:
                str4 = "Cocos";
                break;
            case 7:
            default:
                C3971x.m5865d("[ExtraCrashManager] Unknown extra crash type: %d", Integer.valueOf(i));
                return;
            case 8:
                str4 = "H5";
                break;
        }
        C3971x.m5864e("[ExtraCrashManager] %s Crash Happen", str4);
        try {
            if (!dVar.f18302b.m6188b()) {
                C3971x.m5865d("[ExtraCrashManager] There is no remote strategy, but still store it.", new Object[0]);
            }
            StrategyBean c = dVar.f18302b.m6186c();
            if (c.f18132e || !dVar.f18302b.m6188b()) {
                switch (i) {
                    case 5:
                    case 6:
                        if (!c.f18137j) {
                            C3971x.m5864e("[ExtraCrashManager] %s report is disabled.", str4);
                            C3971x.m5864e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                            return;
                        }
                        break;
                    case 8:
                        if (!c.f18138k) {
                            C3971x.m5864e("[ExtraCrashManager] %s report is disabled.", str4);
                            C3971x.m5864e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                            return;
                        }
                        break;
                }
                if (i == 8) {
                    i = 5;
                }
                CrashDetailBean crashDetailBean = new CrashDetailBean();
                crashDetailBean.f18168C = C3889b.m6209g();
                crashDetailBean.f18169D = C3889b.m6213e();
                crashDetailBean.f18170E = C3889b.m6205i();
                crashDetailBean.f18171F = dVar.f18303c.m6237l();
                crashDetailBean.f18172G = dVar.f18303c.m6238k();
                crashDetailBean.f18173H = dVar.f18303c.m6236m();
                crashDetailBean.f18212w = C3975z.m5842a(dVar.f18305e, C3910c.f18271e, (String) null);
                crashDetailBean.f18191b = i;
                crashDetailBean.f18194e = dVar.f18303c.m6242h();
                crashDetailBean.f18195f = dVar.f18303c.f18108j;
                crashDetailBean.f18196g = dVar.f18303c.m6231r();
                crashDetailBean.f18202m = dVar.f18303c.m6244g();
                crashDetailBean.f18203n = str;
                crashDetailBean.f18204o = str2;
                String str6 = "";
                if (str3 != null) {
                    String[] split = str3.split(IOUtils.LINE_SEPARATOR_UNIX);
                    if (split.length > 0) {
                        str6 = split[0];
                    }
                    str5 = str3;
                } else {
                    str5 = "";
                }
                crashDetailBean.f18205p = str6;
                crashDetailBean.f18206q = str5;
                crashDetailBean.f18207r = System.currentTimeMillis();
                crashDetailBean.f18210u = C3975z.m5822a(crashDetailBean.f18206q.getBytes());
                crashDetailBean.f18215z = C3975z.m5845a(C3910c.f18272f, false);
                crashDetailBean.f18166A = dVar.f18303c.f18102d;
                crashDetailBean.f18167B = thread.getName() + "(" + thread.getId() + ")";
                crashDetailBean.f18174I = dVar.f18303c.m6229t();
                crashDetailBean.f18197h = dVar.f18303c.m6232q();
                crashDetailBean.f18178M = dVar.f18303c.f18084a;
                crashDetailBean.f18179N = dVar.f18303c.m6264a();
                if (!C3910c.m6130a().m6105p()) {
                    dVar.f18304d.m6134d(crashDetailBean);
                }
                crashDetailBean.f18182Q = dVar.f18303c.m6270A();
                crashDetailBean.f18183R = dVar.f18303c.m6269B();
                crashDetailBean.f18184S = dVar.f18303c.m6228u();
                crashDetailBean.f18185T = dVar.f18303c.m6223z();
                crashDetailBean.f18214y = C3972y.m5863a();
                if (crashDetailBean.f18180O == null) {
                    crashDetailBean.f18180O = new LinkedHashMap();
                }
                if (map != null) {
                    crashDetailBean.f18180O.putAll(map);
                }
                String a = C3975z.m5846a();
                String str7 = dVar.f18303c.f18102d;
                String name = thread.getName();
                C3908b.m6145a(str4, a, str7, name, str + IOUtils.LINE_SEPARATOR_UNIX + str2 + IOUtils.LINE_SEPARATOR_UNIX + str3, crashDetailBean);
                if (!dVar.f18304d.m6148a(crashDetailBean)) {
                    dVar.f18304d.m6147a(crashDetailBean, 3000L, false);
                }
                C3971x.m5864e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                return;
            }
            C3971x.m5864e("[ExtraCrashManager] Crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
            String a2 = C3975z.m5846a();
            String str8 = dVar.f18303c.f18102d;
            String name2 = thread.getName();
            C3908b.m6145a(str4, a2, str8, name2, str + IOUtils.LINE_SEPARATOR_UNIX + str2 + IOUtils.LINE_SEPARATOR_UNIX + str3, null);
            C3971x.m5864e("[ExtraCrashManager] Successfully handled.", new Object[0]);
        } catch (Throwable th) {
            try {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
                C3971x.m5864e("[ExtraCrashManager] Successfully handled.", new Object[0]);
            } catch (Throwable th2) {
                C3971x.m5864e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                throw th2;
            }
        }
    }

    private C3913d(Context context) {
        C3910c a = C3910c.m6130a();
        if (a != null) {
            this.f18302b = C3891a.m6196a();
            this.f18303c = C3888a.m6262a(context);
            this.f18304d = a.f18283p;
            this.f18305e = context;
            C3969w.m5879a().m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    C3913d.m6097a(C3913d.this);
                }
            });
        }
    }

    /* renamed from: a */
    public static C3913d m6098a(Context context) {
        if (f18301a == null) {
            f18301a = new C3913d(context);
        }
        return f18301a;
    }

    /* renamed from: a */
    public static void m6095a(final Thread thread, final int i, final String str, final String str2, final String str3, final Map<String, String> map) {
        C3969w.m5879a().m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C3913d.f18301a == null) {
                        C3971x.m5864e("[ExtraCrashManager] Extra crash manager has not been initialized.", new Object[0]);
                    } else {
                        C3913d.m6096a(C3913d.f18301a, thread, i, str, str2, str3, map);
                    }
                } catch (Throwable th) {
                    if (!C3971x.m5867b(th)) {
                        th.printStackTrace();
                    }
                    C3971x.m5864e("[ExtraCrashManager] Crash error %s %s %s", str, str2, str3);
                }
            }
        });
    }
}
