package com.download.library;

import android.app.Activity;
import android.content.Intent;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.download.library.AbstractC4101m;
import com.just.agentweb.DefaultWebClient;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p063c.p249m.p250a.C3195d;
import p063c.p249m.p250a.ExecutorC3192c;

/* renamed from: com.download.library.j */
/* loaded from: classes.dex */
public class C4087j {

    /* renamed from: a */
    private static final String f15193a = "Download-" + C4087j.class.getSimpleName();

    /* renamed from: b */
    private final Executor f15194b;

    /* renamed from: c */
    private final Executor f15195c;

    /* renamed from: d */
    private volatile ExecutorC3192c f15196d;

    /* renamed from: e */
    private final Object f15197e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.download.library.j$a */
    /* loaded from: classes.dex */
    public class RunnableC4088a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15198a;

        RunnableC4088a(Runnable runnable) {
            this.f15198a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            this.f15198a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.download.library.j$b */
    /* loaded from: classes.dex */
    public class RunnableC4089b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15200a;

        RunnableC4089b(Runnable runnable) {
            this.f15200a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            this.f15200a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$c */
    /* loaded from: classes.dex */
    public class RunnableC4090c implements Runnable {

        /* renamed from: a */
        private final C4096k f15202a;

        /* renamed from: b */
        private final C4098l f15203b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$c$a */
        /* loaded from: classes.dex */
        public class RunnableC4091a implements Runnable {
            RunnableC4091a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    int intValue = RunnableC4090c.this.f15203b.m13695o().intValue();
                    C4087j m13780e = C4087j.m13780e();
                    RunnableC4090c runnableC4090c = RunnableC4090c.this;
                    m13780e.m13781d(new RunnableC4092d(intValue, runnableC4090c.f15203b, RunnableC4090c.this.f15202a));
                } catch (Throwable th) {
                    th.printStackTrace();
                    RunnableC4090c.this.f15202a.m13765B();
                    RunnableC4090c runnableC4090c2 = RunnableC4090c.this;
                    C4087j.this.m13778g(runnableC4090c2.f15202a);
                }
            }
        }

        public RunnableC4090c(C4096k c4096k, C4098l c4098l) {
            this.f15202a = c4096k;
            this.f15203b = c4098l;
        }

        /* renamed from: c */
        private void m13774c(Executor executor) {
            executor.execute(new RunnableC4091a());
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00fa A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:2:0x0000, B:41:0x0008, B:44:0x0034, B:4:0x0059, B:6:0x0063, B:7:0x0068, B:9:0x0078, B:11:0x0080, B:12:0x0097, B:13:0x0099, B:14:0x00f2, B:16:0x00fa, B:18:0x0107, B:19:0x010b, B:22:0x010f, B:23:0x0115, B:24:0x011c, B:25:0x008b, B:26:0x009d, B:28:0x00a9, B:30:0x00b1, B:31:0x00d0, B:32:0x00c0, B:33:0x00d3, B:36:0x00df, B:39:0x00ea, B:47:0x0056), top: B:1:0x0000, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0115 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:2:0x0000, B:41:0x0008, B:44:0x0034, B:4:0x0059, B:6:0x0063, B:7:0x0068, B:9:0x0078, B:11:0x0080, B:12:0x0097, B:13:0x0099, B:14:0x00f2, B:16:0x00fa, B:18:0x0107, B:19:0x010b, B:22:0x010f, B:23:0x0115, B:24:0x011c, B:25:0x008b, B:26:0x009d, B:28:0x00a9, B:30:0x00b1, B:31:0x00d0, B:32:0x00c0, B:33:0x00d3, B:36:0x00df, B:39:0x00ea, B:47:0x0056), top: B:1:0x0000, inners: #0, #1 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            File m13631e;
            C4096k c4096k;
            try {
                if (this.f15202a.m13759F() != null) {
                    try {
                        Class<?> cls = this.f15202a.m13759F().getClass();
                        boolean z = false;
                        Class<?> cls2 = Long.TYPE;
                        if (cls.getDeclaredMethod("onProgress", String.class, cls2, cls2, cls2).getAnnotation(AbstractC4101m.AbstractC4102a.class) != null) {
                            z = true;
                        }
                        this.f15203b.f15260q = z;
                        C4116u m13618r = C4116u.m13618r();
                        String str = C4087j.f15193a;
                        m13618r.m13611y(str, " callback in main-Thread:" + z);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (this.f15202a.m13754K() != 1004) {
                    this.f15202a.m13743Z();
                }
                this.f15202a.m13717w0(DefaultWebClient.DERECT_OPEN_OTHER_PAGE);
                if (this.f15202a.m13758G() == null) {
                    if (this.f15202a.m13747R()) {
                        m13631e = C4116u.m13618r().m13636D(this.f15202a, null);
                    } else {
                        C4116u m13618r2 = C4116u.m13618r();
                        C4096k c4096k2 = this.f15202a;
                        m13631e = m13618r2.m13632d(c4096k2.f15238x, c4096k2);
                    }
                    c4096k = this.f15202a;
                } else if (!this.f15202a.m13758G().isDirectory()) {
                    if (!this.f15202a.m13758G().exists()) {
                        try {
                            this.f15202a.m13758G().createNewFile();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            this.f15202a.m13729n0(null);
                        }
                    }
                    if (this.f15202a.m13758G() != null) {
                        throw new RuntimeException("target file can't be created . ");
                    }
                    this.f15202a.m13712z();
                    m13774c(this.f15202a.m13655s() ? C4107p.m13675b() : C4107p.m13676a());
                    return;
                } else {
                    if (this.f15202a.m13747R()) {
                        C4116u m13618r3 = C4116u.m13618r();
                        C4096k c4096k3 = this.f15202a;
                        m13631e = m13618r3.m13636D(c4096k3, c4096k3.m13758G());
                    } else {
                        C4116u m13618r4 = C4116u.m13618r();
                        C4096k c4096k4 = this.f15202a;
                        m13631e = m13618r4.m13631e(c4096k4.f15238x, c4096k4, c4096k4.m13758G());
                    }
                    c4096k = this.f15202a;
                }
                c4096k.m13729n0(m13631e);
                if (this.f15202a.m13758G() != null) {
                }
            } catch (Throwable th) {
                C4087j.this.m13778g(this.f15202a);
                th.printStackTrace();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$d */
    /* loaded from: classes.dex */
    public final class RunnableC4092d implements Runnable {

        /* renamed from: a */
        private final int f15206a;

        /* renamed from: b */
        private final C4098l f15207b;

        /* renamed from: c */
        private final C4096k f15208c;

        /* renamed from: d */
        private final C4083h f15209d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$d$a */
        /* loaded from: classes.dex */
        public class RunnableC4093a implements Runnable {
            RunnableC4093a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent m13625k = C4116u.m13618r().m13625k(RunnableC4092d.this.f15208c.m13761D(), RunnableC4092d.this.f15208c);
                if (!(RunnableC4092d.this.f15208c.m13761D() instanceof Activity)) {
                    m13625k.addFlags(268435456);
                }
                RunnableC4092d.this.f15208c.m13761D().startActivity(m13625k);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$d$b */
        /* loaded from: classes.dex */
        public class CallableC4094b implements Callable<Boolean> {

            /* renamed from: a */
            final /* synthetic */ AbstractC4081f f15212a;

            /* renamed from: b */
            final /* synthetic */ Integer f15213b;

            /* renamed from: c */
            final /* synthetic */ C4096k f15214c;

            CallableC4094b(AbstractC4081f abstractC4081f, Integer num, C4096k c4096k) {
                this.f15212a = abstractC4081f;
                this.f15213b = num;
                this.f15214c = c4096k;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Boolean call() {
                C4079d c4079d;
                AbstractC4081f abstractC4081f = this.f15212a;
                if (this.f15213b.intValue() <= 512) {
                    c4079d = null;
                } else {
                    int intValue = this.f15213b.intValue();
                    c4079d = new C4079d(intValue, "failed , cause:" + C4098l.f15246c.get(this.f15213b.intValue()));
                }
                return Boolean.valueOf(abstractC4081f.onResult(c4079d, this.f15214c.m13757H(), this.f15214c.m13661l(), RunnableC4092d.this.f15208c));
            }
        }

        RunnableC4092d(int i, C4098l c4098l, C4096k c4096k) {
            this.f15206a = i;
            this.f15207b = c4098l;
            this.f15208c = c4096k;
            this.f15209d = c4096k.f15234S;
        }

        /* renamed from: b */
        private void m13772b() {
            C4087j.m13780e().m13779f().m15898i(new RunnableC4093a());
        }

        /* renamed from: d */
        private boolean m13770d(Integer num) {
            C4096k c4096k = this.f15208c;
            AbstractC4081f m13760E = c4096k.m13760E();
            if (m13760E == null) {
                return false;
            }
            return ((Boolean) C4087j.m13780e().m13779f().m15905b(new CallableC4094b(m13760E, num, c4096k))).booleanValue();
        }

        /* renamed from: c */
        void m13771c() {
            C4096k c4096k = this.f15208c;
            if (c4096k.m13748Q() && !c4096k.f15233R) {
                C4116u m13618r = C4116u.m13618r();
                String str = C4087j.f15193a;
                m13618r.m13611y(str, "destroyTask:" + c4096k.m13661l());
                c4096k.m13767A();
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
            C4083h c4083h;
            C4096k c4096k = this.f15208c;
            try {
                i = this.f15206a;
            } finally {
                try {
                } finally {
                }
            }
            if (i == 1028) {
                C4083h c4083h2 = this.f15209d;
                if (c4083h2 != null) {
                    c4083h2.m13793k();
                }
            } else {
                if (i != 1030) {
                }
                c4096k.m13714y();
                boolean m13770d = m13770d(Integer.valueOf(this.f15206a));
                if (this.f15206a > 512) {
                    c4083h = this.f15209d;
                } else {
                    if (c4096k.m13657q()) {
                        if (m13770d) {
                            c4083h = this.f15209d;
                            if (c4083h != null) {
                                c4083h.m13800d();
                            }
                        } else {
                            C4083h c4083h3 = this.f15209d;
                            if (c4083h3 != null) {
                                c4083h3.m13794j();
                            }
                        }
                    }
                    if (c4096k.m13659o()) {
                        m13772b();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$e */
    /* loaded from: classes.dex */
    public static class C4095e {

        /* renamed from: a */
        private static final C4087j f15216a = new C4087j(null);
    }

    private C4087j() {
        this.f15196d = null;
        this.f15197e = new Object();
        this.f15194b = C4107p.m13674c();
        this.f15195c = C4107p.m13673d();
    }

    /* synthetic */ C4087j(RunnableC4088a runnableC4088a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C4087j m13780e() {
        return C4095e.f15216a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m13778g(C4096k c4096k) {
        if (!TextUtils.isEmpty(c4096k.m13661l())) {
            synchronized (this.f15197e) {
                if (!TextUtils.isEmpty(c4096k.m13661l())) {
                    C4104o.m13679d().m13678e(c4096k.m13661l());
                }
            }
        }
    }

    /* renamed from: c */
    void m13782c(Runnable runnable) {
        this.f15194b.execute(new RunnableC4088a(runnable));
    }

    /* renamed from: d */
    void m13781d(Runnable runnable) {
        this.f15195c.execute(new RunnableC4089b(runnable));
    }

    /* renamed from: f */
    ExecutorC3192c m13779f() {
        if (this.f15196d == null) {
            this.f15196d = C3195d.m15894a();
        }
        return this.f15196d;
    }

    /* renamed from: h */
    public boolean m13777h(C4096k c4096k) {
        if (TextUtils.isEmpty(c4096k.m13661l())) {
            return false;
        }
        synchronized (this.f15197e) {
            if (!C4104o.m13679d().m13680c(c4096k.m13661l())) {
                C4098l c4098l = (C4098l) C4098l.m13698l(c4096k);
                C4104o.m13679d().m13682a(c4096k.m13661l(), c4098l);
                m13782c(new RunnableC4090c(c4096k, c4098l));
                return true;
            }
            String str = f15193a;
            Log.e(str, "task exists:" + c4096k.m13661l());
            return false;
        }
    }
}
