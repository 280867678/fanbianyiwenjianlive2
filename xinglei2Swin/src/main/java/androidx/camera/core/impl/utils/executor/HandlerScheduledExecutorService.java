package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

final class HandlerScheduledExecutorService extends AbstractExecutorService implements ScheduledExecutorService {
    private static ThreadLocal<ScheduledExecutorService> sThreadLocalInstance = new ThreadLocal<ScheduledExecutorService>() {
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return CameraXExecutors.mainThreadExecutor();
            }
            return Looper.myLooper() != null ? new HandlerScheduledExecutorService(new Handler(Looper.myLooper())) : null;
        }
    };
    private final Handler mHandler;

    private static class HandlerScheduledFuture<V> implements RunnableScheduledFuture<V> {
        final AtomicReference<Completer<V>> mCompleter = new AtomicReference(null);
        private final ListenableFuture<V> mDelegate;
        private final long mRunAtMillis;
        private final Callable<V> mTask;

        public boolean isPeriodic() {
            return false;
        }

        HandlerScheduledFuture(final Handler handler, long j, final Callable<V> callable) {
            this.mRunAtMillis = j;
            this.mTask = callable;
            this.mDelegate = CallbackToFutureAdapter.getFuture(new Resolver<V>() {
                public Object attachCompleter(@NonNull Completer<V> completer) throws RejectedExecutionException {
                    completer.addCancellationListener(new Runnable() {
                        public void run() {
                            if (HandlerScheduledFuture.this.mCompleter.getAndSet(null) != null) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                handler.removeCallbacks(HandlerScheduledFuture.this);
                            }
                        }
                    }, CameraXExecutors.directExecutor());
                    HandlerScheduledFuture.this.mCompleter.set(completer);
                    completer = new StringBuilder();
                    completer.append("HandlerScheduledFuture-");
                    completer.append(callable.toString());
                    return completer.toString();
                }
            });
        }

        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.mRunAtMillis - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public int compareTo(Delayed delayed) {
            return Long.compare(getDelay(TimeUnit.MILLISECONDS), delayed.getDelay(TimeUnit.MILLISECONDS));
        }

        public void run() {
            Completer completer = (Completer) this.mCompleter.getAndSet(null);
            if (completer != null) {
                try {
                    completer.set(this.mTask.call());
                } catch (Throwable e) {
                    completer.setException(e);
                }
            }
        }

        public boolean cancel(boolean z) {
            return this.mDelegate.cancel(z);
        }

        public boolean isCancelled() {
            return this.mDelegate.isCancelled();
        }

        public boolean isDone() {
            return this.mDelegate.isDone();
        }

        public V get() throws ExecutionException, InterruptedException {
            return this.mDelegate.get();
        }

        public V get(long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.mDelegate.get(j, timeUnit);
        }
    }

    public boolean isShutdown() {
        return false;
    }

    public boolean isTerminated() {
        return false;
    }

    HandlerScheduledExecutorService(@NonNull Handler handler) {
        this.mHandler = handler;
    }

    static ScheduledExecutorService currentThreadExecutor() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) sThreadLocalInstance.get();
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            HandlerScheduledExecutorService handlerScheduledExecutorService = new HandlerScheduledExecutorService(new Handler(myLooper));
            sThreadLocalInstance.set(handlerScheduledExecutorService);
            return handlerScheduledExecutorService;
        }
        throw new IllegalStateException("Current thread has no looper!");
    }

    public ScheduledFuture<?> schedule(@NonNull final Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
        return schedule(new Callable<Void>() {
            public Void call() {
                runnable.run();
                return null;
            }
        }, j, timeUnit);
    }

    @NonNull
    public <V> ScheduledFuture<V> schedule(@NonNull Callable<V> callable, long j, @NonNull TimeUnit timeUnit) {
        long uptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j, timeUnit);
        j = new HandlerScheduledFuture(this.mHandler, uptimeMillis, callable);
        if (this.mHandler.postAtTime(j, uptimeMillis) != null) {
            return j;
        }
        return Futures.immediateFailedScheduledFuture(createPostFailedException());
    }

    @NonNull
    public ScheduledFuture<?> scheduleAtFixedRate(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
        j = new StringBuilder();
        j.append(HandlerScheduledExecutorService.class.getSimpleName());
        j.append(" does not yet support fixed-rate scheduling.");
        throw new UnsupportedOperationException(j.toString());
    }

    @NonNull
    public ScheduledFuture<?> scheduleWithFixedDelay(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
        j = new StringBuilder();
        j.append(HandlerScheduledExecutorService.class.getSimpleName());
        j.append(" does not yet support fixed-delay scheduling.");
        throw new UnsupportedOperationException(j.toString());
    }

    public void shutdown() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(HandlerScheduledExecutorService.class.getSimpleName());
        stringBuilder.append(" cannot be shut down. Use Looper.quitSafely().");
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    @NonNull
    public List<Runnable> shutdownNow() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(HandlerScheduledExecutorService.class.getSimpleName());
        stringBuilder.append(" cannot be shut down. Use Looper.quitSafely().");
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(HandlerScheduledExecutorService.class.getSimpleName());
        stringBuilder.append(" cannot be shut down. Use Looper.quitSafely().");
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    public void execute(@NonNull Runnable runnable) {
        if (this.mHandler.post(runnable) == null) {
            throw createPostFailedException();
        }
    }

    private RejectedExecutionException createPostFailedException() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mHandler);
        stringBuilder.append(" is shutting down");
        return new RejectedExecutionException(stringBuilder.toString());
    }
}
