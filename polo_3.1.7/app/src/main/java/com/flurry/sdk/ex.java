package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ex {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<a, e> f1977a;

    /* renamed from: com.flurry.sdk.ex$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1978a = new int[a.values().length];

        static {
            try {
                f1978a[a.PUBLIC_API.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1978a[a.CORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1978a[a.DATA_PROCESSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1978a[a.PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1978a[a.CONFIG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum a {
        CORE,
        DATA_PROCESSOR,
        PROVIDER,
        PUBLIC_API,
        REPORTS,
        CONFIG,
        MISC
    }

    /* loaded from: classes.dex */
    public static class b implements RejectedExecutionHandler {
        public b() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            cy.a(6, "ActorFactory", runnable.toString() + "is rejected");
        }

        public /* synthetic */ b(byte b2) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static class c implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicInteger f1987a = new AtomicInteger(0);

        /* renamed from: b  reason: collision with root package name */
        public final String f1988b = "Flurry #";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable, this.f1988b + this.f1987a.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(10);
            return thread;
        }
    }

    static {
        a[] values;
        Executor executor;
        HashMap hashMap = new HashMap();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        for (a aVar : a.values()) {
            String name = aVar.name();
            int i2 = AnonymousClass1.f1978a[aVar.ordinal()];
            if (i2 == 1) {
                executor = a();
            } else if (i2 == 2) {
                executor = a(availableProcessors);
            } else if (i2 == 3) {
                executor = a();
            } else if (i2 == 4) {
                executor = a(availableProcessors);
            } else if (i2 != 5) {
                executor = a();
            } else {
                executor = a();
            }
            hashMap.put(aVar, new e(executor, name));
        }
        f1977a = Collections.unmodifiableMap(hashMap);
    }

    public static synchronized e a(a aVar) {
        e eVar;
        synchronized (ex.class) {
            eVar = f1977a.get(aVar);
        }
        return eVar;
    }

    public static Executor a(int i2) {
        return new ThreadPoolExecutor(0, i2, 6L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c(), new b((byte) 0));
    }

    public static Executor a() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c(), new b((byte) 0));
    }
}
