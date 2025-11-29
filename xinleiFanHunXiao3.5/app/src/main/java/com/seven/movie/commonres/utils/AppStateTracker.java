package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class AppStateTracker {
    public static final int STATE_BACKGROUND = 1;
    public static final int STATE_FOREGROUND = 0;
    private static int currentState;

    /* loaded from: classes10.dex */
    public interface AppStateChangeListener {
        void appTurnIntoBackGround();

        void appTurnIntoForeground();
    }

    public static int getCurrentState() {
        return currentState;
    }

    public static void track(Application application, final AppStateChangeListener appStateChangeListener) {
        application.registerActivityLifecycleCallbacks(new SimpleActivityLifecycleCallbacks() { // from class: com.seven.movie.commonres.utils.AppStateTracker.1
            private int resumeActivityCount = 0;

            {
                super();
            }

            @Override // com.seven.movie.commonres.utils.AppStateTracker.SimpleActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (this.resumeActivityCount == 0) {
                    int unused = AppStateTracker.currentState = 0;
                    AppStateChangeListener.this.appTurnIntoForeground();
                }
                this.resumeActivityCount++;
            }

            @Override // com.seven.movie.commonres.utils.AppStateTracker.SimpleActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                this.resumeActivityCount--;
                if (this.resumeActivityCount == 0) {
                    int unused = AppStateTracker.currentState = 1;
                    AppStateChangeListener.this.appTurnIntoBackGround();
                }
            }
        });
    }

    /* loaded from: classes10.dex */
    private static class SimpleActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        private SimpleActivityLifecycleCallbacks() {
        }
    }
}
