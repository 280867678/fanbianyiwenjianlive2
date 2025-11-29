package com.tencent.bugly.crashreport.common.strategy;

import android.content.Context;
import com.tencent.bugly.AbstractC3873a;
import com.tencent.bugly.crashreport.biz.C3884b;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.proguard.AbstractC3957o;
import com.tencent.bugly.proguard.C3938ap;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3961r;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.util.List;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.common.strategy.a */
/* loaded from: classes.dex */
public final class C3891a {

    /* renamed from: a */
    public static int f18150a = 1000;

    /* renamed from: b */
    private static C3891a f18151b;

    /* renamed from: h */
    private static String f18152h;

    /* renamed from: c */
    private final List<AbstractC3873a> f18153c;

    /* renamed from: d */
    private final C3969w f18154d;

    /* renamed from: e */
    private final StrategyBean f18155e;

    /* renamed from: f */
    private StrategyBean f18156f = null;

    /* renamed from: g */
    private Context f18157g;

    private C3891a(Context context, List<AbstractC3873a> list) {
        String str;
        this.f18157g = context;
        if (C3888a.m6262a(context) != null) {
            String str2 = C3888a.m6262a(context).f18123y;
            if ("oversea".equals(str2)) {
                StrategyBean.f18128a = "https://astat.bugly.qcloud.com/rqd/async";
                str = "https://astat.bugly.qcloud.com/rqd/async";
            } else if ("na_https".equals(str2)) {
                StrategyBean.f18128a = "https://astat.bugly.cros.wr.pvp.net/:8180/rqd/async";
                str = "https://astat.bugly.cros.wr.pvp.net/:8180/rqd/async";
            }
            StrategyBean.f18129b = str;
        }
        this.f18155e = new StrategyBean();
        this.f18153c = list;
        this.f18154d = C3969w.m5879a();
    }

    /* renamed from: a */
    public static synchronized C3891a m6194a(Context context, List<AbstractC3873a> list) {
        C3891a aVar;
        synchronized (C3891a.class) {
            if (f18151b == null) {
                f18151b = new C3891a(context, list);
            }
            aVar = f18151b;
        }
        return aVar;
    }

    /* renamed from: a */
    public final void m6195a(long j) {
        this.f18154d.m5877a(new Thread() { // from class: com.tencent.bugly.crashreport.common.strategy.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    Map<String, byte[]> a = C3958p.m5937a().m5934a(C3891a.f18150a, (AbstractC3957o) null, true);
                    if (a != null) {
                        byte[] bArr = a.get("device");
                        byte[] bArr2 = a.get("gateway");
                        if (bArr != null) {
                            C3888a.m6262a(C3891a.this.f18157g).m6245f(new String(bArr));
                        }
                        if (bArr2 != null) {
                            C3888a.m6262a(C3891a.this.f18157g).m6247e(new String(bArr2));
                        }
                    }
                    C3891a aVar = C3891a.this;
                    C3891a aVar2 = C3891a.this;
                    aVar.f18156f = C3891a.m6185d();
                    if (C3891a.this.f18156f != null) {
                        if (C3975z.m5828a(C3891a.f18152h) || !C3975z.m5808c(C3891a.f18152h)) {
                            C3891a.this.f18156f.f18143p = StrategyBean.f18128a;
                            C3891a.this.f18156f.f18144q = StrategyBean.f18129b;
                        } else {
                            C3891a.this.f18156f.f18143p = C3891a.f18152h;
                            C3891a.this.f18156f.f18144q = C3891a.f18152h;
                        }
                    }
                } catch (Throwable th) {
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                }
                C3891a aVar3 = C3891a.this;
                aVar3.m6193a(aVar3.f18156f, false);
            }
        }, j);
    }

    /* renamed from: a */
    public static synchronized C3891a m6196a() {
        C3891a aVar;
        synchronized (C3891a.class) {
            aVar = f18151b;
        }
        return aVar;
    }

    /* renamed from: b */
    public final synchronized boolean m6188b() {
        return this.f18156f != null;
    }

    /* renamed from: c */
    public final StrategyBean m6186c() {
        StrategyBean strategyBean = this.f18156f;
        if (strategyBean != null) {
            if (!C3975z.m5808c(strategyBean.f18143p)) {
                this.f18156f.f18143p = StrategyBean.f18128a;
            }
            if (!C3975z.m5808c(this.f18156f.f18144q)) {
                this.f18156f.f18144q = StrategyBean.f18129b;
            }
            return this.f18156f;
        }
        if (!C3975z.m5828a(f18152h) && C3975z.m5808c(f18152h)) {
            StrategyBean strategyBean2 = this.f18155e;
            String str = f18152h;
            strategyBean2.f18143p = str;
            strategyBean2.f18144q = str;
        }
        return this.f18155e;
    }

    /* renamed from: a */
    protected final void m6193a(StrategyBean strategyBean, boolean z) {
        C3971x.m5866c("[Strategy] Notify %s", C3884b.class.getName());
        C3884b.m6295a(strategyBean, z);
        for (AbstractC3873a aVar : this.f18153c) {
            try {
                C3971x.m5866c("[Strategy] Notify %s", aVar.getClass().getName());
                aVar.onServerStrategyChanged(strategyBean);
            } catch (Throwable th) {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m6189a(String str) {
        if (C3975z.m5828a(str) || !C3975z.m5808c(str)) {
            C3971x.m5865d("URL user set is invalid.", new Object[0]);
        } else {
            f18152h = str;
        }
    }

    /* renamed from: a */
    public final void m6190a(C3938ap apVar) {
        if (apVar != null) {
            if (this.f18156f == null || apVar.f18470h != this.f18156f.f18141n) {
                StrategyBean strategyBean = new StrategyBean();
                strategyBean.f18132e = apVar.f18463a;
                strategyBean.f18134g = apVar.f18465c;
                strategyBean.f18133f = apVar.f18464b;
                if (C3975z.m5828a(f18152h) || !C3975z.m5808c(f18152h)) {
                    if (C3975z.m5808c(apVar.f18466d)) {
                        C3971x.m5866c("[Strategy] Upload url changes to %s", apVar.f18466d);
                        strategyBean.f18143p = apVar.f18466d;
                    }
                    if (C3975z.m5808c(apVar.f18467e)) {
                        C3971x.m5866c("[Strategy] Exception upload url changes to %s", apVar.f18467e);
                        strategyBean.f18144q = apVar.f18467e;
                    }
                }
                if (apVar.f18468f != null && !C3975z.m5828a(apVar.f18468f.f18458a)) {
                    strategyBean.f18145r = apVar.f18468f.f18458a;
                }
                if (apVar.f18470h != 0) {
                    strategyBean.f18141n = apVar.f18470h;
                }
                if (apVar.f18469g != null && apVar.f18469g.size() > 0) {
                    strategyBean.f18146s = apVar.f18469g;
                    String str = apVar.f18469g.get("B11");
                    if (str == null || !str.equals("1")) {
                        strategyBean.f18135h = false;
                    } else {
                        strategyBean.f18135h = true;
                    }
                    String str2 = apVar.f18469g.get("B3");
                    if (str2 != null) {
                        strategyBean.f18149v = Long.valueOf(str2).longValue();
                    }
                    strategyBean.f18142o = apVar.f18471i;
                    strategyBean.f18148u = apVar.f18471i;
                    String str3 = apVar.f18469g.get("B27");
                    if (str3 != null && str3.length() > 0) {
                        try {
                            int parseInt = Integer.parseInt(str3);
                            if (parseInt > 0) {
                                strategyBean.f18147t = parseInt;
                            }
                        } catch (Exception e) {
                            if (!C3971x.m5870a(e)) {
                                e.printStackTrace();
                            }
                        }
                    }
                    String str4 = apVar.f18469g.get("B25");
                    if (str4 == null || !str4.equals("1")) {
                        strategyBean.f18137j = false;
                    } else {
                        strategyBean.f18137j = true;
                    }
                }
                C3971x.m5871a("[Strategy] enableCrashReport:%b, enableQuery:%b, enableUserInfo:%b, enableAnr:%b, enableBlock:%b, enableSession:%b, enableSessionTimer:%b, sessionOverTime:%d, enableCocos:%b, strategyLastUpdateTime:%d", Boolean.valueOf(strategyBean.f18132e), Boolean.valueOf(strategyBean.f18134g), Boolean.valueOf(strategyBean.f18133f), Boolean.valueOf(strategyBean.f18135h), Boolean.valueOf(strategyBean.f18136i), Boolean.valueOf(strategyBean.f18139l), Boolean.valueOf(strategyBean.f18140m), Long.valueOf(strategyBean.f18142o), Boolean.valueOf(strategyBean.f18137j), Long.valueOf(strategyBean.f18141n));
                this.f18156f = strategyBean;
                if (!C3975z.m5808c(apVar.f18466d)) {
                    C3971x.m5866c("[Strategy] download url is null", new Object[0]);
                    this.f18156f.f18143p = "";
                }
                if (!C3975z.m5808c(apVar.f18467e)) {
                    C3971x.m5866c("[Strategy] download crashurl is null", new Object[0]);
                    this.f18156f.f18144q = "";
                }
                C3958p.m5937a().m5914b(2);
                C3961r rVar = new C3961r();
                rVar.f18563b = 2;
                rVar.f18562a = strategyBean.f18130c;
                rVar.f18566e = strategyBean.f18131d;
                rVar.f18568g = C3975z.m5836a(strategyBean);
                C3958p.m5937a().m5922a(rVar);
                m6193a(strategyBean, true);
            }
        }
    }

    /* renamed from: d */
    public static StrategyBean m6185d() {
        List<C3961r> a = C3958p.m5937a().m5936a(2);
        if (a == null || a.size() <= 0) {
            return null;
        }
        C3961r rVar = a.get(0);
        if (rVar.f18568g != null) {
            return (StrategyBean) C3975z.m5820a(rVar.f18568g, StrategyBean.CREATOR);
        }
        return null;
    }
}
