package com.google.android.exoplayer2.upstream;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

public final class Loader implements LoaderErrorThrower {
    public static final int DONT_RETRY = 2;
    public static final int DONT_RETRY_FATAL = 3;
    public static final int RETRY = 0;
    public static final int RETRY_RESET_ERROR_COUNT = 1;
    private Loader$LoadTask<? extends Loader$Loadable> currentTask;
    private final ExecutorService downloadExecutorService;
    private IOException fatalError;

    public Loader(String str) {
        this.downloadExecutorService = Util.newSingleThreadExecutor(str);
    }

    public <T extends Loader$Loadable> long startLoading(T t, Loader$Callback<T> loader$Callback, int i) {
        Looper myLooper = Looper.myLooper();
        Assertions.checkState(myLooper != null);
        this.fatalError = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new Loader$LoadTask(this, myLooper, t, loader$Callback, i, elapsedRealtime).start(null);
        return elapsedRealtime;
    }

    public boolean isLoading() {
        return this.currentTask != null;
    }

    public void cancelLoading() {
        this.currentTask.cancel(false);
    }

    public void release() {
        release(null);
    }

    public void release(@Nullable Loader$ReleaseCallback loader$ReleaseCallback) {
        Loader$LoadTask loader$LoadTask = this.currentTask;
        if (loader$LoadTask != null) {
            loader$LoadTask.cancel(true);
        }
        if (loader$ReleaseCallback != null) {
            this.downloadExecutorService.execute(new Loader$ReleaseTask(loader$ReleaseCallback));
        }
        this.downloadExecutorService.shutdown();
    }

    public void maybeThrowError() throws IOException {
        maybeThrowError(Integer.MIN_VALUE);
    }

    public void maybeThrowError(int i) throws IOException {
        IOException iOException = this.fatalError;
        if (iOException == null) {
            Loader$LoadTask loader$LoadTask = this.currentTask;
            if (loader$LoadTask != null) {
                if (i == Integer.MIN_VALUE) {
                    i = loader$LoadTask.defaultMinRetryCount;
                }
                loader$LoadTask.maybeThrowError(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
