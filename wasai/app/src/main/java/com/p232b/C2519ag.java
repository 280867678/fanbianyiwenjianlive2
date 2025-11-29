package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: LoaderFactory.java */
/* renamed from: com.b.ag */
/* loaded from: classes.dex */
public final class C2519ag {

    /* renamed from: a */
    private static final C2519ag f12424a = new C2519ag();

    /* renamed from: d */
    private static final ThreadFactory f12425d = new ThreadFactory() { // from class: com.b.ag.1

        /* renamed from: a */
        private final AtomicInteger f12429a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "amapD#" + this.f12429a.getAndIncrement());
        }
    };

    /* renamed from: b */
    private final Map<String, AbstractC2686y> f12426b = new HashMap();

    /* renamed from: c */
    private final Map<String, C2521a> f12427c = new HashMap();

    /* renamed from: e */
    private ExecutorService f12428e = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderFactory.java */
    /* renamed from: com.b.ag$a */
    /* loaded from: classes.dex */
    public class C2521a {

        /* renamed from: a */
        volatile boolean f12430a = false;

        /* renamed from: b */
        volatile boolean f12431b = false;

        C2521a() {
        }
    }

    private C2519ag() {
    }

    /* renamed from: b */
    public static C2519ag m12542b() {
        return f12424a;
    }

    /* renamed from: b */
    private static boolean m12541b(C2651dn dnVar) {
        return dnVar != null && !TextUtils.isEmpty(dnVar.m11750b()) && !TextUtils.isEmpty(dnVar.m11754a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C2521a m12543a(C2651dn dnVar) {
        synchronized (this.f12427c) {
            if (!m12541b(dnVar)) {
                return null;
            }
            String a = dnVar.m11754a();
            C2521a aVar = this.f12427c.get(a);
            if (aVar == null) {
                try {
                    C2521a aVar2 = new C2521a();
                    try {
                        this.f12427c.put(a, aVar2);
                    } catch (Throwable unused) {
                    }
                    aVar = aVar2;
                } catch (Throwable unused2) {
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final AbstractC2686y m12544a(Context context, C2651dn dnVar) throws Exception {
        AbstractC2686y yVar;
        if (!m12541b(dnVar) || context == null) {
            return null;
        }
        String a = dnVar.m11754a();
        synchronized (this.f12426b) {
            yVar = this.f12426b.get(a);
            if (yVar == null) {
                try {
                    C2515ae aeVar = new C2515ae(context.getApplicationContext(), dnVar);
                    try {
                        this.f12426b.put(a, aeVar);
                        C2513ac.m12571a(context, dnVar);
                    } catch (Throwable unused) {
                    }
                    yVar = aeVar;
                } catch (Throwable unused2) {
                }
            }
        }
        return yVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final ExecutorService m12545a() {
        try {
            if (this.f12428e == null || this.f12428e.isShutdown()) {
                this.f12428e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), f12425d);
            }
        } catch (Throwable unused) {
        }
        return this.f12428e;
    }
}
