package p114io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import p114io.reactivex.Scheduler;
import p114io.reactivex.android.plugins.RxAndroidPlugins;

/* renamed from: io.reactivex.android.schedulers.AndroidSchedulers */
public final class AndroidSchedulers {
    private static final Scheduler MAIN_THREAD = RxAndroidPlugins.initMainThreadScheduler(new Callable<Scheduler>() {
        /* class p114io.reactivex.android.schedulers.AndroidSchedulers.CallableC49491 */

        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return MainHolder.DEFAULT;
        }
    });

    /* access modifiers changed from: private */
    /* renamed from: io.reactivex.android.schedulers.AndroidSchedulers$MainHolder */
    public static final class MainHolder {
        static final Scheduler DEFAULT = new HandlerScheduler(new Handler(Looper.getMainLooper()), false);
    }

    public static Scheduler mainThread() {
        return RxAndroidPlugins.onMainThreadScheduler(MAIN_THREAD);
    }
}
