package com.tencent.bugly.crashreport.common.strategy;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.AbstractC12197a;
import com.tencent.bugly.crashreport.biz.C12209b;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.proguard.AbstractC12282o;
import com.tencent.bugly.proguard.C12263as;
import com.tencent.bugly.proguard.C12283p;
import com.tencent.bugly.proguard.C12286r;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.bugly.crashreport.common.strategy.a */
/* loaded from: classes5.dex */
public final class C12216a {

    /* renamed from: a */
    public static int f41490a = 1000;

    /* renamed from: b */
    private static C12216a f41491b;

    /* renamed from: h */
    private static String f41492h;

    /* renamed from: c */
    private final List<AbstractC12197a> f41493c;

    /* renamed from: g */
    private Context f41497g;

    /* renamed from: f */
    private StrategyBean f41496f = null;

    /* renamed from: e */
    private final StrategyBean f41495e = new StrategyBean();

    /* renamed from: d */
    private final C12294w f41494d = C12294w.m30584a();

    private C12216a(Context context, List<AbstractC12197a> list) {
        this.f41497g = context;
        this.f41493c = list;
    }

    /* renamed from: a */
    public static synchronized C12216a m30915a(Context context, List<AbstractC12197a> list) {
        C12216a aVar;
        synchronized (C12216a.class) {
            if (f41491b == null) {
                f41491b = new C12216a(context, list);
            }
            aVar = f41491b;
        }
        return aVar;
    }

    /* renamed from: a */
    public final void m30916a(long j) {
        this.f41494d.m30582a(new Thread() { // from class: com.tencent.bugly.crashreport.common.strategy.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    Map<String, byte[]> a = C12283p.m30661a().m30658a(C12216a.f41490a, (AbstractC12282o) null, true);
                    if (a != null) {
                        byte[] bArr = a.get("device");
                        byte[] bArr2 = a.get("gateway");
                        if (bArr != null) {
                            C12213a.m30993a(C12216a.this.f41497g).m30978e(new String(bArr));
                        }
                        if (bArr2 != null) {
                            C12213a.m30993a(C12216a.this.f41497g).m30980d(new String(bArr2));
                        }
                    }
                    C12216a aVar = C12216a.this;
                    C12216a aVar2 = C12216a.this;
                    aVar.f41496f = C12216a.m30906d();
                    if (C12216a.this.f41496f != null) {
                        if (!C12300z.m30532a(C12216a.f41492h) && C12300z.m30506c(C12216a.f41492h)) {
                            C12216a.this.f41496f.f41482r = C12216a.f41492h;
                            C12216a.this.f41496f.f41483s = C12216a.f41492h;
                        } else if (C12213a.m30989b() == null || !"oversea".equals(C12213a.m30989b().f41459z)) {
                            if (TextUtils.isEmpty(C12216a.this.f41496f.f41482r)) {
                                C12216a.this.f41496f.f41482r = StrategyBean.f41466b;
                            }
                            if (TextUtils.isEmpty(C12216a.this.f41496f.f41483s)) {
                                C12216a.this.f41496f.f41483s = StrategyBean.f41467c;
                            }
                        } else if ("http://android.bugly.qq.com/rqd/async".equals(C12216a.this.f41496f.f41483s) || "http://aexception.bugly.qq.com:8012/rqd/async".equals(C12216a.this.f41496f.f41483s) || TextUtils.isEmpty(C12216a.this.f41496f.f41483s)) {
                            C12216a.this.f41496f.f41482r = StrategyBean.f41466b;
                            C12216a.this.f41496f.f41483s = StrategyBean.f41467c;
                        }
                    }
                } catch (Throwable th) {
                    if (!C12296x.m30575a(th)) {
                        th.printStackTrace();
                    }
                }
                C12216a aVar3 = C12216a.this;
                aVar3.m30914a(aVar3.f41496f, false);
            }
        }, j);
    }

    /* renamed from: a */
    public static synchronized C12216a m30917a() {
        C12216a aVar;
        synchronized (C12216a.class) {
            aVar = f41491b;
        }
        return aVar;
    }

    /* renamed from: b */
    public final synchronized boolean m30909b() {
        return this.f41496f != null;
    }

    /* renamed from: c */
    public final StrategyBean m30907c() {
        StrategyBean strategyBean = this.f41496f;
        if (strategyBean != null) {
            if (!C12300z.m30506c(strategyBean.f41482r)) {
                this.f41496f.f41482r = StrategyBean.f41466b;
            }
            if (!C12300z.m30506c(this.f41496f.f41483s)) {
                this.f41496f.f41483s = StrategyBean.f41467c;
            }
            return this.f41496f;
        }
        if (!C12300z.m30532a(f41492h) && C12300z.m30506c(f41492h)) {
            StrategyBean strategyBean2 = this.f41495e;
            String str = f41492h;
            strategyBean2.f41482r = str;
            strategyBean2.f41483s = str;
        }
        return this.f41495e;
    }

    /* renamed from: a */
    protected final void m30914a(StrategyBean strategyBean, boolean z) {
        C12296x.m30571c("[Strategy] Notify %s", C12209b.class.getName());
        C12209b.m31045a(strategyBean, z);
        for (AbstractC12197a aVar : this.f41493c) {
            try {
                C12296x.m30571c("[Strategy] Notify %s", aVar.getClass().getName());
                aVar.onServerStrategyChanged(strategyBean);
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m30910a(String str) {
        if (C12300z.m30532a(str) || !C12300z.m30506c(str)) {
            C12296x.m30570d("URL user set is invalid.", new Object[0]);
        } else {
            f41492h = str;
        }
    }

    /* renamed from: a */
    public final void m30911a(C12263as asVar) {
        if (asVar != null) {
            if (this.f41496f == null || asVar.f41805h != this.f41496f.f41480p) {
                StrategyBean strategyBean = new StrategyBean();
                strategyBean.f41471g = asVar.f41798a;
                strategyBean.f41473i = asVar.f41800c;
                strategyBean.f41472h = asVar.f41799b;
                if (C12300z.m30532a(f41492h) || !C12300z.m30506c(f41492h)) {
                    if (C12300z.m30506c(asVar.f41801d)) {
                        C12296x.m30571c("[Strategy] Upload url changes to %s", asVar.f41801d);
                        strategyBean.f41482r = asVar.f41801d;
                    }
                    if (C12300z.m30506c(asVar.f41802e)) {
                        C12296x.m30571c("[Strategy] Exception upload url changes to %s", asVar.f41802e);
                        strategyBean.f41483s = asVar.f41802e;
                    }
                }
                if (asVar.f41803f != null && !C12300z.m30532a(asVar.f41803f.f41793a)) {
                    strategyBean.f41485u = asVar.f41803f.f41793a;
                }
                if (asVar.f41805h != 0) {
                    strategyBean.f41480p = asVar.f41805h;
                }
                if (asVar.f41804g != null && asVar.f41804g.size() > 0) {
                    strategyBean.f41486v = asVar.f41804g;
                    String str = asVar.f41804g.get("B11");
                    if (str == null || !str.equals("1")) {
                        strategyBean.f41474j = false;
                    } else {
                        strategyBean.f41474j = true;
                    }
                    String str2 = asVar.f41804g.get("B3");
                    if (str2 != null) {
                        strategyBean.f41489y = Long.valueOf(str2).longValue();
                    }
                    strategyBean.f41481q = asVar.f41806i;
                    strategyBean.f41488x = asVar.f41806i;
                    String str3 = asVar.f41804g.get("B27");
                    if (str3 != null && str3.length() > 0) {
                        try {
                            int parseInt = Integer.parseInt(str3);
                            if (parseInt > 0) {
                                strategyBean.f41487w = parseInt;
                            }
                        } catch (Exception e) {
                            if (!C12296x.m30575a(e)) {
                                e.printStackTrace();
                            }
                        }
                    }
                    String str4 = asVar.f41804g.get("B25");
                    if (str4 == null || !str4.equals("1")) {
                        strategyBean.f41476l = false;
                    } else {
                        strategyBean.f41476l = true;
                    }
                }
                C12296x.m30576a("[Strategy] enableCrashReport:%b, enableQuery:%b, enableUserInfo:%b, enableAnr:%b, enableBlock:%b, enableSession:%b, enableSessionTimer:%b, sessionOverTime:%d, enableCocos:%b, strategyLastUpdateTime:%d", Boolean.valueOf(strategyBean.f41471g), Boolean.valueOf(strategyBean.f41473i), Boolean.valueOf(strategyBean.f41472h), Boolean.valueOf(strategyBean.f41474j), Boolean.valueOf(strategyBean.f41475k), Boolean.valueOf(strategyBean.f41478n), Boolean.valueOf(strategyBean.f41479o), Long.valueOf(strategyBean.f41481q), Boolean.valueOf(strategyBean.f41476l), Long.valueOf(strategyBean.f41480p));
                this.f41496f = strategyBean;
                if (!C12300z.m30506c(asVar.f41801d)) {
                    C12296x.m30571c("[Strategy] download url is null", new Object[0]);
                    this.f41496f.f41482r = "";
                }
                if (!C12300z.m30506c(asVar.f41802e)) {
                    C12296x.m30571c("[Strategy] download crashurl is null", new Object[0]);
                    this.f41496f.f41483s = "";
                }
                C12283p.m30661a().m30637b(2);
                C12286r rVar = new C12286r();
                rVar.f41898b = 2;
                rVar.f41897a = strategyBean.f41469e;
                rVar.f41901e = strategyBean.f41470f;
                rVar.f41903g = C12300z.m30540a(strategyBean);
                C12283p.m30661a().m30645a(rVar);
                m30914a(strategyBean, true);
            }
        }
    }

    /* renamed from: d */
    public static StrategyBean m30906d() {
        List<C12286r> a = C12283p.m30661a().m30660a(2);
        if (a == null || a.size() <= 0) {
            return null;
        }
        C12286r rVar = a.get(0);
        if (rVar.f41903g != null) {
            return (StrategyBean) C12300z.m30522a(rVar.f41903g, StrategyBean.CREATOR);
        }
        return null;
    }
}
