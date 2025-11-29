package com.amap.api.p213a.p214a;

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

/* renamed from: com.amap.api.a.a.hv */
/* loaded from: classes.dex */
public class LoaderFactory {

    /* renamed from: a */
    private static final LoaderFactory f10115a = new LoaderFactory();

    /* renamed from: d */
    private static final ThreadFactory f10116d = new ThreadFactory() { // from class: com.amap.api.a.a.hv.1

        /* renamed from: a */
        private final AtomicInteger f10120a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "amapD#" + this.f10120a.getAndIncrement());
        }
    };

    /* renamed from: b */
    private final Map<String, BaseLoader> f10117b = new HashMap();

    /* renamed from: c */
    private final Map<String, C2126a> f10118c = new HashMap();

    /* renamed from: e */
    private ExecutorService f10119e = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderFactory.java */
    /* renamed from: com.amap.api.a.a.hv$a */
    /* loaded from: classes.dex */
    public class C2126a {

        /* renamed from: a */
        volatile boolean f10121a = false;

        /* renamed from: b */
        volatile boolean f10122b = false;

        C2126a() {
        }
    }

    private LoaderFactory() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ExecutorService m14636a() {
        try {
            if (this.f10119e == null || this.f10119e.isShutdown()) {
                this.f10119e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), f10116d);
            }
        } catch (Throwable unused) {
        }
        return this.f10119e;
    }

    /* renamed from: b */
    public static LoaderFactory m14633b() {
        return f10115a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2126a m14634a(SDKInfo glVar) {
        synchronized (this.f10118c) {
            if (!m14632b(glVar)) {
                return null;
            }
            String a = glVar.m14913a();
            C2126a aVar = this.f10118c.get(a);
            if (aVar == null) {
                try {
                    C2126a aVar2 = new C2126a();
                    try {
                        this.f10118c.put(a, aVar2);
                        aVar = aVar2;
                    } catch (Throwable unused) {
                        aVar = aVar2;
                    }
                } catch (Throwable unused2) {
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BaseLoader m14635a(Context context, SDKInfo glVar) throws Exception {
        BaseLoader hoVar;
        if (!m14632b(glVar) || context == null) {
            return null;
        }
        String a = glVar.m14913a();
        synchronized (this.f10117b) {
            hoVar = this.f10117b.get(a);
            if (hoVar == null) {
                try {
                    DynamicLoader htVar = new DynamicLoader(context.getApplicationContext(), glVar, true);
                    try {
                        this.f10117b.put(a, htVar);
                        DynamicExceptionHandler.m14675a(context, glVar);
                        hoVar = htVar;
                    } catch (Throwable unused) {
                        hoVar = htVar;
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return hoVar;
    }

    /* renamed from: b */
    private boolean m14632b(SDKInfo glVar) {
        return glVar != null && !TextUtils.isEmpty(glVar.m14909b()) && !TextUtils.isEmpty(glVar.m14913a());
    }
}
