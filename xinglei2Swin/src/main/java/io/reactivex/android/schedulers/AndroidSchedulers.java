package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import io.reactivex.Scheduler;
import io.reactivex.android.plugins.RxAndroidPlugins;
import java.util.concurrent.Callable;

public final class AndroidSchedulers {
    private static final Scheduler MAIN_THREAD = RxAndroidPlugins.initMainThreadScheduler(new Callable<Scheduler>() {
        public Scheduler call() throws Exception {
            return MainHolder.DEFAULT;
        }
    });

    private static final class MainHolder {
        static final Scheduler DEFAULT = new HandlerScheduler(new Handler(Looper.getMainLooper()), false);

        private MainHolder() {
        }
    }

    public static Scheduler mainThread() {
        return RxAndroidPlugins.onMainThreadScheduler(MAIN_THREAD);
    }

    public static Scheduler from(Looper looper) {
        return from(looper, false);
    }

    @android.annotation.SuppressLint({"NewApi"})
    public static io.reactivex.Scheduler from(android.os.Looper r3, boolean r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r3 == 0) goto L_0x0029;
    L_0x0002:
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 16;
        r2 = 0;
        if (r0 >= r1) goto L_0x000b;
    L_0x0009:
        r4 = 0;
        goto L_0x001e;
    L_0x000b:
        if (r4 == 0) goto L_0x001e;
    L_0x000d:
        r1 = 22;
        if (r0 >= r1) goto L_0x001e;
    L_0x0011:
        r0 = android.os.Message.obtain();
        r1 = 1;
        r0.setAsynchronous(r1);	 Catch:{ NoSuchMethodError -> 0x001a }
        goto L_0x001b;
    L_0x001a:
        r4 = 0;
    L_0x001b:
        r0.recycle();
    L_0x001e:
        r0 = new io.reactivex.android.schedulers.HandlerScheduler;
        r1 = new android.os.Handler;
        r1.<init>(r3);
        r0.<init>(r1, r4);
        return r0;
    L_0x0029:
        r3 = new java.lang.NullPointerException;
        r4 = "looper == null";
        r3.<init>(r4);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.android.schedulers.AndroidSchedulers.from(android.os.Looper, boolean):io.reactivex.Scheduler");
    }

    private AndroidSchedulers() {
        throw new AssertionError("No instances.");
    }
}
