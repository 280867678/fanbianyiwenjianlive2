package com.download.library;

import android.app.Activity;
import android.content.Intent;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.download.library.AbstractC4028m;
import com.just.agentweb.DefaultWebClient;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p063c.p245l.p246a.C3166d;
import p063c.p245l.p246a.ExecutorC3163c;

/* renamed from: com.download.library.j */
/* loaded from: classes.dex */
public class C4014j {

    /* renamed from: a */
    private static final String f15020a = "Download-" + C4014j.class.getSimpleName();

    /* renamed from: b */
    private final Executor f15021b;

    /* renamed from: c */
    private final Executor f15022c;

    /* renamed from: d */
    private volatile ExecutorC3163c f15023d;

    /* renamed from: e */
    private final Object f15024e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.download.library.j$a */
    /* loaded from: classes.dex */
    public class RunnableC4015a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15025a;

        RunnableC4015a(Runnable runnable) {
            this.f15025a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            this.f15025a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.download.library.j$b */
    /* loaded from: classes.dex */
    public class RunnableC4016b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15027a;

        RunnableC4016b(Runnable runnable) {
            this.f15027a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            this.f15027a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$c */
    /* loaded from: classes.dex */
    public class RunnableC4017c implements Runnable {

        /* renamed from: a */
        private final C4023k f15029a;

        /* renamed from: b */
        private final C4025l f15030b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$c$a */
        /* loaded from: classes.dex */
        public class RunnableC4018a implements Runnable {
            RunnableC4018a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    int intValue = RunnableC4017c.this.f15030b.m12784o().intValue();
                    C4014j m12869e = C4014j.m12869e();
                    RunnableC4017c runnableC4017c = RunnableC4017c.this;
                    m12869e.m12870d(new RunnableC4019d(intValue, runnableC4017c.f15030b, RunnableC4017c.this.f15029a));
                } catch (Throwable th) {
                    th.printStackTrace();
                    RunnableC4017c.this.f15029a.m12854B();
                    RunnableC4017c runnableC4017c2 = RunnableC4017c.this;
                    C4014j.this.m12867g(runnableC4017c2.f15029a);
                }
            }
        }

        public RunnableC4017c(C4023k c4023k, C4025l c4025l) {
            this.f15029a = c4023k;
            this.f15030b = c4025l;
        }

        /* renamed from: c */
        private void m12863c(Executor executor) {
            executor.execute(new RunnableC4018a());
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00fa A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:2:0x0000, B:41:0x0008, B:44:0x0034, B:4:0x0059, B:6:0x0063, B:7:0x0068, B:9:0x0078, B:11:0x0080, B:12:0x0097, B:13:0x0099, B:14:0x00f2, B:16:0x00fa, B:18:0x0107, B:19:0x010b, B:22:0x010f, B:23:0x0115, B:24:0x011c, B:25:0x008b, B:26:0x009d, B:28:0x00a9, B:30:0x00b1, B:31:0x00d0, B:32:0x00c0, B:33:0x00d3, B:36:0x00df, B:39:0x00ea, B:47:0x0056), top: B:1:0x0000, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0115 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:2:0x0000, B:41:0x0008, B:44:0x0034, B:4:0x0059, B:6:0x0063, B:7:0x0068, B:9:0x0078, B:11:0x0080, B:12:0x0097, B:13:0x0099, B:14:0x00f2, B:16:0x00fa, B:18:0x0107, B:19:0x010b, B:22:0x010f, B:23:0x0115, B:24:0x011c, B:25:0x008b, B:26:0x009d, B:28:0x00a9, B:30:0x00b1, B:31:0x00d0, B:32:0x00c0, B:33:0x00d3, B:36:0x00df, B:39:0x00ea, B:47:0x0056), top: B:1:0x0000, inners: #0, #1 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            File m12720e;
            C4023k c4023k;
            try {
                if (this.f15029a.m12848F() != null) {
                    try {
                        Class<?> cls = this.f15029a.m12848F().getClass();
                        boolean z = false;
                        Class<?> cls2 = Long.TYPE;
                        if (cls.getDeclaredMethod("onProgress", String.class, cls2, cls2, cls2).getAnnotation(AbstractC4028m.AbstractC4029a.class) != null) {
                            z = true;
                        }
                        this.f15030b.f15087q = z;
                        C4043u m12707r = C4043u.m12707r();
                        String str = C4014j.f15020a;
                        m12707r.m12700y(str, " callback in main-Thread:" + z);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (this.f15029a.m12843K() != 1004) {
                    this.f15029a.m12832Z();
                }
                this.f15029a.m12806w0(DefaultWebClient.DERECT_OPEN_OTHER_PAGE);
                if (this.f15029a.m12847G() == null) {
                    if (this.f15029a.m12836R()) {
                        m12720e = C4043u.m12707r().m12725D(this.f15029a, null);
                    } else {
                        C4043u m12707r2 = C4043u.m12707r();
                        C4023k c4023k2 = this.f15029a;
                        m12720e = m12707r2.m12721d(c4023k2.f15065x, c4023k2);
                    }
                    c4023k = this.f15029a;
                } else if (!this.f15029a.m12847G().isDirectory()) {
                    if (!this.f15029a.m12847G().exists()) {
                        try {
                            this.f15029a.m12847G().createNewFile();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            this.f15029a.m12818n0(null);
                        }
                    }
                    if (this.f15029a.m12847G() != null) {
                        throw new RuntimeException("target file can't be created . ");
                    }
                    this.f15029a.m12801z();
                    m12863c(this.f15029a.m12744s() ? C4034p.m12764b() : C4034p.m12765a());
                    return;
                } else {
                    if (this.f15029a.m12836R()) {
                        C4043u m12707r3 = C4043u.m12707r();
                        C4023k c4023k3 = this.f15029a;
                        m12720e = m12707r3.m12725D(c4023k3, c4023k3.m12847G());
                    } else {
                        C4043u m12707r4 = C4043u.m12707r();
                        C4023k c4023k4 = this.f15029a;
                        m12720e = m12707r4.m12720e(c4023k4.f15065x, c4023k4, c4023k4.m12847G());
                    }
                    c4023k = this.f15029a;
                }
                c4023k.m12818n0(m12720e);
                if (this.f15029a.m12847G() != null) {
                }
            } catch (Throwable th) {
                C4014j.this.m12867g(this.f15029a);
                th.printStackTrace();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$d */
    /* loaded from: classes.dex */
    public final class RunnableC4019d implements Runnable {

        /* renamed from: a */
        private final int f15033a;

        /* renamed from: b */
        private final C4025l f15034b;

        /* renamed from: c */
        private final C4023k f15035c;

        /* renamed from: d */
        private final C4010h f15036d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$d$a */
        /* loaded from: classes.dex */
        public class RunnableC4020a implements Runnable {
            RunnableC4020a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent m12714k = C4043u.m12707r().m12714k(RunnableC4019d.this.f15035c.m12850D(), RunnableC4019d.this.f15035c);
                if (!(RunnableC4019d.this.f15035c.m12850D() instanceof Activity)) {
                    m12714k.addFlags(268435456);
                }
                RunnableC4019d.this.f15035c.m12850D().startActivity(m12714k);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$d$b */
        /* loaded from: classes.dex */
        public class CallableC4021b implements Callable<Boolean> {

            /* renamed from: a */
            final /* synthetic */ AbstractC4008f f15039a;

            /* renamed from: b */
            final /* synthetic */ Integer f15040b;

            /* renamed from: c */
            final /* synthetic */ C4023k f15041c;

            CallableC4021b(AbstractC4008f abstractC4008f, Integer num, C4023k c4023k) {
                this.f15039a = abstractC4008f;
                this.f15040b = num;
                this.f15041c = c4023k;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Boolean call() {
                C4006d c4006d;
                AbstractC4008f abstractC4008f = this.f15039a;
                if (this.f15040b.intValue() <= 512) {
                    c4006d = null;
                } else {
                    int intValue = this.f15040b.intValue();
                    c4006d = new C4006d(intValue, "failed , cause:" + C4025l.f15073c.get(this.f15040b.intValue()));
                }
                return Boolean.valueOf(abstractC4008f.onResult(c4006d, this.f15041c.m12846H(), this.f15041c.m12750m(), RunnableC4019d.this.f15035c));
            }
        }

        RunnableC4019d(int i, C4025l c4025l, C4023k c4023k) {
            this.f15033a = i;
            this.f15034b = c4025l;
            this.f15035c = c4023k;
            this.f15036d = c4023k.f15061S;
        }

        /* renamed from: b */
        private void m12861b() {
            C4014j.m12869e().m12868f().m14911i(new RunnableC4020a());
        }

        /* renamed from: d */
        private boolean m12859d(Integer num) {
            C4023k c4023k = this.f15035c;
            AbstractC4008f m12849E = c4023k.m12849E();
            if (m12849E == null) {
                return false;
            }
            return ((Boolean) C4014j.m12869e().m12868f().m14918b(new CallableC4021b(m12849E, num, c4023k))).booleanValue();
        }

        /* renamed from: c */
        void m12860c() {
            C4023k c4023k = this.f15035c;
            if (c4023k.m12837Q() && !c4023k.f15060R) {
                C4043u m12707r = C4043u.m12707r();
                String str = C4014j.f15020a;
                m12707r.m12700y(str, "destroyTask:" + c4023k.m12750m());
                c4023k.m12856A();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
            if (r1 != null) goto L18;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i;
            C4010h c4010h;
            C4023k c4023k = this.f15035c;
            try {
                i = this.f15033a;
            } finally {
                try {
                } finally {
                }
            }
            if (i == 1028) {
                C4010h c4010h2 = this.f15036d;
                if (c4010h2 != null) {
                    c4010h2.m12882k();
                }
            } else {
                if (i != 1030) {
                }
                c4023k.m12803y();
                boolean m12859d = m12859d(Integer.valueOf(this.f15033a));
                if (this.f15033a > 512) {
                    c4010h = this.f15036d;
                } else {
                    if (c4023k.m12746q()) {
                        if (m12859d) {
                            c4010h = this.f15036d;
                            if (c4010h != null) {
                                c4010h.m12889d();
                            }
                        } else {
                            C4010h c4010h3 = this.f15036d;
                            if (c4010h3 != null) {
                                c4010h3.m12883j();
                            }
                        }
                    }
                    if (c4023k.m12748o()) {
                        m12861b();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$e */
    /* loaded from: classes.dex */
    public static class C4022e {

        /* renamed from: a */
        private static final C4014j f15043a = new C4014j(null);
    }

    private C4014j() {
        this.f15023d = null;
        this.f15024e = new Object();
        this.f15021b = C4034p.m12763c();
        this.f15022c = C4034p.m12762d();
    }

    /* synthetic */ C4014j(RunnableC4015a runnableC4015a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C4014j m12869e() {
        return C4022e.f15043a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12867g(C4023k c4023k) {
        if (!TextUtils.isEmpty(c4023k.m12750m())) {
            synchronized (this.f15024e) {
                if (!TextUtils.isEmpty(c4023k.m12750m())) {
                    C4031o.m12768d().m12767e(c4023k.m12750m());
                }
            }
        }
    }

    /* renamed from: c */
    void m12871c(Runnable runnable) {
        this.f15021b.execute(new RunnableC4015a(runnable));
    }

    /* renamed from: d */
    void m12870d(Runnable runnable) {
        this.f15022c.execute(new RunnableC4016b(runnable));
    }

    /* renamed from: f */
    ExecutorC3163c m12868f() {
        if (this.f15023d == null) {
            this.f15023d = C3166d.m14907a();
        }
        return this.f15023d;
    }

    /* renamed from: h */
    public boolean m12866h(C4023k c4023k) {
        if (TextUtils.isEmpty(c4023k.m12750m())) {
            return false;
        }
        synchronized (this.f15024e) {
            if (!C4031o.m12768d().m12769c(c4023k.m12750m())) {
                C4025l c4025l = (C4025l) C4025l.m12787l(c4023k);
                C4031o.m12768d().m12771a(c4023k.m12750m(), c4025l);
                m12871c(new RunnableC4017c(c4023k, c4025l));
                return true;
            }
            String str = f15020a;
            Log.e(str, "task exists:" + c4023k.m12750m());
            return false;
        }
    }
}
