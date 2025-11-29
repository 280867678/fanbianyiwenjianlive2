package com.ali.auth.third.core.task;

import android.annotation.TargetApi;
import android.os.Looper;
import android.os.Process;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class Coordinator {
    public static final int QUEUE_PRIORITY_NORMAL = 30;
    protected static final String TAG = "Coordinator";
    protected static final BlockingQueue<Runnable> mPoolWorkQueue = new PriorityBlockingQueue(100, new c());

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadFactory f1000b = new ThreadFactory() { // from class: com.ali.auth.third.core.task.Coordinator.1
        /* renamed from: ًٌٌٌٍٍٍَََُُِّّّّّْْٕٖٖٟٜٖٟٖٓٞٔٚٙ٘ٞٛ٘ٝ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m168(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1377802343;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍَََِِّّّْٕٖٜٜٕٖٜٕٖٜٝٗ٘ٚٝٗٗٓٛٗٝٞٙٙٞٝ  reason: not valid java name and contains not printable characters */
        private static String m169(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4233));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25027));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25225));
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
            return new Thread(runnable, m169("ქ憬拮ﾖყ懠").intern() + runnable.getClass().getName());
        }
    };

    /* renamed from: a  reason: collision with root package name */
    static a f999a = new a(8, e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE, 10, TimeUnit.SECONDS, mPoolWorkQueue, f1000b, new b());

    /* loaded from: classes.dex */
    public static class a extends ThreadPoolExecutor {
        public a(int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
            super(i2, i3, j2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
            allowCoreThreadTimeOut(true);
        }

        /* renamed from: ًٌٌٌٌٍٍٍَُِِّّْْٕٕٟٖٟٟٖٕٞٝ٘ٝٔٚٚٙٚ٘ٗٞٙٞٞٞ  reason: not valid java name and contains not printable characters */
        private static int m170(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1487852756);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌُُّّّْْْْٕٟٟٕٖٟٜٚٝٔٓٚٛٚٚٛٞٞٞٙٞٞٞٓٝٝ  reason: not valid java name and contains not printable characters */
        private static String m171(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30312));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20097));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55755));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(Runnable runnable, int i2) {
            if (runnable instanceof e) {
                super.execute(runnable);
                return;
            }
            e eVar = new e(runnable);
            int i3 = 1;
            if (i2 >= 1) {
                i3 = i2;
            }
            eVar.f1002b = i3;
            super.execute(eVar);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        @TargetApi(11)
        protected void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void beforeExecute(Thread thread, Runnable runnable) {
            StringBuilder sb;
            super.beforeExecute(thread, runnable);
            if (runnable instanceof e) {
                sb = new StringBuilder();
                runnable = ((e) runnable).f1001a;
            } else {
                sb = new StringBuilder();
            }
            sb.append(runnable);
            sb.append("");
            thread.setName(sb.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class b implements RejectedExecutionHandler {
        /* renamed from: ًًًًًٌٍٍُّْْْْٖٜٖٖٜٖٖ٘ٔ٘ٔٝٙٓٞٚٔٗٓ٘٘ٙٓٓ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m172(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1484251950);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍَُِِّّّْْٕٟٖٜٖٝٔٚٔٞٝ٘٘ٞٗٞٞٝٓٔٞٗ٘ٗٞٚٙ  reason: not valid java name and contains not printable characters */
        private static String m173(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39669));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19549));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55228));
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
            char c2;
            Object[] array = Coordinator.mPoolWorkQueue.toArray();
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (Object obj : array) {
                if (obj.getClass().isAnonymousClass()) {
                    sb.append(Coordinator.getOuterClass(obj));
                    c2 = '~';
                } else {
                    sb.append(obj);
                    c2 = '>';
                }
                sb.append(c2);
                sb.append(' ');
            }
            sb.append(']');
            throw new RejectedExecutionException(m173("骡䰼ퟏﾔ髕").intern() + runnable.toString() + m173("髕䰯ퟙﾕ骐䰾\ud7c8ﾚ骑䱽ퟚﾍ骚䰰힜").intern() + threadPoolExecutor.toString() + m173("髕䰴ퟒ\uffdf").intern() + sb.toString());
        }
    }

    /* loaded from: classes.dex */
    static class c<Runnable> implements Comparator<Runnable> {
        /* renamed from: ًٌٍٍٍَُُُُُّْٟٜٖٟٜٜ٘٘ٚٚ٘ٚٗٔٓٝٓٞٚٙٔٗٙ٘ٙٞٝ  reason: not valid java name and contains not printable characters */
        private static int m174(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1918679804;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍُُُِِِّّْٜٟٖٕٕٕٜٟٖٙٔٚٔ٘ٝٝ٘٘ٞٛٔٙٛٗٙٛ  reason: not valid java name and contains not printable characters */
        private static String m175(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54612));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33796));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46043));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.Comparator
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof e) || !(runnable2 instanceof e)) {
                return 0;
            }
            e eVar = (e) runnable;
            e eVar2 = (e) runnable2;
            if (eVar.a() > eVar2.a()) {
                return 1;
            }
            return eVar.a() < eVar2.a() ? -1 : 0;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        /* renamed from: ًٌٌٌٍٍٍََّّّْْْْٟٟٟٟٖٕٖٕٟٖٜٟ٘ٓ٘ٚٙٙٙٙٛٝٙٛ  reason: not valid java name and contains not printable characters */
        private static String m176(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21158));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26536));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53667));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍٍٍُِّّّّْْْْٟٖٕٜٜٕٖٖ٘ٚٔٙٙٚ٘ٗٗٚٓٞٓٓٞ  reason: not valid java name and contains not printable characters */
        private static int m177(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-497611357);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        int a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e implements d, Runnable {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f1001a;

        /* renamed from: b  reason: collision with root package name */
        int f1002b = 30;

        public e(Runnable runnable) {
            this.f1001a = runnable;
        }

        /* renamed from: ًًٌٌٍَُُُُِّٖٜٖٕٜٟٟٜٜٟٙٛٓٔٓٓٝٞٙٔٛٙٝٙٔٗٔٔ  reason: not valid java name and contains not printable characters */
        private static int m178(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1278829991;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَََُْْْٖٟٖٕٜٖٟٜٟٖٙٙٙٛٓٚٝ٘ٙٗٚٛٗٚٗٗٔ  reason: not valid java name and contains not printable characters */
        private static String m179(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35811));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33195));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12358));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.ali.auth.third.core.task.Coordinator.d
        public int a() {
            Runnable runnable = this.f1001a;
            return runnable instanceof d ? ((d) runnable).a() : this.f1002b;
        }

        @Override // java.lang.Runnable
        public void run() {
            Coordinator.runWithTiming(this.f1001a);
        }
    }

    public static void execute(Runnable runnable) {
        f999a.a(runnable, 30);
    }

    public static void execute(Runnable runnable, int i2) {
        f999a.a(runnable, i2);
    }

    public static ThreadPoolExecutor getDefaultThreadPoolExecutor() {
        return f999a;
    }

    protected static Object getOuterClass(Object obj) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(m167("鈸癎㕏ﾌ鉨瘖").intern());
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return obj;
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
            return obj;
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
            return obj;
        }
    }

    protected static void runWithTiming(Runnable runnable) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            Process.setThreadPriority(10);
        }
        try {
            runnable.run();
        } finally {
        }
    }

    /* renamed from: ًًًٌٌٌََِّّّّٖٟٟٖٖٖٜٟٟٜٕٜٕٔٙٓٝٙٓٓٔٛٗ٘ٝٔ٘  reason: not valid java name and contains not printable characters */
    private static int m166(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1160549133;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌََُُُُّّْٜٜٜٖٕٕٖٕٟٟٕٕٕٝٙٔٗ٘ٝٙٚٓٚٚٝٝٓٗ  reason: not valid java name and contains not printable characters */
    private static String m167(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37452));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30246));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13606));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
