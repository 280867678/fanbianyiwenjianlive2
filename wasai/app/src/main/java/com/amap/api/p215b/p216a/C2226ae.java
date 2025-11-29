package com.amap.api.p215b.p216a;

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
/* renamed from: com.amap.api.b.a.ae */
/* loaded from: classes.dex */
public class C2226ae extends C2222ab implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static ExecutorService f10970e;

    /* renamed from: g */
    private static WeakReference<Context> f10972g;

    /* renamed from: d */
    private Context f10974d;

    /* renamed from: f */
    private static Set<Integer> f10971f = Collections.synchronizedSet(new HashSet());

    /* renamed from: h */
    private static final ThreadFactory f10973h = new ThreadFactory() { // from class: com.amap.api.b.a.ae.2

        /* renamed from: a */
        private final AtomicInteger f10979a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pama#" + this.f10979a.getAndIncrement());
        }
    };

    /* renamed from: a */
    public static synchronized C2226ae m13675a(Context context, C2366r rVar) throws C2343i {
        synchronized (C2226ae.class) {
            try {
                if (rVar == null) {
                    throw new C2343i("sdk info is null");
                } else if (rVar.m13116a() == null || "".equals(rVar.m13116a())) {
                    throw new C2343i("sdk name is invalid");
                } else {
                    new C2231ag().m13643a(context);
                    if (!f10971f.add(Integer.valueOf(rVar.hashCode()))) {
                        return (C2226ae) C2222ab.f10954a;
                    }
                    if (C2222ab.f10954a == null) {
                        C2222ab.f10954a = new C2226ae(context, rVar);
                    } else {
                        C2222ab.f10954a.f10956c = false;
                    }
                    C2222ab.f10954a.mo13674a(context, rVar, C2222ab.f10954a.f10956c);
                    return (C2226ae) C2222ab.f10954a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p215b.p216a.C2222ab
    /* renamed from: a */
    public void mo13671a(C2366r rVar, String str, String str2) {
        C2229af.m13647b(rVar, this.f10974d, str2, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p215b.p216a.C2222ab
    /* renamed from: a */
    public void mo13669a(Throwable th, int i, String str, String str2) {
        C2229af.m13655a(this.f10974d, th, i, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p215b.p216a.C2222ab
    /* renamed from: a */
    public void mo13676a() {
        C2223ac.m13682b(this.f10974d);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (th != null) {
            mo13669a(th, 0, null, null);
            if (this.f10955b != null) {
                try {
                    Thread.setDefaultUncaughtExceptionHandler(this.f10955b);
                } catch (Throwable unused) {
                }
                this.f10955b.uncaughtException(thread, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p215b.p216a.C2222ab
    /* renamed from: a */
    public void mo13674a(final Context context, final C2366r rVar, final boolean z) {
        try {
            ExecutorService c = m13665c();
            if (c != null && !c.isShutdown()) {
                c.submit(new Runnable() { // from class: com.amap.api.b.a.ae.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (Looper.getMainLooper()) {
                                new C2241ao(context, true).m13598a(rVar);
                            }
                            if (z) {
                                C2229af.m13660a(C2226ae.this.f10974d);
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
    public void m13666b(Throwable th, String str, String str2) {
        if (th != null) {
            try {
                mo13669a(th, 1, str, str2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    private C2226ae(Context context, C2366r rVar) {
        this.f10974d = context;
        m13662e();
    }

    /* renamed from: e */
    private void m13662e() {
        try {
            this.f10955b = Thread.getDefaultUncaughtExceptionHandler();
            if (this.f10955b == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f10956c = true;
                return;
            }
            String obj = this.f10955b.toString();
            if (obj.startsWith("com.amap.apis.utils.core.dynamiccore") || (obj.indexOf("com.amap.api") == -1 && obj.indexOf("com.loc") == -1)) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.f10956c = true;
                return;
            }
            this.f10956c = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m13668b() {
        WeakReference<Context> weakReference = f10972g;
        if (weakReference != null && weakReference.get() != null) {
            C2223ac.m13682b(f10972g.get());
        } else if (C2222ab.f10954a != null) {
            C2222ab.f10954a.mo13676a();
        }
    }

    /* renamed from: c */
    public static void m13664c(Throwable th, String str, String str2) {
        try {
            if (C2222ab.f10954a != null) {
                C2222ab.f10954a.mo13669a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m13670a(C2366r rVar, String str, String str2, String str3, String str4) {
        try {
            if (C2222ab.f10954a != null) {
                C2222ab.f10954a.mo13671a(rVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",code:" + str4, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m13667b(C2366r rVar, String str, String str2) {
        try {
            if (C2222ab.f10954a != null) {
                C2222ab.f10954a.mo13671a(rVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m13672a(C2366r rVar, String str, C2343i iVar) {
        if (iVar != null) {
            m13670a(rVar, str, iVar.m13238c(), iVar.m13237d(), iVar.m13239b());
        }
    }

    /* renamed from: c */
    public static synchronized ExecutorService m13665c() {
        ExecutorService executorService;
        synchronized (C2226ae.class) {
            if (f10970e == null || f10970e.isShutdown()) {
                f10970e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256), f10973h);
            }
            executorService = f10970e;
        }
        return executorService;
    }

    /* renamed from: d */
    public static synchronized C2226ae m13663d() {
        C2226ae aeVar;
        synchronized (C2226ae.class) {
            aeVar = (C2226ae) C2222ab.f10954a;
        }
        return aeVar;
    }
}
