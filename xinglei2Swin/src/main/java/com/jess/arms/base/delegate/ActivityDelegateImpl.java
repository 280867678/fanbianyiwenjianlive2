package com.jess.arms.base.delegate;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.integration.EventBusManager;
import com.jess.arms.utils.ArmsUtils;

public class ActivityDelegateImpl implements ActivityDelegate {
    private IActivity iActivity;
    private Activity mActivity;

    public void onPause() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public ActivityDelegateImpl(@NonNull Activity activity) {
        this.mActivity = activity;
        this.iActivity = (IActivity) activity;
    }

    public void onCreate(@Nullable Bundle bundle) {
        if (this.iActivity.useEventBus() != null) {
            EventBusManager.getInstance().register(this.mActivity);
        }
        this.iActivity.setupActivityComponent(ArmsUtils.obtainAppComponentFromContext(this.mActivity));
    }

    public void onDestroy() {
        IActivity iActivity = this.iActivity;
        if (iActivity != null && iActivity.useEventBus()) {
            EventBusManager.getInstance().unregister(this.mActivity);
        }
        this.iActivity = null;
        this.mActivity = null;
    }
}
