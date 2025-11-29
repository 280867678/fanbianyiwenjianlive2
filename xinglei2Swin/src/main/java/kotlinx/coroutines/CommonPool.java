package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\b¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\u001c\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\n\u0010\u0013\u001a\u00060\u001ej\u0002`\u001fH\u0016J\b\u0010 \u001a\u00020\u0006H\u0002J!\u0010!\u001a\u00020\u00102\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010\u0005\u001a\u00020\u0019H\u0000¢\u0006\u0002\b$J\r\u0010%\u001a\u00020\u0017H\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)H\u0000¢\u0006\u0002\b*J\b\u0010+\u001a\u00020\u0004H\u0016J\r\u0010\u000f\u001a\u00020\u0017H\u0000¢\u0006\u0002\b,R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8BX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lkotlinx/coroutines/CommonPool;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "()V", "DEFAULT_PARALLELISM_PROPERTY_NAME", "", "executor", "Ljava/util/concurrent/Executor;", "getExecutor", "()Ljava/util/concurrent/Executor;", "parallelism", "", "getParallelism", "()I", "pool", "requestedParallelism", "usePrivatePool", "", "Try", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "close", "", "createPlainPool", "Ljava/util/concurrent/ExecutorService;", "createPool", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "getOrCreatePoolSync", "isGoodCommonPool", "fjpClass", "Ljava/lang/Class;", "isGoodCommonPool$kotlinx_coroutines_core", "restore", "restore$kotlinx_coroutines_core", "shutdown", "timeout", "", "shutdown$kotlinx_coroutines_core", "toString", "usePrivatePool$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class CommonPool extends ExecutorCoroutineDispatcher {
    @NotNull
    public static final String DEFAULT_PARALLELISM_PROPERTY_NAME = "kotlinx.coroutines.default.parallelism";
    public static final CommonPool INSTANCE = new CommonPool();
    private static volatile Executor pool;
    private static final int requestedParallelism;
    private static boolean usePrivatePool;

    private final java.util.concurrent.ExecutorService createPool() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: kotlinx.coroutines.CommonPool.createPool():java.util.concurrent.ExecutorService
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = java.lang.System.getSecurityManager();
        if (r0 == 0) goto L_0x000b;
        r0 = r6.createPlainPool();
        return r0;
        r0 = 0;
        r1 = "java.util.concurrent.ForkJoinPool";
        r1 = java.lang.Class.forName(r1);
        goto L_0x0014;
    L_0x0013:
        r1 = r0;
        if (r1 == 0) goto L_0x0078;
        r2 = usePrivatePool;
        r3 = 0;
        if (r2 != 0) goto L_0x0049;
        r2 = requestedParallelism;
        if (r2 >= 0) goto L_0x0049;
        r2 = "commonPool";
        r4 = new java.lang.Class[r3];
        r2 = r1.getMethod(r2, r4);
        if (r2 == 0) goto L_0x0030;
        r4 = new java.lang.Object[r3];
        r2 = r2.invoke(r0, r4);
        goto L_0x0031;
        r2 = r0;
        r4 = r2 instanceof java.util.concurrent.ExecutorService;
        if (r4 != 0) goto L_0x0036;
        r2 = r0;
        r2 = (java.util.concurrent.ExecutorService) r2;
        goto L_0x003a;
    L_0x0039:
        r2 = r0;
        if (r2 == 0) goto L_0x0049;
        r4 = INSTANCE;
        r4 = r4.isGoodCommonPool$kotlinx_coroutines_core(r1, r2);
        if (r4 == 0) goto L_0x0045;
        goto L_0x0046;
        r2 = r0;
        if (r2 == 0) goto L_0x0049;
        return r2;
        r2 = 1;
        r4 = new java.lang.Class[r2];
        r5 = java.lang.Integer.TYPE;
        r4[r3] = r5;
        r1 = r1.getConstructor(r4);
        r2 = new java.lang.Object[r2];
        r4 = INSTANCE;
        r4 = r4.getParallelism();
        r4 = java.lang.Integer.valueOf(r4);
        r2[r3] = r4;
        r1 = r1.newInstance(r2);
        r2 = r1 instanceof java.util.concurrent.ExecutorService;
        if (r2 != 0) goto L_0x006b;
        r1 = r0;
        r1 = (java.util.concurrent.ExecutorService) r1;
        r0 = r1;
        goto L_0x0070;
        if (r0 == 0) goto L_0x0073;
        return r0;
        r0 = r6.createPlainPool();
        return r0;
        r0 = r6.createPlainPool();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CommonPool.createPool():java.util.concurrent.ExecutorService");
    }

    public void dispatch(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r1, @org.jetbrains.annotations.NotNull java.lang.Runnable r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: kotlinx.coroutines.CommonPool.dispatch(kotlin.coroutines.CoroutineContext, java.lang.Runnable):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r2 = pool;
        if (r2 == 0) goto L_0x0005;
        goto L_0x0009;
        r2 = r1.getOrCreatePoolSync();
        r0 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r0 == 0) goto L_0x0016;
        r0 = r0.wrapTask(r3);
        if (r0 == 0) goto L_0x0016;
        goto L_0x0017;
        r0 = r3;
        r2.execute(r0);
        goto L_0x002a;
        r2 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r2 == 0) goto L_0x0025;
        r2.unTrackTask();
        r2 = kotlinx.coroutines.DefaultExecutor.INSTANCE;
        r2.enqueue(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CommonPool.dispatch(kotlin.coroutines.CoroutineContext, java.lang.Runnable):void");
    }

    @NotNull
    public String toString() {
        return "CommonPool";
    }

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new kotlinx.coroutines.CommonPool;
        r0.<init>();
        INSTANCE = r0;
        r0 = "kotlinx.coroutines.default.parallelism";	 Catch:{ all -> 0x000e }
        r0 = java.lang.System.getProperty(r0);	 Catch:{ all -> 0x000e }
        goto L_0x000f;
    L_0x000e:
        r0 = 0;
    L_0x000f:
        if (r0 == 0) goto L_0x003e;
    L_0x0011:
        r1 = kotlin.text.StringsKt.toIntOrNull(r0);
        if (r1 == 0) goto L_0x0023;
    L_0x0017:
        r2 = r1.intValue();
        r3 = 1;
        if (r2 < r3) goto L_0x0023;
    L_0x001e:
        r0 = r1.intValue();
        goto L_0x003f;
    L_0x0023:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Expected positive number in kotlinx.coroutines.default.parallelism, but has ";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r1 = new java.lang.IllegalStateException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
    L_0x003e:
        r0 = -1;
    L_0x003f:
        requestedParallelism = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CommonPool.<clinit>():void");
    }

    private CommonPool() {
    }

    @NotNull
    public Executor getExecutor() {
        Executor executor = pool;
        return executor != null ? executor : getOrCreatePoolSync();
    }

    private final int getParallelism() {
        Integer valueOf = Integer.valueOf(requestedParallelism);
        if ((valueOf.intValue() > 0 ? 1 : null) == null) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors() - 1, 1);
    }

    private final <T> T Try(kotlin.jvm.functions.Function0<? extends T> r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r1.invoke();	 Catch:{ all -> 0x0005 }
        goto L_0x0006;
    L_0x0005:
        r1 = 0;
    L_0x0006:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CommonPool.Try(kotlin.jvm.functions.Function0):T");
    }

    public final boolean isGoodCommonPool$kotlinx_coroutines_core(@org.jetbrains.annotations.NotNull java.lang.Class<?> r5, @org.jetbrains.annotations.NotNull java.util.concurrent.ExecutorService r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = kotlinx.coroutines.CommonPool$isGoodCommonPool$1.INSTANCE;
        r6.submit(r0);
        r0 = 0;
        r1 = 0;
        r2 = "getPoolSize";	 Catch:{ all -> 0x001d }
        r3 = new java.lang.Class[r1];	 Catch:{ all -> 0x001d }
        r5 = r5.getMethod(r2, r3);	 Catch:{ all -> 0x001d }
        r2 = new java.lang.Object[r1];	 Catch:{ all -> 0x001d }
        r5 = r5.invoke(r6, r2);	 Catch:{ all -> 0x001d }
        r6 = r5 instanceof java.lang.Integer;	 Catch:{ all -> 0x001d }
        if (r6 != 0) goto L_0x001a;	 Catch:{ all -> 0x001d }
    L_0x0019:
        r5 = r0;	 Catch:{ all -> 0x001d }
    L_0x001a:
        r5 = (java.lang.Integer) r5;	 Catch:{ all -> 0x001d }
        goto L_0x001e;
    L_0x001d:
        r5 = r0;
    L_0x001e:
        if (r5 == 0) goto L_0x002a;
    L_0x0020:
        r5 = r5.intValue();
        r6 = 1;
        if (r5 < r6) goto L_0x0028;
    L_0x0027:
        goto L_0x0029;
    L_0x0028:
        r6 = 0;
    L_0x0029:
        return r6;
    L_0x002a:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CommonPool.isGoodCommonPool$kotlinx_coroutines_core(java.lang.Class, java.util.concurrent.ExecutorService):boolean");
    }

    private final ExecutorService createPlainPool() {
        return Executors.newFixedThreadPool(getParallelism(), new CommonPool$createPlainPool$1(new AtomicInteger()));
    }

    private final synchronized Executor getOrCreatePoolSync() {
        Executor executor;
        executor = pool;
        if (executor == null) {
            executor = createPool();
            pool = executor;
        }
        return executor;
    }

    public final synchronized void usePrivatePool$kotlinx_coroutines_core() {
        shutdown$kotlinx_coroutines_core(0);
        usePrivatePool = true;
        pool = null;
    }

    public final synchronized void shutdown$kotlinx_coroutines_core(long j) {
        Executor executor = pool;
        if (!(executor instanceof ExecutorService)) {
            executor = null;
        }
        ExecutorService executorService = (ExecutorService) executor;
        if (executorService != null) {
            executorService.shutdown();
            if (j > 0) {
                executorService.awaitTermination(j, TimeUnit.MILLISECONDS);
            }
            for (Runnable enqueue : executorService.shutdownNow()) {
                DefaultExecutor.INSTANCE.enqueue(enqueue);
            }
        }
        pool = CommonPool$shutdown$2.INSTANCE;
    }

    public final synchronized void restore$kotlinx_coroutines_core() {
        shutdown$kotlinx_coroutines_core(0);
        usePrivatePool = false;
        pool = null;
    }

    public void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }
}
