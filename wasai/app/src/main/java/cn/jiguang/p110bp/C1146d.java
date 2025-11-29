package cn.jiguang.p110bp;

import cn.jiguang.p096bb.C1032f;
import cn.jiguang.p097bc.C1037c;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.jiguang.bp.d */
/* loaded from: classes.dex */
public class C1146d {

    /* renamed from: a */
    private static final HashMap<String, ExecutorService> f5986a = new HashMap<>();

    /* renamed from: b */
    private static final HashMap<String, String> f5987b = new HashMap<>();

    static {
        f5987b.put("SDK_INIT", "ic");
        f5987b.put("SDK_SERVICE_INIT", "mn");
        f5987b.put("TCP_CONN_TASK", "tc");
        f5987b.put("UPLOAD_REPORT", "rp");
        f5987b.put("ONCE_TASK", "oc");
        f5987b.put("SCHEDULE_TASK", "sc");
        f5987b.put("MAJOR_TASK", "mj");
        f5987b.put("NORMAL_TASK", "nr");
        f5987b.put("FUTURE_TASK", "fr");
        f5987b.put("DELAY_TASK", "dl");
    }

    /* renamed from: a */
    public static void m19770a(String str) {
        try {
            m19766a(m19764c(str));
        } catch (Throwable th) {
            C1037c.m20335i("SDKWorker_XExecutor", "shutdown executor " + str + "error: " + th);
        }
    }

    /* renamed from: a */
    public static void m19769a(String str, Runnable runnable) {
        m19767a(str, runnable, 0, true);
    }

    /* renamed from: a */
    public static void m19768a(String str, Runnable runnable, int i) {
        m19767a(str, runnable, i, true);
    }

    /* renamed from: a */
    public static void m19767a(String str, Runnable runnable, int i, boolean z) {
        if (z) {
            try {
                if (C1032f.m20366a()) {
                    return;
                }
            } catch (Throwable th) {
                C1037c.m20335i("SDKWorker_XExecutor", "execute failed, try again e:" + th);
                return;
            }
        }
        ExecutorService c = m19764c(str);
        if (c == null) {
            return;
        }
        if (i <= 0 || !(c instanceof ScheduledExecutorService)) {
            c.execute(runnable);
        } else {
            ((ScheduledExecutorService) c).schedule(runnable, i, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: a */
    private static void m19766a(ExecutorService executorService) {
        if (executorService != null) {
            try {
                executorService.shutdown();
                if (!executorService.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
                    executorService.shutdownNow();
                    if (!executorService.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
                        C1037c.m20348a("SDKWorker_XExecutor", "executor did not terminate");
                    }
                }
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                C1037c.m20348a("SDKWorker_XExecutor", "current thread is interrupted by self");
                Thread.currentThread().interrupt();
            } catch (Throwable th) {
                C1037c.m20337g("SDKWorker_XExecutor", "shutDown e:" + th);
            }
        }
    }

    /* renamed from: b */
    public static boolean m19765b(String str) {
        try {
            ExecutorService c = m19764c(str);
            if (c == null || c.isShutdown()) {
                return false;
            }
            return !c.isTerminated();
        } catch (Throwable th) {
            C1037c.m20335i("SDKWorker_XExecutor", "check executor " + str + " isAlive error: " + th);
            return false;
        }
    }

    /* renamed from: c */
    private static ExecutorService m19764c(String str) {
        ExecutorService executorService;
        ThreadPoolExecutor threadPoolExecutor;
        String str2 = f5987b.get(str) != null ? str : "NORMAL_TASK";
        String str3 = f5987b.get(str2);
        ExecutorService executorService2 = f5986a.get(str2);
        if (executorService2 != null && !executorService2.isShutdown()) {
            return executorService2;
        }
        synchronized (C1146d.class) {
            executorService = f5986a.get(str2);
            if (executorService == null || executorService.isShutdown()) {
                char c = 65535;
                int i = 1;
                switch (str2.hashCode()) {
                    case -1642909390:
                        if (str2.equals("UPLOAD_REPORT")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1155811197:
                        if (str2.equals("ONCE_TASK")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -1132229919:
                        if (str2.equals("DELAY_TASK")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -96658502:
                        if (str2.equals("TCP_CONN_TASK")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 183091307:
                        if (str2.equals("MAJOR_TASK")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 528640557:
                        if (str2.equals("SCHEDULE_TASK")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 1082250773:
                        if (str2.equals("SDK_INIT")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1350548607:
                        if (str2.equals("SDK_SERVICE_INIT")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1677919873:
                        if (str2.equals("FUTURE_TASK")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 1921363421:
                        if (str2.equals("NORMAL_TASK")) {
                            c = '\t';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        executorService = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1145c(str3));
                        break;
                    case 4:
                    case 5:
                        executorService = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1145c(str3));
                        threadPoolExecutor = executorService;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        break;
                    case 6:
                        executorService = new ThreadPoolExecutor(1, 1, 3L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1145c(str3));
                        threadPoolExecutor = (ThreadPoolExecutor) executorService;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        break;
                    case 7:
                        executorService = new ThreadPoolExecutor(3, 3, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(5), new ThreadFactoryC1145c(str3));
                        ((ThreadPoolExecutor) executorService).allowCoreThreadTimeOut(true);
                        i = 3;
                        break;
                    case '\b':
                        executorService = Executors.newScheduledThreadPool(1, new ThreadFactoryC1145c(str3));
                        break;
                    default:
                        executorService = new ThreadPoolExecutor(1, 5, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque(2), new ThreadFactoryC1145c(str3));
                        break;
                }
                ((ThreadPoolExecutor) executorService).setRejectedExecutionHandler(new RejectedExecutionHandlerC1141a(str3, i));
                f5986a.put(str2, executorService);
            }
        }
        return executorService;
    }
}
