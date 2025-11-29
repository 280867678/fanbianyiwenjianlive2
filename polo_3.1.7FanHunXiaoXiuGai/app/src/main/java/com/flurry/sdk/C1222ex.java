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

/* renamed from: com.flurry.sdk.ex */
/* loaded from: classes.dex */
public final class C1222ex {

    /* renamed from: a */
    public static final Map<EnumC1224a, C1201e> f2779a;

    /* renamed from: com.flurry.sdk.ex$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C12231 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2780a = new int[EnumC1224a.values().length];

        static {
            try {
                f2780a[EnumC1224a.PUBLIC_API.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2780a[EnumC1224a.CORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2780a[EnumC1224a.DATA_PROCESSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2780a[EnumC1224a.PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2780a[EnumC1224a.CONFIG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.flurry.sdk.ex$a */
    /* loaded from: classes.dex */
    public enum EnumC1224a {
        CORE,
        DATA_PROCESSOR,
        PROVIDER,
        PUBLIC_API,
        REPORTS,
        CONFIG,
        MISC
    }

    /* renamed from: com.flurry.sdk.ex$b */
    /* loaded from: classes.dex */
    public static class RejectedExecutionHandlerC1225b implements RejectedExecutionHandler {
        public RejectedExecutionHandlerC1225b() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C1150cy.m19609a(6, "ActorFactory", runnable.toString() + "is rejected");
        }

        public /* synthetic */ RejectedExecutionHandlerC1225b(byte b) {
            this();
        }
    }

    /* renamed from: com.flurry.sdk.ex$c */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC1226c implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f2789a = new AtomicInteger(0);

        /* renamed from: b */
        public final String f2790b = "Flurry #";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable, this.f2790b + this.f2789a.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(10);
            return thread;
        }
    }

    static {
        EnumC1224a[] values;
        Executor executor;
        HashMap hashMap = new HashMap();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        for (EnumC1224a aVar : EnumC1224a.values()) {
            String name = aVar.name();
            int i = C12231.f2780a[aVar.ordinal()];
            if (i == 1) {
                executor = m19479a();
            } else if (i == 2) {
                executor = m19478a(availableProcessors);
            } else if (i == 3) {
                executor = m19479a();
            } else if (i == 4) {
                executor = m19478a(availableProcessors);
            } else if (i != 5) {
                executor = m19479a();
            } else {
                executor = m19479a();
            }
            hashMap.put(aVar, new C1201e(executor, name));
        }
        f2779a = Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public static synchronized C1201e m19477a(EnumC1224a aVar) {
        C1201e eVar;
        synchronized (C1222ex.class) {
            eVar = f2779a.get(aVar);
        }
        return eVar;
    }

    /* renamed from: a */
    public static Executor m19478a(int i) {
        return new ThreadPoolExecutor(0, i, 6L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1226c(), new RejectedExecutionHandlerC1225b((byte) 0));
    }

    /* renamed from: a */
    public static Executor m19479a() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1226c(), new RejectedExecutionHandlerC1225b((byte) 0));
    }
}
