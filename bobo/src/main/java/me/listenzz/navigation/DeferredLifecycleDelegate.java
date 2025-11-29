package me.listenzz.navigation;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.os.Handler;
import android.os.Looper;
import java.util.LinkedList;
import java.util.Queue;

public class DeferredLifecycleDelegate implements LifecycleObserver {
    private static final long INTERVAL = 400;
    private Runnable executeTask = new Runnable() {
        /* class me.listenzz.navigation.DeferredLifecycleDelegate.AnonymousClass1 */

        public void run() {
            DeferredLifecycleDelegate.this.executing = false;
            DeferredLifecycleDelegate.this.considerExecute();
        }
    };
    private boolean executing;
    private Handler handler = new Handler(Looper.getMainLooper());
    private final LifecycleOwner lifecycleOwner;
    private Queue<Runnable> tasks = new LinkedList();

    public DeferredLifecycleDelegate(LifecycleOwner lifecycleOwner2) {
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
            this.handler.removeCallbacks(this.executeTask);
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
            if (poll != null) {
                poll.run();
                this.handler.postDelayed(this.executeTask, INTERVAL);
                return;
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
