package tencent.p740x3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: tencent.x3.n2 */
/* loaded from: classes.dex */
public final class C6506n2 {

    /* renamed from: a */
    public static final Map<EnumC6508b, C6475k2> f24440a;

    /* renamed from: tencent.x3.n2$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6507a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24441a;

        static {
            EnumC6508b.values();
            int[] iArr = new int[7];
            f24441a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24441a[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24441a[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24441a[1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24441a[5] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: tencent.x3.n2$b */
    /* loaded from: classes.dex */
    public enum EnumC6508b {
        CORE,
        DATA_PROCESSOR,
        PROVIDER,
        PUBLIC_API,
        REPORTS,
        CONFIG,
        MISC
    }

    /* renamed from: tencent.x3.n2$c */
    /* loaded from: classes.dex */
    public static class RejectedExecutionHandlerC6509c implements RejectedExecutionHandler {
        public RejectedExecutionHandlerC6509c(byte b) {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            runnable.toString();
        }
    }

    /* renamed from: tencent.x3.n2$d */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC6510d implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f24450a = new AtomicInteger(0);

        /* renamed from: b */
        public final String f24451b = "Flurry #";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f24451b + this.f24450a.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(10);
            return thread;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor;
        HashMap hashMap = new HashMap();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        EnumC6508b[] values = EnumC6508b.values();
        for (int i = 0; i < 7; i++) {
            EnumC6508b bVar = values[i];
            String name = bVar.name();
            int i2 = C6507a.f24441a[bVar.ordinal()];
            if (i2 == 1 || i2 == 2) {
                threadPoolExecutor = new ThreadPoolExecutor(0, availableProcessors, 6L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC6510d(), new RejectedExecutionHandlerC6509c((byte) 0));
            } else {
                threadPoolExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC6510d(), new RejectedExecutionHandlerC6509c((byte) 0));
            }
            hashMap.put(bVar, new C6475k2(threadPoolExecutor, name));
        }
        f24440a = Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public static synchronized C6475k2 m1565a(EnumC6508b bVar) {
        C6475k2 k2Var;
        synchronized (C6506n2.class) {
            k2Var = f24440a.get(bVar);
        }
        return k2Var;
    }
}
