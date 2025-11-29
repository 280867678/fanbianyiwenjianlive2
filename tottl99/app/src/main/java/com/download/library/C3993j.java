package com.download.library;

import android.app.Activity;
import android.content.Intent;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.download.library.AbstractC4007m;
import com.just.agentweb.DefaultWebClient;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p063c.p245l.p246a.C3148d;
import p063c.p245l.p246a.ExecutorC3145c;

/* renamed from: com.download.library.j */
/* loaded from: classes.dex */
public class C3993j {

    /* renamed from: a */
    private static final String f15009a = "Download-" + C3993j.class.getSimpleName();

    /* renamed from: b */
    private final Executor f15010b;

    /* renamed from: c */
    private final Executor f15011c;

    /* renamed from: d */
    private volatile ExecutorC3145c f15012d;

    /* renamed from: e */
    private final Object f15013e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.download.library.j$a */
    /* loaded from: classes.dex */
    public class RunnableC3994a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15014a;

        RunnableC3994a(Runnable runnable) {
            this.f15014a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            this.f15014a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.download.library.j$b */
    /* loaded from: classes.dex */
    public class RunnableC3995b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Runnable f15016a;

        RunnableC3995b(Runnable runnable) {
            this.f15016a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            this.f15016a.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$c */
    /* loaded from: classes.dex */
    public class RunnableC3996c implements Runnable {

        /* renamed from: a */
        private final C4002k f15018a;

        /* renamed from: b */
        private final C4004l f15019b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$c$a */
        /* loaded from: classes.dex */
        public class RunnableC3997a implements Runnable {
            RunnableC3997a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    int intValue = RunnableC3996c.this.f15019b.mo14310o().intValue();
                    C3993j m17542e = C3993j.m17542e();
                    RunnableC3996c runnableC3996c = RunnableC3996c.this;
                    m17542e.mo14234d(new RunnableC3998d(intValue, runnableC3996c.f15019b, RunnableC3996c.this.f15018a));
                } catch (Throwable th) {
                    th.printStackTrace();
                    RunnableC3996c.this.f15018a.mo14248B();
                    RunnableC3996c runnableC3996c2 = RunnableC3996c.this;
                    C3993j.this.m17543g(runnableC3996c2.f15018a);
                }
            }
        }

        public RunnableC3996c(C4002k c4002k, C4004l c4004l) {
            this.f15018a = c4002k;
            this.f15019b = c4004l;
        }

        /* renamed from: c */
        private void m17550c(Executor executor) {
            executor.execute(new RunnableC3997a());
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00fa A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:2:0x0000, B:41:0x0008, B:44:0x0034, B:4:0x0059, B:6:0x0063, B:7:0x0068, B:9:0x0078, B:11:0x0080, B:12:0x0097, B:13:0x0099, B:14:0x00f2, B:16:0x00fa, B:18:0x0107, B:19:0x010b, B:22:0x010f, B:23:0x0115, B:24:0x011c, B:25:0x008b, B:26:0x009d, B:28:0x00a9, B:30:0x00b1, B:31:0x00d0, B:32:0x00c0, B:33:0x00d3, B:36:0x00df, B:39:0x00ea, B:47:0x0056), top: B:1:0x0000, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0115 A[Catch: all -> 0x011d, TryCatch #2 {all -> 0x011d, blocks: (B:2:0x0000, B:41:0x0008, B:44:0x0034, B:4:0x0059, B:6:0x0063, B:7:0x0068, B:9:0x0078, B:11:0x0080, B:12:0x0097, B:13:0x0099, B:14:0x00f2, B:16:0x00fa, B:18:0x0107, B:19:0x010b, B:22:0x010f, B:23:0x0115, B:24:0x011c, B:25:0x008b, B:26:0x009d, B:28:0x00a9, B:30:0x00b1, B:31:0x00d0, B:32:0x00c0, B:33:0x00d3, B:36:0x00df, B:39:0x00ea, B:47:0x0056), top: B:1:0x0000, inners: #0, #1 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            File mo14357e;
            C4002k c4002k;
            try {
                if (this.f15018a.mo14254F() != null) {
                    try {
                        Class<?> cls = this.f15018a.mo14254F().getClass();
                        boolean z = false;
                        Class<?> cls2 = Long.TYPE;
                        if (cls.getDeclaredMethod("onProgress", String.class, cls2, cls2, cls2).getAnnotation(AbstractC4007m.AbstractC4008a.class) != null) {
                            z = true;
                        }
                        this.f15019b.f15076q = z;
                        C4022u m17689r = C4022u.m17689r();
                        String str = C3993j.f15009a;
                        m17689r.mo14375y(str, " callback in main-Thread:" + z);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (this.f15018a.mo14259K() != 1004) {
                    this.f15018a.mo14270Z();
                }
                this.f15018a.mo14299w0(DefaultWebClient.DERECT_OPEN_OTHER_PAGE);
                if (this.f15018a.mo14255G() == null) {
                    if (this.f15018a.mo14266R()) {
                        mo14357e = C4022u.m17689r().mo14353D(this.f15018a, null);
                    } else {
                        C4022u m17689r2 = C4022u.m17689r();
                        C4002k c4002k2 = this.f15018a;
                        mo14357e = m17689r2.mo14356d(c4002k2.f15054x, c4002k2);
                    }
                    c4002k = this.f15018a;
                } else if (!this.f15018a.mo14255G().isDirectory()) {
                    if (!this.f15018a.mo14255G().exists()) {
                        try {
                            this.f15018a.mo14255G().createNewFile();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            this.f15018a.mo14287n0(null);
                        }
                    }
                    if (this.f15018a.mo14255G() != null) {
                        throw new RuntimeException("target file can't be created . ");
                    }
                    this.f15018a.mo14304z();
                    m17550c(this.f15018a.mo14337s() ? C4013p.m17651b() : C4013p.m17650a());
                    return;
                } else {
                    if (this.f15018a.mo14266R()) {
                        C4022u m17689r3 = C4022u.m17689r();
                        C4002k c4002k3 = this.f15018a;
                        mo14357e = m17689r3.mo14353D(c4002k3, c4002k3.mo14255G());
                    } else {
                        C4022u m17689r4 = C4022u.m17689r();
                        C4002k c4002k4 = this.f15018a;
                        mo14357e = m17689r4.mo14357e(c4002k4.f15054x, c4002k4, c4002k4.mo14255G());
                    }
                    c4002k = this.f15018a;
                }
                c4002k.mo14287n0(mo14357e);
                if (this.f15018a.mo14255G() != null) {
                }
            } catch (Throwable th) {
                C3993j.this.m17543g(this.f15018a);
                th.printStackTrace();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$d */
    /* loaded from: classes.dex */
    public final class RunnableC3998d implements Runnable {

        /* renamed from: a */
        private final int f15022a;

        /* renamed from: b */
        private final C4004l f15023b;

        /* renamed from: c */
        private final C4002k f15024c;

        /* renamed from: d */
        private final C3989h f15025d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$d$a */
        /* loaded from: classes.dex */
        public class RunnableC3999a implements Runnable {
            RunnableC3999a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent mo14362k = C4022u.m17689r().mo14362k(RunnableC3998d.this.f15024c.mo14252D(), RunnableC3998d.this.f15024c);
                if (!(RunnableC3998d.this.f15024c.mo14252D() instanceof Activity)) {
                    mo14362k.addFlags(268435456);
                }
                RunnableC3998d.this.f15024c.mo14252D().startActivity(mo14362k);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.download.library.j$d$b */
        /* loaded from: classes.dex */
        public class CallableC4000b implements Callable<Boolean> {

            /* renamed from: a */
            final /* synthetic */ AbstractC3987f f15028a;

            /* renamed from: b */
            final /* synthetic */ Integer f15029b;

            /* renamed from: c */
            final /* synthetic */ C4002k f15030c;

            CallableC4000b(AbstractC3987f abstractC3987f, Integer num, C4002k c4002k) {
                this.f15028a = abstractC3987f;
                this.f15029b = num;
                this.f15030c = c4002k;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Boolean call() {
                C3985d c3985d;
                AbstractC3987f abstractC3987f = this.f15028a;
                if (this.f15029b.intValue() <= 512) {
                    c3985d = null;
                } else {
                    int intValue = this.f15029b.intValue();
                    c3985d = new C3985d(intValue, "failed , cause:" + C4004l.f15062c.get(this.f15029b.intValue()));
                }
                return Boolean.valueOf(abstractC3987f.onResult(c3985d, this.f15030c.mo14256H(), this.f15030c.mo14331m(), RunnableC3998d.this.f15024c));
            }
        }

        RunnableC3998d(int i, C4004l c4004l, C4002k c4002k) {
            this.f15022a = i;
            this.f15023b = c4004l;
            this.f15024c = c4002k;
            this.f15025d = c4002k.f15050S;
        }

        /* renamed from: b */
        private void m17552b() {
            C3993j.m17542e().mo14235f().mo10614i(new RunnableC3999a());
        }

        /* renamed from: d */
        private boolean m17553d(Integer num) {
            C4002k c4002k = this.f15024c;
            AbstractC3987f mo14253E = c4002k.mo14253E();
            if (mo14253E == null) {
                return false;
            }
            return ((Boolean) C3993j.m17542e().mo14235f().mo10606b(new CallableC4000b(mo14253E, num, c4002k))).booleanValue();
        }

        /* renamed from: c */
        void mo14241c() {
            C4002k c4002k = this.f15024c;
            if (c4002k.mo14265Q() && !c4002k.f15049R) {
                C4022u m17689r = C4022u.m17689r();
                String str = C3993j.f15009a;
                m17689r.mo14375y(str, "destroyTask:" + c4002k.mo14331m());
                c4002k.mo14246A();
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
            C3989h c3989h;
            C4002k c4002k = this.f15024c;
            try {
                i = this.f15022a;
            } finally {
                try {
                } finally {
                }
            }
            if (i == 1028) {
                C3989h c3989h2 = this.f15025d;
                if (c3989h2 != null) {
                    c3989h2.mo14226k();
                }
            } else {
                if (i != 1030) {
                }
                c4002k.mo14302y();
                boolean m17553d = m17553d(Integer.valueOf(this.f15022a));
                if (this.f15022a > 512) {
                    c3989h = this.f15025d;
                } else {
                    if (c4002k.mo14335q()) {
                        if (m17553d) {
                            c3989h = this.f15025d;
                            if (c3989h != null) {
                                c3989h.mo14223d();
                            }
                        } else {
                            C3989h c3989h3 = this.f15025d;
                            if (c3989h3 != null) {
                                c3989h3.mo14225j();
                            }
                        }
                    }
                    if (c4002k.mo14333o()) {
                        m17552b();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.j$e */
    /* loaded from: classes.dex */
    public static class C4001e {

        /* renamed from: a */
        private static final C3993j f15032a = new C3993j(null);
    }

    private C3993j() {
        this.f15012d = null;
        this.f15013e = new Object();
        this.f15010b = C4013p.m17652c();
        this.f15011c = C4013p.m17653d();
    }

    /* synthetic */ C3993j(RunnableC3994a runnableC3994a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static C3993j m17542e() {
        return C4001e.f15032a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m17543g(C4002k c4002k) {
        if (!TextUtils.isEmpty(c4002k.mo14331m())) {
            synchronized (this.f15013e) {
                if (!TextUtils.isEmpty(c4002k.mo14331m())) {
                    C4010o.m17644d().mo14317e(c4002k.mo14331m());
                }
            }
        }
    }

    /* renamed from: c */
    void mo14233c(Runnable runnable) {
        this.f15010b.execute(new RunnableC3994a(runnable));
    }

    /* renamed from: d */
    void mo14234d(Runnable runnable) {
        this.f15011c.execute(new RunnableC3995b(runnable));
    }

    /* renamed from: f */
    ExecutorC3145c mo14235f() {
        if (this.f15012d == null) {
            this.f15012d = C3148d.m14869a();
        }
        return this.f15012d;
    }

    /* renamed from: h */
    public boolean mo14236h(C4002k c4002k) {
        if (TextUtils.isEmpty(c4002k.mo14331m())) {
            return false;
        }
        synchronized (this.f15013e) {
            if (!C4010o.m17644d().mo14316c(c4002k.mo14331m())) {
                C4004l c4004l = (C4004l) C4004l.m17624l(c4002k);
                C4010o.m17644d().mo14314a(c4002k.mo14331m(), c4004l);
                mo14233c(new RunnableC3996c(c4002k, c4004l));
                return true;
            }
            String str = f15009a;
            Log.e(str, "task exists:" + c4002k.mo14331m());
            return false;
        }
    }
}
