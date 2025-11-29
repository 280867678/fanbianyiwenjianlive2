package com.p232b;

import android.content.Context;
import android.os.Looper;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SDKLogHandler.java */
/* renamed from: com.b.k */
/* loaded from: classes.dex */
public final class C2664k extends C2660h implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static ExecutorService f13285e;

    /* renamed from: g */
    private static WeakReference<Context> f13287g;

    /* renamed from: d */
    private Context f13289d;

    /* renamed from: f */
    private static Set<Integer> f13286f = Collections.synchronizedSet(new HashSet());

    /* renamed from: h */
    private static final ThreadFactory f13288h = new ThreadFactory() { // from class: com.b.k.2

        /* renamed from: a */
        private final AtomicInteger f13294a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f13294a.getAndIncrement());
        }
    };

    private C2664k(Context context) {
        this.f13289d = context;
        try {
            this.f13270b = Thread.getDefaultUncaughtExceptionHandler();
            if (this.f13270b == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f13271c = true;
                return;
            }
            String obj = this.f13270b.toString();
            if (obj.startsWith("com.amap.apis.utils.core.dynamiccore") || (obj.indexOf("com.amap.api") == -1 && obj.indexOf("com.loc") == -1)) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f13271c = true;
                return;
            }
            this.f13271c = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized C2664k m11681a(Context context, C2651dn dnVar) throws C2626dc {
        synchronized (C2664k.class) {
            try {
                if (dnVar == null) {
                    throw new C2626dc("sdk info is null");
                } else if (dnVar.m11754a() == null || "".equals(dnVar.m11754a())) {
                    throw new C2626dc("sdk name is invalid");
                } else {
                    new C2669m().m11655a(context);
                    if (!f13286f.add(Integer.valueOf(dnVar.hashCode()))) {
                        return (C2664k) C2660h.f13269a;
                    }
                    if (C2660h.f13269a == null) {
                        C2660h.f13269a = new C2664k(context);
                    } else {
                        C2660h.f13269a.f13271c = false;
                    }
                    C2660h.f13269a.mo11680a(context, dnVar, C2660h.f13269a.f13271c);
                    return (C2664k) C2660h.f13269a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static void m11679a(C2651dn dnVar, String str, C2626dc dcVar) {
        if (dcVar != null) {
            m11677a(dnVar, str, dcVar.m11864c(), dcVar.m11863d(), dcVar.m11865b());
        }
    }

    /* renamed from: a */
    public static void m11677a(C2651dn dnVar, String str, String str2, String str3, String str4) {
        try {
            if (C2660h.f13269a != null) {
                C2660h.f13269a.mo11678a(dnVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",code:" + str4, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static synchronized void m11674b() {
        synchronized (C2664k.class) {
            if (f13285e != null) {
                f13285e.shutdown();
            }
            C2526aj.m12526a();
            if (!(C2660h.f13269a == null || Thread.getDefaultUncaughtExceptionHandler() != C2660h.f13269a || C2660h.f13269a.f13270b == null)) {
                Thread.setDefaultUncaughtExceptionHandler(C2660h.f13269a.f13270b);
            }
            C2660h.f13269a = null;
        }
    }

    /* renamed from: b */
    public static void m11673b(C2651dn dnVar, String str, String str2) {
        try {
            if (C2660h.f13269a != null) {
                C2660h.f13269a.mo11678a(dnVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m11672b(Throwable th, String str, String str2) {
        try {
            if (C2660h.f13269a != null) {
                C2660h.f13269a.mo11675a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public static void m11671c() {
        WeakReference<Context> weakReference = f13287g;
        if (weakReference != null && weakReference.get() != null) {
            C2661i.m11688b(f13287g.get());
        } else if (C2660h.f13269a != null) {
            C2660h.f13269a.mo11682a();
        }
    }

    /* renamed from: d */
    public static synchronized ExecutorService m11670d() {
        ExecutorService executorService;
        synchronized (C2664k.class) {
            if (f13285e == null || f13285e.isShutdown()) {
                f13285e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), f13288h);
            }
            executorService = f13285e;
        }
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p232b.C2660h
    /* renamed from: a */
    public final void mo11682a() {
        C2661i.m11688b(this.f13289d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p232b.C2660h
    /* renamed from: a */
    public final void mo11680a(final Context context, final C2651dn dnVar, final boolean z) {
        try {
            ExecutorService d = m11670d();
            if (d != null && !d.isShutdown()) {
                d.submit(new Runnable() { // from class: com.b.k.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            synchronized (Looper.getMainLooper()) {
                                new C2680u(context, true).m11611a(dnVar);
                            }
                            if (z) {
                                C2667l.m11668a(C2664k.this.f13289d);
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p232b.C2660h
    /* renamed from: a */
    public final void mo11678a(C2651dn dnVar, String str, String str2) {
        C2667l.m11658b(dnVar, this.f13289d, str2, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.p232b.C2660h
    /* renamed from: a */
    public final void mo11675a(Throwable th, int i, String str, String str2) {
        C2667l.m11664a(this.f13289d, th, i, str, str2);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            mo11675a(th, 0, null, null);
            if (this.f13270b != null) {
                try {
                    Thread.setDefaultUncaughtExceptionHandler(this.f13270b);
                } catch (Throwable unused) {
                }
                this.f13270b.uncaughtException(thread, th);
            }
        }
    }
}
