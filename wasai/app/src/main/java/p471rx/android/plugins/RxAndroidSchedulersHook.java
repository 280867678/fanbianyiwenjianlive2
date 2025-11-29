package p471rx.android.plugins;

import p471rx.Scheduler;
import p471rx.functions.Action0;

/* renamed from: rx.android.plugins.RxAndroidSchedulersHook */
/* loaded from: classes2.dex */
public class RxAndroidSchedulersHook {
    private static final RxAndroidSchedulersHook DEFAULT_INSTANCE = new RxAndroidSchedulersHook();

    public Scheduler getMainThreadScheduler() {
        return null;
    }

    public Action0 onSchedule(Action0 action0) {
        return action0;
    }

    public static RxAndroidSchedulersHook getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }
}
