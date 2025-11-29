package com.facebook.common.activitylistener;

import android.app.Activity;
import com.facebook.common.internal.Preconditions;
import java.lang.ref.WeakReference;

class ActivityListenerManager$Listener extends BaseActivityListener {
    private final WeakReference<ActivityListener> mActivityListenerRef;

    public ActivityListenerManager$Listener(ActivityListener activityListener) {
        this.mActivityListenerRef = new WeakReference(activityListener);
    }

    public void onActivityCreate(Activity activity) {
        ActivityListener listenerOrCleanUp = getListenerOrCleanUp(activity);
        if (listenerOrCleanUp != null) {
            listenerOrCleanUp.onActivityCreate(activity);
        }
    }

    public void onDestroy(Activity activity) {
        ActivityListener listenerOrCleanUp = getListenerOrCleanUp(activity);
        if (listenerOrCleanUp != null) {
            listenerOrCleanUp.onDestroy(activity);
        }
    }

    public void onStart(Activity activity) {
        ActivityListener listenerOrCleanUp = getListenerOrCleanUp(activity);
        if (listenerOrCleanUp != null) {
            listenerOrCleanUp.onStart(activity);
        }
    }

    public void onStop(Activity activity) {
        ActivityListener listenerOrCleanUp = getListenerOrCleanUp(activity);
        if (listenerOrCleanUp != null) {
            listenerOrCleanUp.onStop(activity);
        }
    }

    public void onResume(Activity activity) {
        ActivityListener listenerOrCleanUp = getListenerOrCleanUp(activity);
        if (listenerOrCleanUp != null) {
            listenerOrCleanUp.onResume(activity);
        }
    }

    public void onPause(Activity activity) {
        ActivityListener listenerOrCleanUp = getListenerOrCleanUp(activity);
        if (listenerOrCleanUp != null) {
            listenerOrCleanUp.onPause(activity);
        }
    }

    private ActivityListener getListenerOrCleanUp(Activity activity) {
        ActivityListener activityListener = (ActivityListener) this.mActivityListenerRef.get();
        if (activityListener == null) {
            Preconditions.checkArgument(activity instanceof ListenableActivity);
            ((ListenableActivity) activity).removeActivityListener(this);
        }
        return activityListener;
    }
}
