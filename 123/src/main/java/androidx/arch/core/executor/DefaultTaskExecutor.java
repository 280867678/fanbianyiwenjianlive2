package androidx.arch.core.executor;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public class DefaultTaskExecutor extends TaskExecutor {
    private final ExecutorService mDiskIO = Executors.newFixedThreadPool(4, new ThreadFactory() {
        private static final String THREAD_NAME_STEM = "arch_disk_io_%d";
        private final AtomicInteger mThreadId = new AtomicInteger(0);

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(THREAD_NAME_STEM, new Object[]{Integer.valueOf(this.mThreadId.getAndIncrement())}));
            return thread;
        }
    });
    private final Object mLock = new Object();
    @Nullable
    private volatile Handler mMainHandler;

    public void executeOnDiskIO(Runnable runnable) {
        this.mDiskIO.execute(runnable);
    }

    public void postToMainThread(Runnable runnable) {
        if (this.mMainHandler == null) {
            synchronized (this.mLock) {
                if (this.mMainHandler == null) {
                    this.mMainHandler = createAsync(Looper.getMainLooper());
                }
            }
        }
        this.mMainHandler.post(runnable);
    }

    public boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private static android.os.Handler createAsync(@androidx.annotation.NonNull android.os.Looper r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 28;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r7 = android.os.Handler.createAsync(r7);
        return r7;
    L_0x000b:
        r1 = 16;
        if (r0 < r1) goto L_0x0041;
    L_0x000f:
        r0 = android.os.Handler.class;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r1 = 3;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r2 = new java.lang.Class[r1];	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r3 = android.os.Looper.class;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r4 = 0;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r2[r4] = r3;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r3 = android.os.Handler.Callback.class;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r5 = 1;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r2[r5] = r3;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r3 = java.lang.Boolean.TYPE;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r6 = 2;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r2[r6] = r3;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r0 = r0.getDeclaredConstructor(r2);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r1 = new java.lang.Object[r1];	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r1[r4] = r7;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r2 = 0;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r1[r5] = r2;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r2 = java.lang.Boolean.valueOf(r5);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r1[r6] = r2;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r0 = r0.newInstance(r1);	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        r0 = (android.os.Handler) r0;	 Catch:{ IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, IllegalAccessException -> 0x0041, InvocationTargetException -> 0x003b }
        return r0;
    L_0x003b:
        r0 = new android.os.Handler;
        r0.<init>(r7);
        return r0;
    L_0x0041:
        r0 = new android.os.Handler;
        r0.<init>(r7);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.arch.core.executor.DefaultTaskExecutor.createAsync(android.os.Looper):android.os.Handler");
    }
}
