package d.b.a.q.p.b0;

import a.b.a.g0;
import a.b.a.w0;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: GlideExecutor.java */
/* loaded from: classes.dex */
public final class a implements ExecutorService {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6553b = "source";

    /* renamed from: c  reason: collision with root package name */
    private static final String f6554c = "disk-cache";

    /* renamed from: d  reason: collision with root package name */
    private static final int f6555d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final String f6556e = "GlideExecutor";

    /* renamed from: f  reason: collision with root package name */
    private static final String f6557f = "source-unlimited";

    /* renamed from: g  reason: collision with root package name */
    private static final String f6558g = "animation";

    /* renamed from: h  reason: collision with root package name */
    private static final long f6559h = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: i  reason: collision with root package name */
    private static final int f6560i = 4;

    /* renamed from: j  reason: collision with root package name */
    private static volatile int f6561j;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f6562a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideExecutor.java */
    /* renamed from: d.b.a.q.p.b0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC0167a implements ThreadFactory {

        /* renamed from: e  reason: collision with root package name */
        private static final int f6563e = 9;

        /* renamed from: a  reason: collision with root package name */
        private final String f6564a;

        /* renamed from: b  reason: collision with root package name */
        final b f6565b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f6566c;

        /* renamed from: d  reason: collision with root package name */
        private int f6567d;

        /* compiled from: GlideExecutor.java */
        /* renamed from: d.b.a.q.p.b0.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0168a extends Thread {
            C0168a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC0167a.this.f6566c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    ThreadFactoryC0167a.this.f6565b.a(th);
                }
            }
        }

        ThreadFactoryC0167a(String str, b bVar, boolean z) {
            this.f6564a = str;
            this.f6565b = bVar;
            this.f6566c = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@g0 Runnable runnable) {
            C0168a aVar;
            aVar = new C0168a(runnable, "glide-" + this.f6564a + "-thread-" + this.f6567d);
            this.f6567d = this.f6567d + 1;
            return aVar;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    public interface b {
        public static final b IGNORE = new C0169a();
        public static final b LOG = new C0170b();
        public static final b THROW = new c();
        public static final b DEFAULT = LOG;

        /* compiled from: GlideExecutor.java */
        /* renamed from: d.b.a.q.p.b0.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0169a implements b {
            C0169a() {
            }

            @Override // d.b.a.q.p.b0.a.b
            public void a(Throwable th) {
            }
        }

        /* compiled from: GlideExecutor.java */
        /* renamed from: d.b.a.q.p.b0.a$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0170b implements b {
            C0170b() {
            }

            @Override // d.b.a.q.p.b0.a.b
            public void a(Throwable th) {
                if (th != null && Log.isLoggable(a.f6556e, 6)) {
                    Log.e(a.f6556e, "Request threw uncaught throwable", th);
                }
            }
        }

        /* compiled from: GlideExecutor.java */
        /* loaded from: classes.dex */
        class c implements b {
            c() {
            }

            @Override // d.b.a.q.p.b0.a.b
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        void a(Throwable th);
    }

    @w0
    a(ExecutorService executorService) {
        this.f6562a = executorService;
    }

    public static a a(b bVar) {
        return a(1, f6554c, bVar);
    }

    public static a b(b bVar) {
        return b(a(), f6553b, bVar);
    }

    public static a c() {
        return a(1, f6554c, b.DEFAULT);
    }

    public static a d() {
        return b(a(), f6553b, b.DEFAULT);
    }

    public static a e() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f6559h, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC0167a(f6557f, b.DEFAULT, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j2, @g0 TimeUnit timeUnit) throws InterruptedException {
        return this.f6562a.awaitTermination(j2, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@g0 Runnable runnable) {
        this.f6562a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @g0
    public <T> List<Future<T>> invokeAll(@g0 Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f6562a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @g0
    public <T> T invokeAny(@g0 Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.f6562a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f6562a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f6562a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f6562a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @g0
    public List<Runnable> shutdownNow() {
        return this.f6562a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @g0
    public Future<?> submit(@g0 Runnable runnable) {
        return this.f6562a.submit(runnable);
    }

    public String toString() {
        return this.f6562a.toString();
    }

    public static a a(int i2, String str, b bVar) {
        return new a(new ThreadPoolExecutor(i2, i2, (long) f6559h, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC0167a(str, bVar, true)));
    }

    @Override // java.util.concurrent.ExecutorService
    @g0
    public <T> List<Future<T>> invokeAll(@g0 Collection<? extends Callable<T>> collection, long j2, @g0 TimeUnit timeUnit) throws InterruptedException {
        return this.f6562a.invokeAll(collection, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@g0 Collection<? extends Callable<T>> collection, long j2, @g0 TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.f6562a.invokeAny(collection, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @g0
    public <T> Future<T> submit(@g0 Runnable runnable, T t) {
        return this.f6562a.submit(runnable, t);
    }

    public static a a(int i2, b bVar) {
        return new a(new ThreadPoolExecutor(0, i2, f6559h, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC0167a(f6558g, bVar, true)));
    }

    public static a b(int i2, String str, b bVar) {
        return new a(new ThreadPoolExecutor(i2, i2, (long) f6559h, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC0167a(str, bVar, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@g0 Callable<T> callable) {
        return this.f6562a.submit(callable);
    }

    public static int a() {
        if (f6561j == 0) {
            f6561j = Math.min(4, d.b.a.q.p.b0.b.a());
        }
        return f6561j;
    }

    public static a b() {
        return a(a() >= 4 ? 2 : 1, b.DEFAULT);
    }
}
