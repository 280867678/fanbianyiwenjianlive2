package com.amap.api.p215b.p216a;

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
/* renamed from: com.amap.api.b.a.az */
/* loaded from: classes.dex */
public class C2258az {

    /* renamed from: a */
    private static final C2258az f11071a = new C2258az();

    /* renamed from: d */
    private static final ThreadFactory f11072d = new ThreadFactory() { // from class: com.amap.api.b.a.az.1

        /* renamed from: a */
        private final AtomicInteger f11076a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "amapD#" + this.f11076a.getAndIncrement());
        }
    };

    /* renamed from: b */
    private final Map<String, AbstractC2247as> f11073b = new HashMap();

    /* renamed from: c */
    private final Map<String, C2260a> f11074c = new HashMap();

    /* renamed from: e */
    private ExecutorService f11075e = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LoaderFactory.java */
    /* renamed from: com.amap.api.b.a.az$a */
    /* loaded from: classes.dex */
    public class C2260a {

        /* renamed from: a */
        volatile boolean f11077a = false;

        /* renamed from: b */
        volatile boolean f11078b = false;

        C2260a() {
        }
    }

    private C2258az() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ExecutorService m13513a() {
        try {
            if (this.f11075e == null || this.f11075e.isShutdown()) {
                this.f11075e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), f11072d);
            }
        } catch (Throwable unused) {
        }
        return this.f11075e;
    }

    /* renamed from: b */
    public static C2258az m13510b() {
        return f11071a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2260a m13511a(C2366r rVar) {
        synchronized (this.f11074c) {
            if (!m13509b(rVar)) {
                return null;
            }
            String a = rVar.m13116a();
            C2260a aVar = this.f11074c.get(a);
            if (aVar == null) {
                try {
                    C2260a aVar2 = new C2260a();
                    try {
                        this.f11074c.put(a, aVar2);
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
    public AbstractC2247as m13512a(Context context, C2366r rVar) throws Exception {
        AbstractC2247as asVar;
        if (!m13509b(rVar) || context == null) {
            return null;
        }
        String a = rVar.m13116a();
        synchronized (this.f11073b) {
            asVar = this.f11073b.get(a);
            if (asVar == null) {
                try {
                    C2254ax axVar = new C2254ax(context.getApplicationContext(), rVar, true);
                    try {
                        this.f11073b.put(a, axVar);
                        C2252av.m13552a(context, rVar);
                        asVar = axVar;
                    } catch (Throwable unused) {
                        asVar = axVar;
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return asVar;
    }

    /* renamed from: b */
    private boolean m13509b(C2366r rVar) {
        return rVar != null && !TextUtils.isEmpty(rVar.m13112b()) && !TextUtils.isEmpty(rVar.m13116a());
    }
}
