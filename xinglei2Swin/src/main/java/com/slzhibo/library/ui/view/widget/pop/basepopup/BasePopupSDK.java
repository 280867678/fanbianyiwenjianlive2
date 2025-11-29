package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

public final class BasePopupSDK {
    private static volatile Application mApplicationContext;
    private WeakReference<Activity> mTopActivity;

    private static class SingletonHolder {
        private static BasePopupSDK INSTANCE = new BasePopupSDK();

        private SingletonHolder() {
        }
    }

    private BasePopupSDK() {
    }

    public synchronized void init(Context context) {
        if (mApplicationContext == null) {
            mApplicationContext = (Application) context.getApplicationContext();
            regLifeCallback();
        }
    }

    public Activity getTopActivity() {
        WeakReference weakReference = this.mTopActivity;
        return weakReference == null ? null : (Activity) weakReference.get();
    }

    private void regLifeCallback() {
        mApplicationContext.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            public void onActivityDestroyed(Activity activity) {
            }

            public void onActivityPaused(Activity activity) {
            }

            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            public void onActivityStarted(Activity activity) {
            }

            public void onActivityStopped(Activity activity) {
            }

            public void onActivityResumed(Activity activity) {
                if (BasePopupSDK.this.mTopActivity != null) {
                    BasePopupSDK.this.mTopActivity.clear();
                }
                BasePopupSDK.this.mTopActivity = new WeakReference(activity);
            }
        });
    }

    public static BasePopupSDK getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public static Application getApplication() {
        return mApplicationContext;
    }
}
