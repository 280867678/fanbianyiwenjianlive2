package me.listenzz.navigation;

import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;

public class LifecycleDelegate implements LifecycleObserver {
    private final DeferredLifecycleDelegate deferredLifecycleDelegate;
    private final ImmediateLifecycleDelegate immediateLifecycleDelegate;

    public LifecycleDelegate(LifecycleOwner lifecycleOwner) {
        this.immediateLifecycleDelegate = new ImmediateLifecycleDelegate(lifecycleOwner);
        this.deferredLifecycleDelegate = new DeferredLifecycleDelegate(lifecycleOwner);
    }

    public void scheduleTaskAtStarted(Runnable runnable) {
        scheduleTaskAtStarted(runnable, false);
    }

    public void scheduleTaskAtStarted(Runnable runnable, boolean z) {
        if (z) {
            this.deferredLifecycleDelegate.scheduleTaskAtStarted(runnable);
        } else {
            this.immediateLifecycleDelegate.scheduleTaskAtStarted(runnable);
        }
    }
}
