package com.one.tomato.utils.foreground;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.utils.LogUtil;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ForegroundCallbacks implements Application.ActivityLifecycleCallbacks {
    private static ForegroundCallbacks instance;
    private Runnable check;
    private boolean foreground = false;
    private Handler handler = new Handler();
    private List<Listener> listeners = new CopyOnWriteArrayList();
    private boolean paused = true;

    public interface Listener {
        void onBecameBackground(Activity activity);

        void onBecameForeground(Activity activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
    }

    public void onActivityStopped(Activity activity) {
    }

    public static ForegroundCallbacks init(Application application) {
        if (instance == null) {
            instance = new ForegroundCallbacks();
            application.registerActivityLifecycleCallbacks(instance);
            ForegroundUtil.getInstance().addListener();
        }
        return instance;
    }

    public static ForegroundCallbacks get() {
        ForegroundCallbacks foregroundCallbacks = instance;
        if (foregroundCallbacks != null) {
            return foregroundCallbacks;
        }
        throw new IllegalStateException("Foreground is not initialised - invoke at least once with parameterised init/get");
    }

    public void addListener(Listener listener) {
        this.listeners.add(listener);
    }

    public void onActivityResumed(Activity activity) {
        this.paused = false;
        boolean z = !this.foreground;
        this.foreground = true;
        Runnable runnable = this.check;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        WeakReference weakReference = new WeakReference(activity);
        if (z) {
            LogUtil.m2060i("went foreground");
            for (Listener listener : this.listeners) {
                try {
                    listener.onBecameForeground((Activity) weakReference.get());
                } catch (Exception e) {
                    LogUtil.m2058e("Listener threw exception!:" + e.toString());
                }
            }
            return;
        }
        LogUtil.m2056d("still foreground");
    }

    public void onActivityPaused(Activity activity) {
        this.paused = true;
        Runnable runnable = this.check;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        final WeakReference weakReference = new WeakReference(activity);
        Handler handler2 = this.handler;
        RunnableC26791 r1 = new Runnable() {
            /* class com.one.tomato.utils.foreground.ForegroundCallbacks.RunnableC26791 */

            public void run() {
                if (!ForegroundCallbacks.this.foreground || !ForegroundCallbacks.this.paused) {
                    LogUtil.m2060i("still foreground");
                    return;
                }
                ForegroundCallbacks.this.foreground = false;
                LogUtil.m2060i("went background");
                for (Listener listener : ForegroundCallbacks.this.listeners) {
                    try {
                        listener.onBecameBackground((Activity) weakReference.get());
                    } catch (Exception e) {
                        LogUtil.m2058e("Listener threw exception!:" + e.toString());
                    }
                }
            }
        };
        this.check = r1;
        handler2.postDelayed(r1, 500);
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        AppManager.getAppManager().addActivity(activity);
    }

    public void onActivityDestroyed(Activity activity) {
        AppManager.getAppManager().removeActivity(activity);
    }
}
