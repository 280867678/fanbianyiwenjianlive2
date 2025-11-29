package com.amap.api.p213a.p214a;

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

/* renamed from: com.amap.api.a.a.gz */
/* loaded from: classes.dex */
public class SDKLogHandler extends BasicLogHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static ExecutorService f10002e;

    /* renamed from: g */
    private static WeakReference<Context> f10004g;

    /* renamed from: d */
    private Context f10006d;

    /* renamed from: f */
    private static Set<Integer> f10003f = Collections.synchronizedSet(new HashSet());

    /* renamed from: h */
    private static final ThreadFactory f10005h = new ThreadFactory() { // from class: com.amap.api.a.a.gz.2

        /* renamed from: a */
        private final AtomicInteger f10011a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f10011a.getAndIncrement());
        }
    };

    /* renamed from: a */
    public static void m14819a(Context context) {
        if (context != null) {
            try {
                f10004g = new WeakReference<>(context.getApplicationContext());
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static synchronized SDKLogHandler m14818a(Context context, SDKInfo glVar) throws AMapCoreException {
        synchronized (SDKLogHandler.class) {
            try {
                if (glVar == null) {
                    throw new AMapCoreException("sdk info is null");
                } else if (glVar.m14913a() == null || "".equals(glVar.m14913a())) {
                    throw new AMapCoreException("sdk name is invalid");
                } else {
                    new SoCrashLogProcessor().m14769a(context);
                    if (!f10003f.add(Integer.valueOf(glVar.hashCode()))) {
                        return (SDKLogHandler) BasicLogHandler.f9986a;
                    }
                    if (BasicLogHandler.f9986a == null) {
                        BasicLogHandler.f9986a = new SDKLogHandler(context, glVar);
                    } else {
                        BasicLogHandler.f9986a.f9988c = false;
                    }
                    BasicLogHandler.f9986a.mo14817a(context, glVar, BasicLogHandler.f9986a.f9988c);
                    return (SDKLogHandler) BasicLogHandler.f9986a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m14811b() {
        synchronized (SDKLogHandler.class) {
            if (f10002e != null) {
                f10002e.shutdown();
            }
            C2141iq.m14488a();
            if (!(BasicLogHandler.f9986a == null || Thread.getDefaultUncaughtExceptionHandler() != BasicLogHandler.f9986a || BasicLogHandler.f9986a.f9987b == null)) {
                Thread.setDefaultUncaughtExceptionHandler(BasicLogHandler.f9986a.f9987b);
            }
            BasicLogHandler.f9986a = null;
        }
    }

    @Override // com.amap.api.p213a.p214a.BasicLogHandler
    /* renamed from: a */
    protected void mo14815a(SDKInfo glVar, String str, String str2) {
        ErrorLogManager.m14773b(glVar, this.f10006d, str2, str);
    }

    @Override // com.amap.api.p213a.p214a.BasicLogHandler
    /* renamed from: a */
    protected void mo14812a(Throwable th, int i, String str, String str2) {
        ErrorLogManager.m14781a(this.f10006d, th, i, str, str2);
    }

    @Override // com.amap.api.p213a.p214a.BasicLogHandler
    /* renamed from: a */
    protected void mo14820a() {
        Log.m14826b(this.f10006d);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            mo14812a(th, 0, null, null);
            if (this.f9987b != null) {
                try {
                    Thread.setDefaultUncaughtExceptionHandler(this.f9987b);
                } catch (Throwable unused) {
                }
                this.f9987b.uncaughtException(thread, th);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.BasicLogHandler
    /* renamed from: a */
    protected void mo14817a(final Context context, final SDKInfo glVar, final boolean z) {
        try {
            ExecutorService d = m14806d();
            if (d != null && !d.isShutdown()) {
                d.submit(new Runnable() { // from class: com.amap.api.a.a.gz.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (Looper.getMainLooper()) {
                                new SDKDBOperation(context, true).m14721a(glVar);
                            }
                            if (z) {
                                ErrorLogManager.m14786a(SDKLogHandler.this.f10006d);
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

    /* renamed from: b */
    public void m14809b(Throwable th, String str, String str2) {
        if (th != null) {
            try {
                mo14812a(th, 1, str, str2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    private SDKLogHandler(Context context, SDKInfo glVar) {
        this.f10006d = context;
        m14804f();
    }

    /* renamed from: f */
    private void m14804f() {
        try {
            this.f9987b = Thread.getDefaultUncaughtExceptionHandler();
            if (this.f9987b == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f9988c = true;
                return;
            }
            String obj = this.f9987b.toString();
            if (obj.startsWith("com.amap.apis.utils.core.dynamiccore") || (obj.indexOf("com.amap.api") == -1 && obj.indexOf("com.loc") == -1)) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f9988c = true;
                return;
            }
            this.f9988c = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m14808c() {
        WeakReference<Context> weakReference = f10004g;
        if (weakReference != null && weakReference.get() != null) {
            Log.m14826b(f10004g.get());
        } else if (BasicLogHandler.f9986a != null) {
            BasicLogHandler.f9986a.mo14820a();
        }
    }

    /* renamed from: c */
    public static void m14807c(Throwable th, String str, String str2) {
        try {
            if (BasicLogHandler.f9986a != null) {
                BasicLogHandler.f9986a.mo14812a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m14814a(SDKInfo glVar, String str, String str2, String str3, String str4) {
        try {
            if (BasicLogHandler.f9986a != null) {
                BasicLogHandler.f9986a.mo14815a(glVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",code:" + str4, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m14810b(SDKInfo glVar, String str, String str2) {
        try {
            if (BasicLogHandler.f9986a != null) {
                BasicLogHandler.f9986a.mo14815a(glVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m14816a(SDKInfo glVar, String str, AMapCoreException fyVar) {
        if (fyVar != null) {
            m14814a(glVar, str, fyVar.m15064c(), fyVar.m15063d(), fyVar.m15065b());
        }
    }

    /* renamed from: d */
    public static synchronized ExecutorService m14806d() {
        ExecutorService executorService;
        synchronized (SDKLogHandler.class) {
            if (f10002e == null || f10002e.isShutdown()) {
                f10002e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), f10005h);
            }
            executorService = f10002e;
        }
        return executorService;
    }

    /* renamed from: e */
    public static synchronized SDKLogHandler m14805e() {
        SDKLogHandler gzVar;
        synchronized (SDKLogHandler.class) {
            gzVar = (SDKLogHandler) BasicLogHandler.f9986a;
        }
        return gzVar;
    }
}
