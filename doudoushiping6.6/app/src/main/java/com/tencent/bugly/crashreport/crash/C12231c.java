package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import android.os.Build;
import com.google.android.exoplayer2.C6240h;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.anr.C12226b;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.AbstractC12282o;
import com.tencent.bugly.proguard.C12283p;
import com.tencent.bugly.proguard.C12286r;
import com.tencent.bugly.proguard.C12289u;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.tencent.bugly.crashreport.crash.c */
/* loaded from: classes5.dex */
public final class C12231c {

    /* renamed from: a */
    public static int f41602a = 0;

    /* renamed from: b */
    public static boolean f41603b = false;

    /* renamed from: c */
    public static int f41604c = 2;

    /* renamed from: d */
    public static boolean f41605d = true;

    /* renamed from: e */
    public static int f41606e = 20480;

    /* renamed from: f */
    public static int f41607f = 20480;

    /* renamed from: g */
    public static long f41608g = 604800000;

    /* renamed from: h */
    public static String f41609h = null;

    /* renamed from: i */
    public static boolean f41610i = false;

    /* renamed from: j */
    public static String f41611j = null;

    /* renamed from: k */
    public static int f41612k = 5000;

    /* renamed from: l */
    public static boolean f41613l = true;

    /* renamed from: m */
    public static boolean f41614m;

    /* renamed from: n */
    public static String f41615n;

    /* renamed from: o */
    public static String f41616o;

    /* renamed from: r */
    private static C12231c f41617r;

    /* renamed from: p */
    public final C12229b f41618p;

    /* renamed from: q */
    private final Context f41619q;

    /* renamed from: s */
    private final C12237e f41620s;

    /* renamed from: t */
    private final NativeCrashHandler f41621t;

    /* renamed from: v */
    private C12294w f41623v;

    /* renamed from: w */
    private final C12226b f41624w;

    /* renamed from: x */
    private Boolean f41625x;

    /* renamed from: y */
    private int f41626y = 31;

    /* renamed from: z */
    private boolean f41627z = false;

    /* renamed from: u */
    private C12216a f41622u = C12216a.m30917a();

    private C12231c(int i, Context context, C12294w wVar, boolean z, BuglyStrategy.C12196a aVar, AbstractC12282o oVar, String str) {
        f41602a = i;
        Context a = C12300z.m30546a(context);
        this.f41619q = a;
        this.f41623v = wVar;
        this.f41618p = new C12229b(i, a, C12289u.m30621a(), C12283p.m30661a(), this.f41622u, aVar, oVar);
        C12213a a2 = C12213a.m30993a(a);
        this.f41620s = new C12237e(a, this.f41618p, this.f41622u, a2);
        this.f41621t = NativeCrashHandler.getInstance(a, a2, this.f41618p, this.f41622u, wVar, z, str);
        a2.f41386F = this.f41621t;
        this.f41624w = new C12226b(a, this.f41622u, a2, wVar, this.f41618p);
    }

    /* renamed from: a */
    public static synchronized C12231c m30854a(int i, Context context, boolean z, BuglyStrategy.C12196a aVar, AbstractC12282o oVar, String str) {
        C12231c cVar;
        synchronized (C12231c.class) {
            if (f41617r == null) {
                f41617r = new C12231c(1004, context, C12294w.m30584a(), z, aVar, null, null);
            }
            cVar = f41617r;
        }
        return cVar;
    }

    /* renamed from: a */
    public static synchronized C12231c m30856a() {
        C12231c cVar;
        synchronized (C12231c.class) {
            cVar = f41617r;
        }
        return cVar;
    }

    /* renamed from: a */
    public final void m30852a(StrategyBean strategyBean) {
        this.f41620s.m30821a(strategyBean);
        this.f41621t.onStrategyChanged(strategyBean);
        this.f41624w.m30885c();
        C12294w.m30584a().m30582a(new C122332(), 3000L);
    }

    /* renamed from: b */
    public final boolean m30846b() {
        Boolean bool = this.f41625x;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = C12213a.m30989b().f41437d;
        List<C12286r> a = C12283p.m30661a().m30660a(1);
        ArrayList arrayList = new ArrayList();
        if (a == null || a.size() <= 0) {
            this.f41625x = false;
            return false;
        }
        for (C12286r rVar : a) {
            if (str.equals(rVar.f41899c)) {
                this.f41625x = true;
                arrayList.add(rVar);
            }
        }
        if (arrayList.size() > 0) {
            C12283p.m30661a().m30639a(arrayList);
        }
        return true;
    }

    /* renamed from: c */
    public final synchronized void m30844c() {
        this.f41620s.m30822a();
        this.f41621t.setUserOpened(true);
        if (Build.VERSION.SDK_INT <= 19) {
            this.f41624w.m30888a(true);
        } else {
            this.f41624w.m30883d();
        }
    }

    /* renamed from: d */
    public final synchronized void m30843d() {
        this.f41620s.m30816b();
        this.f41621t.setUserOpened(false);
        if (Build.VERSION.SDK_INT < 19) {
            this.f41624w.m30888a(false);
        } else {
            this.f41624w.m30882e();
        }
    }

    /* renamed from: e */
    public final void m30842e() {
        this.f41620s.m30822a();
    }

    /* renamed from: f */
    public final void m30841f() {
        this.f41621t.setUserOpened(false);
    }

    /* renamed from: g */
    public final void m30840g() {
        this.f41621t.setUserOpened(true);
    }

    /* renamed from: h */
    public final void m30839h() {
        if (Build.VERSION.SDK_INT <= 19) {
            this.f41624w.m30888a(true);
        } else {
            this.f41624w.m30883d();
        }
    }

    /* renamed from: i */
    public final void m30838i() {
        if (Build.VERSION.SDK_INT < 19) {
            this.f41624w.m30888a(false);
        } else {
            this.f41624w.m30882e();
        }
    }

    /* renamed from: a */
    public final synchronized void m30847a(boolean z, boolean z2, boolean z3) {
        this.f41621t.testNativeCrash(z, z2, z3);
    }

    /* renamed from: j */
    public final synchronized void m30837j() {
        C12226b bVar = this.f41624w;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i < 30) {
                C12296x.m30576a("try main sleep for make a test anr! try:%d/30 , kill it if you don't want to wait!", Integer.valueOf(i2));
                C12300z.m30519b((long) C6240h.f19327a);
                i = i2;
            }
        }
    }

    /* renamed from: k */
    public final boolean m30836k() {
        return this.f41624w.m30894a();
    }

    /* renamed from: a */
    public final void m30849a(final Thread thread, final Throwable th, boolean z, String str, byte[] bArr, final boolean z2) {
        this.f41623v.m30583a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C12296x.m30571c("post a throwable %b", Boolean.valueOf(r2));
                    C12231c.this.f41620s.m30818a(thread, th, false, r5, r6);
                    if (z2) {
                        C12296x.m30576a("clear user datas", new Object[0]);
                        C12213a.m30993a(C12231c.this.f41619q).m31013C();
                    }
                } catch (Throwable th2) {
                    if (!C12296x.m30572b(th2)) {
                        th2.printStackTrace();
                    }
                    C12296x.m30569e("java catch error: %s", th.toString());
                }
            }
        });
    }

    /* renamed from: a */
    public final void m30851a(CrashDetailBean crashDetailBean) {
        this.f41618p.m30858e(crashDetailBean);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.bugly.crashreport.crash.c$2 */
    /* loaded from: classes5.dex */
    public final class C122332 extends Thread {
        C122332() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ArrayList arrayList;
            if (C12300z.m30543a(C12231c.this.f41619q, "local_crash_lock", 10000L)) {
                List<CrashDetailBean> a = C12231c.this.f41618p.m30877a();
                if (a != null && a.size() > 0) {
                    C12296x.m30571c("Size of crash list: %s", Integer.valueOf(a.size()));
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
                    C12231c.this.f41618p.m30869a(arrayList, 0L, false, false, false);
                }
                C12300z.m30518b(C12231c.this.f41619q, "local_crash_lock");
            }
        }
    }

    /* renamed from: a */
    public final void m30853a(long j) {
        C12294w.m30584a().m30582a(new C122332(), j);
    }

    /* renamed from: l */
    public final void m30835l() {
        this.f41621t.checkUploadRecordCrash();
    }

    /* renamed from: m */
    public final void m30834m() {
        if (C12213a.m30989b().f41437d.equals(AppInfo.m31027a(this.f41619q))) {
            this.f41621t.removeEmptyNativeRecordFiles();
        }
    }

    /* renamed from: a */
    public final void m30855a(int i) {
        this.f41626y = i;
    }

    /* renamed from: a */
    public final void m30848a(boolean z) {
        this.f41627z = z;
    }

    /* renamed from: n */
    public final boolean m30833n() {
        return this.f41627z;
    }

    /* renamed from: o */
    public final boolean m30832o() {
        return (this.f41626y & 16) > 0;
    }

    /* renamed from: p */
    public final boolean m30831p() {
        return (this.f41626y & 8) > 0;
    }

    /* renamed from: q */
    public final boolean m30830q() {
        return (this.f41626y & 4) > 0;
    }

    /* renamed from: r */
    public final boolean m30829r() {
        return (this.f41626y & 2) > 0;
    }

    /* renamed from: s */
    public final boolean m30828s() {
        return (this.f41626y & 1) > 0;
    }
}
