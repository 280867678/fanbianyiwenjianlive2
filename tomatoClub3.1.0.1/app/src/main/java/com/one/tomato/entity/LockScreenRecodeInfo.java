package com.one.tomato.entity;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class LockScreenRecodeInfo {
    private long backgroundTime;
    private WeakReference<Activity> currentActivity;
    private long foregroundTime;
    private boolean needLock = false;

    public long getBackgroundTime() {
        return this.backgroundTime;
    }

    public Activity getCurrentActivity() {
        return this.currentActivity.get();
    }

    public long getForegroundTime() {
        return this.foregroundTime;
    }

    public boolean isNeedLock() {
        return this.needLock;
    }

    public void setBackgroundTime(long j) {
        this.backgroundTime = j;
    }

    public void setCurrentActivity(Activity activity) {
        this.currentActivity = new WeakReference<>(activity);
    }

    public void setForegroundTime(long j) {
        this.foregroundTime = j;
    }

    public void setNeedLock(boolean z) {
        this.needLock = z;
    }
}
