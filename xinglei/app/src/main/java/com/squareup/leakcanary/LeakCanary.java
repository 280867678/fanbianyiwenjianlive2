package com.squareup.leakcanary;

import android.app.Application;
import android.content.Context;

/* loaded from: classes12.dex */
public final class LeakCanary {
    public static boolean isInAnalyzerProcess(Context context) {
        return false;
    }

    public static RefWatcher install(Application application) {
        return RefWatcher.DISABLED;
    }

    private LeakCanary() {
        throw new AssertionError();
    }
}
