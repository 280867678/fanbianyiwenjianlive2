package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;

public class AppStateTracker {
    public static final int STATE_BACKGROUND = 1;
    public static final int STATE_FOREGROUND = 0;
    private static int currentState;

    private static class SimpleActivityLifecycleCallbacks implements ActivityLifecycleCallbacks {
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        public void onActivityDestroyed(Activity activity) {
        }

        public void onActivityPaused(Activity activity) {
        }

        public void onActivityResumed(Activity activity) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity) {
        }

        public void onActivityStopped(Activity activity) {
        }

        private SimpleActivityLifecycleCallbacks() {
        }
    }

    public interface AppStateChangeListener {
        void appTurnIntoBackGround();

        void appTurnIntoForeground();
    }

    public static int getCurrentState() {
        return currentState;
    }

    public static void track(Application application, final AppStateChangeListener appStateChangeListener) {
        application.registerActivityLifecycleCallbacks(new SimpleActivityLifecycleCallbacks() {
            private int resumeActivityCount = null;

            public void onActivityStarted(Activity activity) {
                if (this.resumeActivityCount == null) {
                    AppStateTracker.currentState = null;
                    appStateChangeListener.appTurnIntoForeground();
                }
                this.resumeActivityCount++;
            }

            public void onActivityStopped(Activity activity) {
                this.resumeActivityCount -= 1;
                if (this.resumeActivityCount == null) {
                    AppStateTracker.currentState = 1;
                    appStateChangeListener.appTurnIntoBackGround();
                }
            }
        });
    }
}
