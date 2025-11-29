package com.ali.auth.third.core.service.impl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ali.auth.third.core.service.MemberExecutorService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class a implements MemberExecutorService {

    /* renamed from: b  reason: collision with root package name */
    private ThreadPoolExecutor f986b;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f989e;

    /* renamed from: a  reason: collision with root package name */
    private final Handler f985a = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final BlockingQueue<Runnable> f987c = new LinkedBlockingQueue((int) b.FILTER_TYPE_DUPLICATE_MERGE);

    /* renamed from: d  reason: collision with root package name */
    private final HandlerThread f988d = new HandlerThread(m151("\uab51莅ߜ\uffdf\uab4e莮߸ﾏ\uab67莳\u07b7ﾫ\uab6a莳߲ﾞ\uab66").intern());

    /* renamed from: com.ali.auth.third.core.service.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RejectedExecutionHandlerC0050a implements RejectedExecutionHandler {

        /* renamed from: a  reason: collision with root package name */
        private BlockingQueue<Runnable> f994a;

        public RejectedExecutionHandlerC0050a(BlockingQueue<Runnable> blockingQueue) {
            this.f994a = blockingQueue;
        }

        private Object a(Object obj) {
            try {
                Field declaredField = obj.getClass().getDeclaredField(m157("佣㏉樅ﾌ伳㎑").intern());
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (Exception e2) {
                e2.printStackTrace();
                return obj;
            }
        }

        /* renamed from: ًٌٍٍٍٍَُِِِّّّّْْْْٜٖٕٕٜٙٛ٘٘ٛٝٛٛٓٛٙٞٙٝٛٓ  reason: not valid java name and contains not printable characters */
        private static int m156(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-406629555);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍٍٍَُُُِِْْٕٟٖٖٟٟٟٖٝ٘ٝٓٞٛٛ٘ٛٔٗٗٞٗٔٝ  reason: not valid java name and contains not printable characters */
        private static String m157(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20247));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13217));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27244));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Object[] array = this.f994a.toArray();
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (Object obj : array) {
                sb.append(obj.getClass().isAnonymousClass() ? a(obj) : obj.getClass());
                sb.append(',');
                sb.append(' ');
            }
            sb.append(']');
            throw new RejectedExecutionException(m157("佃㏀樟ﾔ伷").intern() + runnable.toString() + m157("伷㏓樉ﾕ佲㏂樘ﾚ佳㎁樊ﾍ佸㏌橌").intern() + threadPoolExecutor.toString() + m157("伷㏈樂\uffdf").intern() + sb.toString());
        }
    }

    public a() {
        this.f988d.start();
        synchronized (this.f988d) {
            while (this.f988d.getLooper() == null) {
                try {
                    this.f988d.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        this.f989e = new Handler(this.f988d.getLooper());
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.ali.auth.third.core.service.impl.a.1

            /* renamed from: b  reason: collision with root package name */
            private final AtomicInteger f991b = new AtomicInteger(1);

            /* renamed from: ًًٌٌٍٍََََُِْْٖٖٖٟٟٕٟٜٟٞٚٓٙٚٙٓٗٓٝٞٓٞٛٚٝٗ  reason: not valid java name and contains not printable characters */
            private static int m152(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1310102928;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍَُُُُِِْْْٕٕٟٕٖٖٟٕٕٟٖٟٕٟٜٚٝٗٔٙٙٔٙٙ٘ٔ  reason: not valid java name and contains not printable characters */
            private static String m153(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 28009));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 6950));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 38692));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, m153("洬᭞靁ﾜ洜᭒靋ﾍ洽ᭇ靗ﾔ浉ᬅ").intern() + this.f991b.getAndIncrement());
            }
        };
        TimeUnit timeUnit = TimeUnit.SECONDS;
        BlockingQueue<Runnable> blockingQueue = this.f987c;
        this.f986b = new ThreadPoolExecutor(8, 16, 1, timeUnit, blockingQueue, threadFactory, new RejectedExecutionHandlerC0050a(blockingQueue));
    }

    /* renamed from: ًًًٌٌٍٍَََُُُُّْٖٖٖٟٕٟٟٖٟٖ٘ٔٚٝٝٗٙٚٞٗٔٚٝٚ  reason: not valid java name and contains not printable characters */
    private static int m150(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2035932124);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍََُُِِّٖٕٕٕٖٖٕٖٟٞٔٝٞٝٙٙٙٗ٘ٞٛٝ٘ٞٝٚٚٗ  reason: not valid java name and contains not printable characters */
    private static String m151(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43778));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33729));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1943));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j2, TimeUnit timeUnit) throws InterruptedException {
        return this.f986b.awaitTermination(j2, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f986b.execute(runnable);
    }

    @Override // com.ali.auth.third.core.service.MemberExecutorService
    public Looper getDefaultLooper() {
        return this.f988d.getLooper();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f986b.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j2, TimeUnit timeUnit) throws InterruptedException {
        return this.f986b.invokeAll(collection, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.f986b.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j2, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.f986b.invokeAny(collection, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f986b.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f986b.isTerminated();
    }

    @Override // com.ali.auth.third.core.service.MemberExecutorService
    public void postHandlerTask(Runnable runnable) {
        this.f989e.post(runnable);
    }

    @Override // com.ali.auth.third.core.service.MemberExecutorService
    public void postTask(Runnable runnable) {
        this.f986b.execute(runnable);
    }

    @Override // com.ali.auth.third.core.service.MemberExecutorService
    public void postUITask(final Runnable runnable) {
        this.f985a.post(new Runnable() { // from class: com.ali.auth.third.core.service.impl.a.2
            /* renamed from: ًٍٍَِِْٜٜٖٟٖٟٜٖٚٗٛٝ٘ٗٗٓٛٗٔ٘ٙٝٙٝ٘ٓٝٙٗٗٔٚٛ  reason: not valid java name and contains not printable characters */
            private static String m154(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 16496));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 41407));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 953));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٌٍٍََِِّّّّّْْٕٜٕٖٟٖٜٚٙٓٝٛ٘ٛٔٙٔٔٛ٘ٞٛٛ٘  reason: not valid java name and contains not printable characters */
            private static int m155(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1446444776;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    SDKLogger.e(m154("䀛ꇚϋﾑ䀕ꇓ").intern(), th.getMessage(), th);
                }
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f986b.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f986b.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f986b.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f986b.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f986b.submit(callable);
    }
}
