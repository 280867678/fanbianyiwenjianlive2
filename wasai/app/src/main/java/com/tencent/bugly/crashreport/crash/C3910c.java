package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.anr.C3901b;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.AbstractC3957o;
import com.tencent.bugly.proguard.C3958p;
import com.tencent.bugly.proguard.C3961r;
import com.tencent.bugly.proguard.C3965u;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.c */
/* loaded from: classes.dex */
public final class C3910c {

    /* renamed from: a */
    public static int f18267a = 0;

    /* renamed from: b */
    public static boolean f18268b = false;

    /* renamed from: c */
    public static int f18269c = 2;

    /* renamed from: d */
    public static boolean f18270d = true;

    /* renamed from: e */
    public static int f18271e = 20480;

    /* renamed from: f */
    public static int f18272f = 20480;

    /* renamed from: g */
    public static long f18273g = 604800000;

    /* renamed from: h */
    public static String f18274h = null;

    /* renamed from: i */
    public static boolean f18275i = false;

    /* renamed from: j */
    public static String f18276j = null;

    /* renamed from: k */
    public static int f18277k = 5000;

    /* renamed from: l */
    public static boolean f18278l = true;

    /* renamed from: m */
    public static boolean f18279m = false;

    /* renamed from: n */
    public static String f18280n;

    /* renamed from: o */
    public static String f18281o;

    /* renamed from: r */
    private static C3910c f18282r;

    /* renamed from: p */
    public final C3908b f18283p;

    /* renamed from: q */
    private final Context f18284q;

    /* renamed from: s */
    private final C3916e f18285s;

    /* renamed from: t */
    private final NativeCrashHandler f18286t;

    /* renamed from: v */
    private C3969w f18288v;

    /* renamed from: w */
    private final C3901b f18289w;

    /* renamed from: x */
    private Boolean f18290x;

    /* renamed from: y */
    private int f18291y = 31;

    /* renamed from: z */
    private boolean f18292z = false;

    /* renamed from: u */
    private C3891a f18287u = C3891a.m6196a();

    private C3910c(int i, Context context, C3969w wVar, boolean z, BuglyStrategy.C3872a aVar, AbstractC3957o oVar, String str) {
        f18267a = i;
        Context a = C3975z.m5843a(context);
        this.f18284q = a;
        this.f18288v = wVar;
        C3965u a2 = C3965u.m5898a();
        C3958p a3 = C3958p.m5937a();
        this.f18283p = new C3908b(i, a, a2, a3, this.f18287u, aVar, oVar);
        C3888a a4 = C3888a.m6262a(a);
        this.f18285s = new C3916e(a, this.f18283p, this.f18287u, a4);
        this.f18286t = NativeCrashHandler.getInstance(a, a4, this.f18283p, this.f18287u, wVar, z, str);
        a4.f18062D = this.f18286t;
        this.f18289w = C3901b.m6171a(a, this.f18287u, a4, wVar, a3, this.f18283p, aVar);
    }

    /* renamed from: a */
    public static synchronized C3910c m6128a(int i, Context context, boolean z, BuglyStrategy.C3872a aVar, AbstractC3957o oVar, String str) {
        C3910c cVar;
        synchronized (C3910c.class) {
            if (f18282r == null) {
                f18282r = new C3910c(1004, context, C3969w.m5879a(), z, aVar, null, null);
            }
            cVar = f18282r;
        }
        return cVar;
    }

    /* renamed from: a */
    public static synchronized C3910c m6130a() {
        C3910c cVar;
        synchronized (C3910c.class) {
            cVar = f18282r;
        }
        return cVar;
    }

    /* renamed from: a */
    public final void m6126a(StrategyBean strategyBean) {
        this.f18285s.m6093a(strategyBean);
        this.f18286t.onStrategyChanged(strategyBean);
        this.f18289w.m6160c();
        C3969w.m5879a().m5877a(new C39122(), 3000L);
    }

    /* renamed from: b */
    public final boolean m6120b() {
        Boolean bool = this.f18290x;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = C3888a.m6258b().f18102d;
        List<C3961r> a = C3958p.m5937a().m5936a(1);
        ArrayList arrayList = new ArrayList();
        if (a == null || a.size() <= 0) {
            this.f18290x = false;
            return false;
        }
        for (C3961r rVar : a) {
            if (str.equals(rVar.f18564c)) {
                this.f18290x = true;
                arrayList.add(rVar);
            }
        }
        if (arrayList.size() > 0) {
            C3958p.m5937a().m5916a(arrayList);
        }
        return true;
    }

    /* renamed from: c */
    public final synchronized void m6118c() {
        this.f18285s.m6094a();
        this.f18286t.setUserOpened(true);
        this.f18289w.m6164a(true);
    }

    /* renamed from: d */
    public final synchronized void m6117d() {
        this.f18285s.m6088b();
        this.f18286t.setUserOpened(false);
        this.f18289w.m6164a(false);
    }

    /* renamed from: e */
    public final void m6116e() {
        this.f18285s.m6088b();
    }

    /* renamed from: f */
    public final void m6115f() {
        this.f18285s.m6094a();
    }

    /* renamed from: g */
    public final void m6114g() {
        this.f18286t.setUserOpened(false);
    }

    /* renamed from: h */
    public final void m6113h() {
        this.f18286t.setUserOpened(true);
    }

    /* renamed from: i */
    public final void m6112i() {
        this.f18289w.m6164a(true);
    }

    /* renamed from: j */
    public final void m6111j() {
        this.f18289w.m6164a(false);
    }

    /* renamed from: k */
    public final void m6110k() {
        this.f18286t.enableCatchAnrTrace();
    }

    /* renamed from: a */
    public final synchronized void m6121a(boolean z, boolean z2, boolean z3) {
        this.f18286t.testNativeCrash(z, z2, z3);
    }

    /* renamed from: l */
    public final synchronized void m6109l() {
        C3901b bVar = this.f18289w;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i < 30) {
                C3971x.m5871a("try main sleep for make a test anr! try:%d/30 , kill it if you don't want to wait!", Integer.valueOf(i2));
                C3975z.m5818b(5000L);
                i = i2;
            }
        }
    }

    /* renamed from: m */
    public final boolean m6108m() {
        return this.f18289w.m6173a();
    }

    /* renamed from: a */
    public final void m6123a(final Thread thread, final Throwable th, boolean z, String str, byte[] bArr, final boolean z2) {
        this.f18288v.m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C3971x.m5866c("post a throwable %b", Boolean.valueOf(r2));
                    C3910c.this.f18285s.m6090a(thread, th, false, r5, r6);
                    if (z2) {
                        C3971x.m5871a("clear user datas", new Object[0]);
                        C3888a.m6262a(C3910c.this.f18284q).m6227v();
                    }
                } catch (Throwable th2) {
                    if (!C3971x.m5867b(th2)) {
                        th2.printStackTrace();
                    }
                    C3971x.m5864e("java catch error: %s", th.toString());
                }
            }
        });
    }

    /* renamed from: a */
    public final void m6125a(CrashDetailBean crashDetailBean) {
        this.f18283p.m6132e(crashDetailBean);
    }

    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.crash.c$2 */
    /* loaded from: classes.dex */
    final class C39122 extends Thread {
        C39122() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ArrayList arrayList;
            if (!C3975z.m5840a(C3910c.this.f18284q, "local_crash_lock", 10000L)) {
                C3971x.m5866c("Failed to lock file for uploading local crash.", new Object[0]);
                return;
            }
            List<CrashDetailBean> a = C3910c.this.f18283p.m6151a();
            if (a == null || a.size() <= 0) {
                C3971x.m5866c("no crash need to be uploaded at this start", new Object[0]);
            } else {
                C3971x.m5866c("Size of crash list: %s", Integer.valueOf(a.size()));
                int size = a.size();
                if (size > 20) {
                    ArrayList arrayList2 = new ArrayList();
                    Collections.sort(a);
                    for (int i = 0; i < 20; i++) {
                        arrayList2.add(a.get((size - 1) - i));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = a;
                }
                C3910c.this.f18283p.m6143a(arrayList, 0L, false, false, false);
            }
            C3975z.m5817b(C3910c.this.f18284q, "local_crash_lock");
        }
    }

    /* renamed from: a */
    public final void m6127a(long j) {
        C3969w.m5879a().m5877a(new C39122(), j);
    }

    /* renamed from: n */
    public final void m6107n() {
        this.f18286t.checkUploadRecordCrash();
    }

    /* renamed from: o */
    public final void m6106o() {
        if (C3888a.m6258b().f18102d.equals(AppInfo.m6277a(this.f18284q))) {
            this.f18286t.removeEmptyNativeRecordFiles();
        }
    }

    /* renamed from: a */
    public final void m6129a(int i) {
        this.f18291y = i;
    }

    /* renamed from: a */
    public final void m6122a(boolean z) {
        this.f18292z = z;
    }

    /* renamed from: p */
    public final boolean m6105p() {
        return this.f18292z;
    }

    /* renamed from: q */
    public final boolean m6104q() {
        return (this.f18291y & 16) > 0;
    }

    /* renamed from: r */
    public final boolean m6103r() {
        return (this.f18291y & 8) > 0;
    }

    /* renamed from: s */
    public final boolean m6102s() {
        return (this.f18291y & 4) > 0;
    }

    /* renamed from: t */
    public final boolean m6101t() {
        return (this.f18291y & 2) > 0;
    }

    /* renamed from: u */
    public final boolean m6100u() {
        return (this.f18291y & 1) > 0;
    }
}
