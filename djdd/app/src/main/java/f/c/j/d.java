package f.c.j;

import e.a.a.c.b;
import f.b.c.c;
import f.b.c.e;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: MtopSDKThreadPoolExecutorFactory.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static int f11622a = 10;

    /* renamed from: b  reason: collision with root package name */
    private static volatile ThreadPoolExecutor f11623b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile ThreadPoolExecutor f11624c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile ThreadPoolExecutor f11625d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile ExecutorService[] f11626e;

    public static ExecutorService[] a() {
        if (c.c().f11458k) {
            if (f11625d == null) {
                synchronized (d.class) {
                    if (f11625d == null) {
                        f11625d = a(2, 2, 20, 0, new a(f11622a, "CallbackPool"));
                    }
                }
            }
            return new ExecutorService[]{f11625d};
        }
        if (f11626e == null) {
            synchronized (d.class) {
                if (f11626e == null) {
                    ExecutorService[] executorServiceArr = new ExecutorService[2];
                    for (int i2 = 0; i2 < 2; i2++) {
                        int i3 = f11622a;
                        executorServiceArr[i2] = a(1, 1, 60, 0, new a(i3, "CallbackPool" + i2));
                    }
                    f11626e = executorServiceArr;
                }
            }
        }
        return f11626e;
    }

    public static ThreadPoolExecutor b() {
        if (f11623b == null) {
            synchronized (d.class) {
                if (f11623b == null) {
                    f11623b = a(3, 3, 60, b.FILTER_TYPE_DUPLICATE_MERGE, new a(f11622a));
                }
            }
        }
        return f11623b;
    }

    public static ThreadPoolExecutor c() {
        if (f11624c == null) {
            synchronized (d.class) {
                if (f11624c == null) {
                    f11624c = a(4, 4, 60, 0, new a(f11622a, "RequestPool"));
                }
            }
        }
        return f11624c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MtopSDKThreadPoolExecutorFactory.java */
    /* loaded from: classes.dex */
    public static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        int f11627a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f11628b;

        /* renamed from: c  reason: collision with root package name */
        private String f11629c;

        public a(int i2) {
            this.f11627a = 10;
            this.f11628b = new AtomicInteger();
            this.f11629c = "";
            this.f11627a = i2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("MTOPSDK ");
            if (f.b.c.d.c(this.f11629c)) {
                sb.append(this.f11629c);
                sb.append(" ");
            } else {
                sb.append("DefaultPool ");
            }
            sb.append("Thread:");
            sb.append(this.f11628b.getAndIncrement());
            return new c(this, runnable, sb.toString());
        }

        public a(int i2, String str) {
            this.f11627a = 10;
            this.f11628b = new AtomicInteger();
            this.f11629c = "";
            this.f11627a = i2;
            this.f11629c = str;
        }
    }

    public static void b(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            f11624c = threadPoolExecutor;
        }
    }

    public static Future<?> b(Runnable runnable) {
        try {
            return c().submit(runnable);
        } catch (Throwable th) {
            e.b("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[submitRequestTask]submit runnable to Mtop Request ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            f11623b = threadPoolExecutor;
        }
    }

    public static void a(ExecutorService[] executorServiceArr) {
        if (executorServiceArr != null && executorServiceArr.length > 0) {
            if (c.c().f11458k) {
                f11625d = (ThreadPoolExecutor) executorServiceArr[0];
            } else {
                f11626e = executorServiceArr;
            }
        }
    }

    public static Future<?> a(Runnable runnable) {
        try {
            return b().submit(runnable);
        } catch (Throwable th) {
            e.b("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[submit]submit runnable to Mtop Default ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static Future<?> a(int i2, Runnable runnable) {
        Future<?> future;
        try {
            if (c.c().f11458k) {
                future = a()[0].submit(runnable);
            } else {
                ExecutorService[] a2 = a();
                future = a2[Math.abs(i2 % a2.length)].submit(runnable);
            }
            return future;
        } catch (Throwable th) {
            e.b("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[submitCallbackTask]submit runnable to Mtop Callback ThreadPool error ---" + th.toString());
            return null;
        }
    }

    public static ThreadPoolExecutor a(int i2, int i3, int i4, int i5, ThreadFactory threadFactory) {
        LinkedBlockingQueue linkedBlockingQueue;
        if (i5 > 0) {
            linkedBlockingQueue = new LinkedBlockingQueue(i5);
        } else {
            linkedBlockingQueue = new LinkedBlockingQueue();
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i3, i4, TimeUnit.SECONDS, linkedBlockingQueue, threadFactory);
        if (i4 > 0) {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return threadPoolExecutor;
    }
}
