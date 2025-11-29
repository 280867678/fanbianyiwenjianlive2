package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.exoplayer2.util.wb */
/* loaded from: classes6.dex */
public final class C1996wb {
    public static final Map<OooO0O0, C1851sb> OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.wb$OooO00o */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[OooO0O0.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0O0.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[OooO0O0.PUBLIC_API.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[OooO0O0.DATA_PROCESSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[OooO0O0.CONFIG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.wb$OooO0O0 */
    /* loaded from: classes6.dex */
    public enum OooO0O0 {
        CORE,
        DATA_PROCESSOR,
        PROVIDER,
        PUBLIC_API,
        REPORTS,
        CONFIG,
        MISC
    }

    /* renamed from: com.google.android.exoplayer2.util.wb$OooO0OO */
    /* loaded from: classes6.dex */
    public static class OooO0OO implements RejectedExecutionHandler {
        public OooO0OO() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C1779qa.OooO0OO(6, "ActorFactory", runnable.toString() + "is rejected");
        }

        public /* synthetic */ OooO0OO(byte b) {
            this();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.wb$OooO0o */
    /* loaded from: classes6.dex */
    public static class OooO0o implements ThreadFactory {
        public final AtomicInteger OooO00o = new AtomicInteger(0);
        public final String OooO0O0 = "Flurry #";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable, this.OooO0O0 + this.OooO00o.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(10);
            return thread;
        }
    }

    static {
        String str;
        ThreadPoolExecutor threadPoolExecutor;
        HashMap hashMap = new HashMap();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        OooO0O0[] values = OooO0O0.values();
        int length = values.length;
        byte b = 0;
        int i = 0;
        while (i < length) {
            OooO0O0 oooO0O0 = values[i];
            String name = oooO0O0.name();
            int i2 = OooO00o.OooO00o[oooO0O0.ordinal()];
            if (i2 == 1 || i2 == 2) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
                OooO0o oooO0o = new OooO0o();
                OooO0OO oooO0OO = new OooO0OO(b);
                str = name;
                threadPoolExecutor = new ThreadPoolExecutor(0, availableProcessors, 6L, timeUnit, linkedBlockingQueue, oooO0o, oooO0OO);
            } else {
                threadPoolExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new OooO0o(), new OooO0OO(b));
                str = name;
            }
            hashMap.put(oooO0O0, new C1851sb(threadPoolExecutor, str));
            i++;
            b = 0;
        }
        OooO00o = Collections.unmodifiableMap(hashMap);
    }

    public static synchronized C1851sb OooO00o(OooO0O0 oooO0O0) {
        C1851sb sbVar;
        synchronized (C1996wb.class) {
            sbVar = OooO00o.get(oooO0O0);
        }
        return sbVar;
    }
}
