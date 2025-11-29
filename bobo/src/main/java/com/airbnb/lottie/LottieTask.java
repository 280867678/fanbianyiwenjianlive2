package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.annotation.RestrictTo;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

public class LottieTask<T> {
    public Executor EXECUTOR;
    private final Set<LottieListener<Throwable>> failureListeners;
    private final Handler handler;
    @Nullable
    private LottieResult<T> result;
    private final Set<LottieListener<T>> successListeners;
    private final FutureTask<LottieResult<T>> task;
    @Nullable
    private Thread taskObserver;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LottieTask(Callable<LottieResult<T>> callable) {
        this(callable, false);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    LottieTask(Callable<LottieResult<T>> callable, boolean z) {
        this.EXECUTOR = Executors.newCachedThreadPool();
        this.successListeners = new LinkedHashSet(1);
        this.failureListeners = new LinkedHashSet(1);
        this.handler = new Handler(Looper.getMainLooper());
        this.result = null;
        this.task = new FutureTask<>(callable);
        if (z) {
            try {
                setResult(callable.call());
            } catch (Throwable th) {
                setResult(new LottieResult<>(th));
            }
        } else {
            this.EXECUTOR.execute(this.task);
            startTaskObserverIfNeeded();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setResult(@Nullable LottieResult<T> lottieResult) {
        if (this.result == null) {
            this.result = lottieResult;
            notifyListeners();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public LottieTask<T> addListener(LottieListener<T> lottieListener) {
        LottieResult<T> lottieResult = this.result;
        if (!(lottieResult == null || lottieResult.getValue() == null)) {
            lottieListener.onResult(this.result.getValue());
        }
        synchronized (this.successListeners) {
            this.successListeners.add(lottieListener);
        }
        startTaskObserverIfNeeded();
        return this;
    }

    public LottieTask<T> removeListener(LottieListener<T> lottieListener) {
        synchronized (this.successListeners) {
            this.successListeners.remove(lottieListener);
        }
        stopTaskObserverIfNeeded();
        return this;
    }

    public LottieTask<T> addFailureListener(LottieListener<Throwable> lottieListener) {
        LottieResult<T> lottieResult = this.result;
        if (!(lottieResult == null || lottieResult.getException() == null)) {
            lottieListener.onResult(this.result.getException());
        }
        synchronized (this.failureListeners) {
            this.failureListeners.add(lottieListener);
        }
        startTaskObserverIfNeeded();
        return this;
    }

    public LottieTask<T> removeFailureListener(LottieListener<T> lottieListener) {
        synchronized (this.failureListeners) {
            this.failureListeners.remove(lottieListener);
        }
        stopTaskObserverIfNeeded();
        return this;
    }

    private void notifyListeners() {
        this.handler.post(new Runnable() {
            /* class com.airbnb.lottie.LottieTask.AnonymousClass1 */

            public void run() {
                if (LottieTask.this.result != null && !LottieTask.this.task.isCancelled()) {
                    LottieResult lottieResult = LottieTask.this.result;
                    if (lottieResult.getValue() != null) {
                        LottieTask.this.notifySuccessListeners(lottieResult.getValue());
                    } else {
                        LottieTask.this.notifyFailureListeners(lottieResult.getException());
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void notifySuccessListeners(T t) {
        for (LottieListener lottieListener : new ArrayList(this.successListeners)) {
            lottieListener.onResult(t);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void notifyFailureListeners(Throwable th) {
        ArrayList<LottieListener> arrayList = new ArrayList(this.failureListeners);
        if (arrayList.isEmpty()) {
            Log.w(L.TAG, "Lottie encountered an error but no failure listener was added.", th);
            return;
        }
        for (LottieListener lottieListener : arrayList) {
            lottieListener.onResult(th);
        }
    }

    private void startTaskObserverIfNeeded() {
        if (!taskObserverAlive() && this.result == null) {
            this.taskObserver = new Thread("LottieTaskObserver") {
                /* class com.airbnb.lottie.LottieTask.AnonymousClass2 */

                public void run() {
                    while (!isInterrupted()) {
                        if (LottieTask.this.task.isDone()) {
                            try {
                                LottieTask.this.setResult((LottieResult) LottieTask.this.task.get());
                            } catch (InterruptedException | ExecutionException e) {
                                LottieTask.this.setResult(new LottieResult(e));
                            }
                            LottieTask.this.stopTaskObserverIfNeeded();
                        }
                    }
                }
            };
            this.taskObserver.start();
            L.debug("Starting TaskObserver thread");
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void stopTaskObserverIfNeeded() {
        if (taskObserverAlive()) {
            if (this.successListeners.isEmpty() || this.result != null) {
                this.taskObserver.interrupt();
                this.taskObserver = null;
                L.debug("Stopping TaskObserver thread");
            }
        }
    }

    private boolean taskObserverAlive() {
        Thread thread = this.taskObserver;
        return thread != null && thread.isAlive();
    }
}
