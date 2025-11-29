package me.listenzz.navigation;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.os.Looper;
import java.util.LinkedList;
import java.util.Queue;

public class ImmediateLifecycleDelegate implements LifecycleObserver {
    private boolean executing;
    private final LifecycleOwner lifecycleOwner;
    private Queue<Runnable> tasks = new LinkedList();

    public ImmediateLifecycleDelegate(LifecycleOwner lifecycleOwner2) {
        this.lifecycleOwner = lifecycleOwner2;
        lifecycleOwner2.getLifecycle().addObserver(this);
    }

    public void scheduleTaskAtStarted(Runnable runnable) {
        if (getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            assertMainThread();
            this.tasks.add(runnable);
            considerExecute();
        }
    }

    /* access modifiers changed from: package-private */
    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public void onStateChange() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.tasks.clear();
            getLifecycle().removeObserver(this);
            return;
        }
        considerExecute();
    }

    /* access modifiers changed from: package-private */
    public void considerExecute() {
        if (isAtLeastStarted() && !this.executing) {
            this.executing = true;
            Runnable poll = this.tasks.poll();
            while (poll != null) {
                poll.run();
                poll = this.tasks.poll();
            }
            this.executing = false;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isAtLeastStarted() {
        return getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    private Lifecycle getLifecycle() {
        return this.lifecycleOwner.getLifecycle();
    }

    private void assertMainThread() {
        if (!isMainThread()) {
            throw new IllegalStateException("you should perform the task at main thread.");
        }
    }

    static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
